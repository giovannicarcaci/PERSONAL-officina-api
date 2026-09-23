package it.carcacigiovanni.officinaapi;

import it.carcacigiovanni.officinaapi.repositories.InterventoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OfficinaApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(OfficinaApiApplication.class, args);
    }

    @Bean
    public CommandLineRunner eseguiTestInterventi(InterventoRepository interventoRepo) {
        return args -> {
            System.out.println("\n==========================================");
            System.out.println("       TEST RELAZIONI ORM AVANZATE        ");
            System.out.println("==========================================\n");

            System.out.println("INTERVENTI IN DATABASE:");

            interventoRepo.findAll().forEach(intervento -> {
                System.out.println("- Intervento ID: " + intervento.getIdIntervento() + " | Tipo: " + intervento.getTipoIntervento());

                // Navighiamo dall'intervento al veicolo
                System.out.println("  Veicolo: " + intervento.getVeicolo().getMarca() + " " + intervento.getVeicolo().getModello() + " (" + intervento.getVeicolo().getTarga() + ")");

                // Navighiamo dal veicolo fino al cliente
                System.out.println("  Proprietario: " + intervento.getVeicolo().getCliente().getNome() + " " + intervento.getVeicolo().getCliente().getCognome());

                // Controlliamo se c'è una promozione applicata
                if (intervento.getPromozione() != null) {
                    System.out.println("  Promo Applicata: " + intervento.getPromozione().getNomePromo() + " (-" + intervento.getPromozione().getScontoPercentuale() + "%)");
                }
            });

            System.out.println("\n==========================================\n");
        };
    }
}