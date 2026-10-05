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
                System.out.println("- Intervento ID: " + intervento.getIdIntervention() + " | Tipo: " + intervento.getInterventionType());

                // Navighiamo dall'intervento al veicolo
                System.out.println("  Veicolo: " + intervento.getVehicle().getBrand() + " " + intervento.getVehicle().getModel() + " (" + intervento.getVehicle().getPlate() + ")");

                // Navighiamo dal veicolo fino al cliente
                System.out.println("  Proprietario: " + intervento.getVehicle().getClient().getName() + " " + intervento.getVehicle().getClient().getSurname());

                // Controlliamo se c'è una promozione applicata
                if (intervento.getPromotion() != null) {
                    System.out.println("  Promo Applicata: " + intervento.getPromotion().getPromoName() + " (-" + intervento.getPromotion().getPercentDiscount() + "%)");
                }
            });

            System.out.println("\n==========================================\n");
        };
    }
}