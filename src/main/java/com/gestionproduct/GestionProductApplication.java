package com.gestionproduct;

import com.gestionproduct.entities.*;
import com.gestionproduct.enums.StatusRDV;
import com.gestionproduct.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class GestionProductApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionProductApplication.class, args);
    }

    @Bean
    CommandLineRunner start(
            ProductRepository productRepository,
            PatientRepository patientRepository,
            MedecinRepository medecinRepository,
            RendezVousRepository rendezVousRepository,
            ConsultationRepository consultationRepository,
            AppUserRepository appUserRepository,
            AppRoleRepository appRoleRepository
    ) {
        return args -> {

            // =========================================================
            // POINT 6 : Opérations CRUD sur Product
            // =========================================================

            // Ajouter des produits
            productRepository.save(new product(null, "Laptop", 9999.99, 10));
            productRepository.save(new product(null, "Phone", 4999.99, 20));
            productRepository.save(new product(null, "Tablet", 2999.99, 15));
            productRepository.save(new product(null, "Monitor", 3499.99, 8));

            // Consulter tous les produits
            System.out.println("===== Tous les produits =====");
            productRepository.findAll().forEach(System.out::println);

            // Consulter un produit par ID
            System.out.println("===== Produit ID=1 =====");
            product p = productRepository.findById(1L).orElseThrow();
            System.out.println(p);

            // Chercher des produits par nom
            System.out.println("===== Recherche contenant 'Phone' =====");
            productRepository.findByNameContaining("Phone").forEach(System.out::println);

            // Mettre à jour un produit
            System.out.println("===== Mise à jour du prix (ID=1) =====");
            p.setPrice(8999.99);
            productRepository.save(p);
            System.out.println(productRepository.findById(1L).orElseThrow());

            // Supprimer un produit
            System.out.println("===== Suppression du produit ID=2 =====");
            productRepository.deleteById(2L);
            productRepository.findAll().forEach(System.out::println);

            // =========================================================
            // POINT 8 : Patients, Médecins, Rendez-vous, Consultation
            // =========================================================

            // Ajouter des patients
            patientRepository.save(new Patient(null, "Ali",    new Date(), false, 10, null));
            patientRepository.save(new Patient(null, "Hassan", new Date(), true,  5,  null));
            patientRepository.save(new Patient(null, "Nadia",  new Date(), false, 8,  null));

            System.out.println("===== Tous les patients =====");
            patientRepository.findAll().forEach(System.out::println);

            System.out.println("===== Patients malades =====");
            patientRepository.findByMalade(true).forEach(System.out::println);

            // Ajouter des médecins
            medecinRepository.save(new Medecin(null, "Dr. Karim", "karim@hopital.ma", "Cardiologie", null));
            medecinRepository.save(new Medecin(null, "Dr. Sara",  "sara@hopital.ma",  "Neurologie",  null));

            System.out.println("===== Tous les médecins =====");
            medecinRepository.findAll().forEach(System.out::println);

            // Créer un rendez-vous
            Patient patient = patientRepository.findById(1L).orElseThrow();
            Medecin medecin = medecinRepository.findByNom("Dr. Karim");

            RendezVous rdv = new RendezVous();
            rdv.setId(UUID.randomUUID().toString());
            rdv.setDate(new Date());
            rdv.setStatus(StatusRDV.PENDING);
            rdv.setPatient(patient);
            rdv.setMedecin(medecin);
            rendezVousRepository.save(rdv);

            System.out.println("===== Rendez-vous =====");
            rendezVousRepository.findAll().forEach(System.out::println);

            // Créer une consultation liée au rendez-vous
            RendezVous savedRdv = rendezVousRepository.findAll().get(0);
            consultationRepository.save(new Consultation(null, new Date(), "Patient en bonne santé.", savedRdv));

            System.out.println("===== Consultations =====");
            consultationRepository.findAll().forEach(System.out::println);

            // =========================================================
            // POINT 8 : Users & Roles
            // =========================================================

            // Créer des rôles
            appRoleRepository.save(new AppRole(UUID.randomUUID().toString(), "ADMIN"));
            appRoleRepository.save(new AppRole(UUID.randomUUID().toString(), "USER"));

            AppRole roleAdmin = appRoleRepository.findByRoleName("ADMIN");
            AppRole roleUser  = appRoleRepository.findByRoleName("USER");

            // Créer des utilisateurs
            appUserRepository.save(new AppUser(UUID.randomUUID().toString(), "admin", "1234", List.of(roleAdmin, roleUser)));
            appUserRepository.save(new AppUser(UUID.randomUUID().toString(), "user1", "1234", List.of(roleUser)));

            System.out.println("===== Users =====");
            appUserRepository.findAll().forEach(System.out::println);
        };
    }
}
