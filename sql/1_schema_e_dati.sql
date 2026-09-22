DROP DATABASE IF EXISTS GestioneOfficina;
CREATE DATABASE IF NOT EXISTS GestioneOfficina;
USE GestioneOfficina;

CREATE TABLE CLIENTE (
                         ID_Cliente INT AUTO_INCREMENT PRIMARY KEY,
                         Nome VARCHAR(50) NOT NULL,
                         Cognome VARCHAR(50) NOT NULL,
                         Telefono VARCHAR(20),
                         Email VARCHAR(100) UNIQUE
);

CREATE TABLE VEICOLO (
                         Targa VARCHAR(10) PRIMARY KEY,
                         Marca VARCHAR(30) NOT NULL,
                         Modello VARCHAR(50) NOT NULL,
                         Anno INT,
                         Km_Attuali INT DEFAULT 0,
                         Data_Scadenza_Revisione DATE,
                         ID_Cliente INT NOT NULL,

                         FOREIGN KEY (ID_Cliente) REFERENCES CLIENTE(ID_Cliente) ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE TABLE PROMOZIONE (
                            ID_Promo INT AUTO_INCREMENT PRIMARY KEY,
                            Nome_Promo VARCHAR(100) NOT NULL,
                            Sconto_Percentuale INT NOT NULL,
                            Data_Inizio DATE NOT NULL,
                            Data_Fine DATE NOT NULL
);

CREATE TABLE APPUNTAMENTO (
                              ID_Appuntamento INT AUTO_INCREMENT PRIMARY KEY,
                              DataOra DATETIME NOT NULL,
                              Stato_Accettazione ENUM('In Attesa', 'Confermato', 'Completato', 'Annullato') DEFAULT 'In Attesa',
                              Targa VARCHAR(10) NOT NULL,
                              FOREIGN KEY (Targa) REFERENCES VEICOLO(Targa) ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE TABLE INTERVENTO (
                            ID_Intervento INT AUTO_INCREMENT PRIMARY KEY,
                            Tipo_Intervento ENUM('Meccanica', 'Carrozzeria', 'Gommista') NOT NULL,
                            Data_Inizio DATE NOT NULL,
                            Data_Fine DATE,
                            Ore_Manodopera DECIMAL(5,2) DEFAULT 0.00,
                            Costo_Manodopera DECIMAL(10,2) DEFAULT 0.00,
                            Diagnosi TEXT,
                            Targa VARCHAR(10) NOT NULL,
                            ID_Promo INT,
                            FOREIGN KEY (Targa) REFERENCES VEICOLO(Targa) ON DELETE RESTRICT ON UPDATE CASCADE,
                            FOREIGN KEY (ID_Promo) REFERENCES PROMOZIONE(ID_Promo) ON DELETE SET NULL ON UPDATE CASCADE
);

CREATE TABLE SINISTRO (
                          Numero_Pratica VARCHAR(50) PRIMARY KEY,
                          Data_Apertura DATE NOT NULL,
                          Compagnia_Assic VARCHAR(100) NOT NULL,
                          Copertura_Max DECIMAL(10,2),
                          ID_Intervento INT NOT NULL UNIQUE,
                          FOREIGN KEY (ID_Intervento) REFERENCES INTERVENTO(ID_Intervento) ON DELETE CASCADE ON UPDATE CASCADE
);

CREATE TABLE VEICOLO_SOSTITUTIVO (
                                     Targa_Sostitutivo VARCHAR(10) PRIMARY KEY,
                                     Modello VARCHAR(50) NOT NULL,
                                     Costo_Giornaliero DECIMAL(10,2) NOT NULL,
                                     Stato_Disponibilita ENUM('Disponibile', 'In Uso', 'In Manutenzione') DEFAULT 'Disponibile'
);

CREATE TABLE NOLEGGIO (
                          ID_Noleggio INT AUTO_INCREMENT PRIMARY KEY,
                          Giorni_Assegnati INT NOT NULL,
                          ID_Intervento INT NOT NULL,
                          Targa_Sostitutivo VARCHAR(10) NOT NULL,
                          FOREIGN KEY(ID_Intervento) REFERENCES INTERVENTO(ID_Intervento) ON DELETE CASCADE ON UPDATE CASCADE,
                          FOREIGN KEY (Targa_Sostitutivo) REFERENCES VEICOLO_SOSTITUTIVO(Targa_Sostitutivo) ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE TABLE FORNITORE (
                           Partita_Iva VARCHAR(11) PRIMARY KEY,
                           Ragione_Sociale VARCHAR(100) NOT NULL,
                           Telefono VARCHAR(20),
                           Email VARCHAR(100)
);

CREATE TABLE RICAMBIO (
                          Codice_Articolo VARCHAR(50) PRIMARY KEY,
                          Descrizione VARCHAR(255) NOT NULL,
                          Prezzo_Unitario DECIMAL(10,2) NOT NULL,
                          Giacenza INT DEFAULT 0,
                          Partita_Iva VARCHAR(11) NOT NULL,
                          FOREIGN KEY (Partita_Iva) REFERENCES FORNITORE(Partita_Iva) ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE TABLE DETTAGLIO_INTERVENTO (
                                      ID_Intervento INT,
                                      Codice_Articolo VARCHAR(50),
                                      Quantita_Utilizzata INT NOT NULL,
                                      PRIMARY KEY (ID_Intervento, Codice_Articolo),
                                      FOREIGN KEY (ID_Intervento) REFERENCES INTERVENTO(ID_Intervento) ON DELETE CASCADE ON UPDATE CASCADE,
                                      FOREIGN KEY (Codice_Articolo) REFERENCES RICAMBIO(Codice_Articolo) ON DELETE RESTRICT ON UPDATE CASCADE
);

CREATE INDEX idx_intervento_targa ON INTERVENTO(Targa);


INSERT INTO CLIENTE (Nome, Cognome, Telefono, Email) VALUES
                                                         ('Mario', 'Rossi', '3331234567', 'mario.rossi@email.it'),
                                                         ('Luigi', 'Bianchi', '3389876543', 'luigi.bianchi@email.it');

INSERT INTO VEICOLO (Targa, Marca, Modello, Anno, Km_Attuali, Data_Scadenza_Revisione, ID_Cliente) VALUES
                                                                                                       ('AB123CD', 'Fiat', 'Panda', 2018, 45000, '2027-05-10', 1),
                                                                                                       ('EF456GH', 'Audi', 'A3', 2020, 85000, '2026-11-20', 2);

INSERT INTO PROMOZIONE (Nome_Promo, Sconto_Percentuale, Data_Inizio, Data_Fine) VALUES
    ('Speciale Inverno 2026', 15, '2026-10-01', '2026-12-31');

INSERT INTO APPUNTAMENTO (DataOra, Stato_Accettazione, Targa) VALUES
    ('2026-07-10 09:00:00', 'Confermato', 'AB123CD');

INSERT INTO FORNITORE (Partita_Iva, Ragione_Sociale, Telefono, Email) VALUES
    ('12345678901', 'AutoRicambi Spa', '02123456', 'ordini@autoricambi.it');

INSERT INTO RICAMBIO (Codice_Articolo, Descrizione, Prezzo_Unitario, Giacenza, Partita_Iva) VALUES
                                                                                                ('OLIO5W40', 'Olio Motore 5W40 1L', 15.50, 50, '12345678901'),
                                                                                                ('FILTRO01', 'Filtro Olio Standard', 12.00, 20, '12345678901');

INSERT INTO INTERVENTO (Tipo_Intervento, Data_Inizio, Data_Fine, Ore_Manodopera, Costo_Manodopera, Diagnosi, Targa, ID_Promo) VALUES
    ('Meccanica', '2026-07-01', '2026-07-01', 2.00, 80.00, 'Tagliando completo', 'EF456GH', 1);

INSERT INTO DETTAGLIO_INTERVENTO (ID_Intervento, Codice_Articolo, Quantita_Utilizzata) VALUES
                                                                                           (1, 'OLIO5W40', 4),
                                                                                           (1, 'FILTRO01', 1);

INSERT INTO INTERVENTO (Tipo_Intervento, Data_Inizio, Data_Fine, Ore_Manodopera, Costo_Manodopera, Diagnosi, Targa) VALUES
    ('Carrozzeria', '2026-07-05', '2026-07-15', 10.00, 450.00, 'Riparazione paraurti posteriore', 'AB123CD');

INSERT INTO SINISTRO (Numero_Pratica, Data_Apertura, Compagnia_Assic, Copertura_Max, ID_Intervento) VALUES
    ('PRT-2026-998', '2026-07-06', 'UnipolSai', 1500.00, 2);

INSERT INTO VEICOLO_SOSTITUTIVO (Targa_Sostitutivo, Modello, Costo_Giornaliero, Stato_Disponibilita) VALUES
    ('XY999ZZ', 'Lancia Ypsilon', 35.00, 'In Uso');

INSERT INTO NOLEGGIO (Giorni_Assegnati, ID_Intervento, Targa_Sostitutivo) VALUES
    (10, 2, 'XY999ZZ');