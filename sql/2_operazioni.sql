USE GestioneOfficina;

DELIMITER //

-- Scarico magazzino in fase di inserimento (OP5)
CREATE TRIGGER trg_scarico_magazzino
    BEFORE INSERT ON DETTAGLIO_INTERVENTO
    FOR EACH ROW
BEGIN
    DECLARE v_giacenza_attuale INT;
    SELECT Giacenza INTO v_giacenza_attuale FROM RICAMBIO WHERE Codice_Articolo = NEW.Codice_Articolo;
    IF v_giacenza_attuale < NEW.Quantita_Utilizzata THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Integrita: Quantita superiore alla giacenza!';
    ELSE
    UPDATE RICAMBIO SET Giacenza = Giacenza - NEW.Quantita_Utilizzata WHERE Codice_Articolo = NEW.Codice_Articolo;
END IF;
END //

-- Ripristino della giacenza se un pezzo viene rimosso
CREATE TRIGGER trg_ripristino_magazzino_delete
    AFTER DELETE ON DETTAGLIO_INTERVENTO
    FOR EACH ROW
BEGIN
    UPDATE RICAMBIO SET Giacenza = Giacenza + OLD.Quantita_Utilizzata WHERE Codice_Articolo = OLD.Codice_Articolo;
END //

-- Correzione del delta giacenza se la quantita viene modificata
CREATE TRIGGER trg_aggiornamento_magazzino_update
    AFTER UPDATE ON DETTAGLIO_INTERVENTO
    FOR EACH ROW
BEGIN
    UPDATE RICAMBIO SET Giacenza = Giacenza + OLD.Quantita_Utilizzata - NEW.Quantita_Utilizzata WHERE Codice_Articolo = NEW.Codice_Articolo;
END //

-- Stored Procedure per calcolo preventivo/fattura (OP7)
CREATE PROCEDURE sp_calcola_fattura (IN p_id_intervento INT)
BEGIN
    DECLARE v_totale_manodopera DECIMAL(10,2) DEFAULT 0.00;
    DECLARE v_totale_ricambi DECIMAL(10,2) DEFAULT 0.00;
    DECLARE v_sconto INT DEFAULT 0;
    DECLARE v_totale_finale DECIMAL(10,2) DEFAULT 0.00;

SELECT Costo_Manodopera, IFNULL(p.Sconto_Percentuale, 0) INTO v_totale_manodopera, v_sconto
FROM INTERVENTO i
         LEFT JOIN PROMOZIONE p ON i.ID_Promo = p.ID_Promo
WHERE i.ID_Intervento = p_id_intervento;

SELECT IFNULL(SUM(r.Prezzo_Unitario * d.Quantita_Utilizzata), 0) INTO v_totale_ricambi
FROM DETTAGLIO_INTERVENTO d
         JOIN RICAMBIO r ON d.Codice_Articolo = r.Codice_Articolo
WHERE d.ID_Intervento = p_id_intervento;

SET v_totale_finale = (v_totale_manodopera + v_totale_ricambi) - (((v_totale_manodopera + v_totale_ricambi) * v_sconto) / 100.00);

SELECT p_id_intervento AS Intervento, v_totale_manodopera AS Costo_Manodopera, v_totale_ricambi AS Costo_Ricambi, v_sconto AS Sconto_Perc, v_totale_finale AS Totale_Da_Pagare;
END //

DELIMITER ;


-- OP1: Registrazione nuovo Cliente e relativo Veicolo
INSERT INTO CLIENTE (Nome, Cognome, Telefono, Email)
VALUES ('Marco', 'Gialli', '3391234567', 'marco.gialli@email.it');

INSERT INTO VEICOLO (Targa, Marca, Modello, Anno, Km_Attuali, Data_Scadenza_Revisione, ID_Cliente)
VALUES ('ZA159AR', 'Alfa Romeo', '159', 2008, 160000, '2027-02-15', LAST_INSERT_ID());

INSERT INTO CLIENTE (Nome, Cognome, Telefono, Email)
VALUES ('Laura', 'Neri', '3389988776', 'laura.neri@email.it');

INSERT INTO VEICOLO (Targa, Marca, Modello, Anno, Km_Attuali, Data_Scadenza_Revisione, ID_Cliente)
VALUES ('PG208HD', 'Peugeot', '208 1.4 HDi', 2012, 230000, '2026-10-22', LAST_INSERT_ID());


-- OP2: Inserimento nuovo Appuntamento a calendario
INSERT INTO APPUNTAMENTO (DataOra, Stato_Accettazione, Targa)
VALUES ('2026-08-01 09:30:00', 'Confermato', 'ZA159AR');


-- OP3: Consultazione storica degli Interventi passati per Targa
SELECT * FROM INTERVENTO
WHERE Targa = 'EF456GH'
ORDER BY Data_Inizio DESC;


-- OP4: Apertura/Chiusura scheda Intervento
-- Apertura di una nuova scheda
INSERT INTO INTERVENTO (Tipo_Intervento, Data_Inizio, Diagnosi, Targa)
VALUES ('Meccanica', '2026-08-01', 'Diagnosi spia motore, probabile valvola EGR', 'PG208HD');

-- Chiusura della scheda (si simula l'aggiornamento a fine lavori per l'intervento appena aperto)
UPDATE INTERVENTO
SET Data_Fine = '2026-08-02',
    Costo_Manodopera = 120.00,
    Ore_Manodopera = 3.00
WHERE ID_Intervento = LAST_INSERT_ID();


-- OP5: Scarico ricambi e aggiornamento giacenza
INSERT INTO DETTAGLIO_INTERVENTO (ID_Intervento, Codice_Articolo, Quantita_Utilizzata)
VALUES (LAST_INSERT_ID(), 'FILTRO01', 1);


-- OP7: Calcolo preventivo finale (manodopera e ricambi)
-- Utilizzo la Stored Procedure creata appositamente. Calcoliamo la fattura per l'intervento 1 (i cui dati sono nel primo file sql).
CALL sp_calcola_fattura(1);