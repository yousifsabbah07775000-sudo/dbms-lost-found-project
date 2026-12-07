package fcis.com.dbms.project;
import fcis.com.dbms.project.entity.*;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;

public class DataSeeder {

    public static void seed(EntityManager em) {

        // Don't insert the data twice if the program is run again
        Long count = em.createQuery("select count(u) from User u", Long.class).getSingleResult();
        if (count > 0) {
            System.out.println("Data already exists, skipping seeding.");
            return;
        }

        em.getTransaction().begin();

        // ---------- Users + phone numbers ----------
        User u1 = new User("Ahmed", "Hassan", "ahmed.hassan@college.edu");
        u1.setRegistrationDate(LocalDate.of(2026, 9, 20));
        u1.addPhoneNumber(new PhoneNumber("+201012345678"));
        u1.addPhoneNumber(new PhoneNumber("+201112345678"));

        User u2 = new User("Sara", "Mahmoud", "sara.mahmoud@college.edu");
        u2.setRegistrationDate(LocalDate.of(2026, 9, 25));
        u2.addPhoneNumber(new PhoneNumber("+201223456789"));

        User u3 = new User("Omar", "Khaled", "omar.khaled@college.edu");
        u3.setRegistrationDate(LocalDate.of(2026, 10, 2));
        u3.addPhoneNumber(new PhoneNumber("+201556789012"));

        em.persist(u1);
        em.persist(u2);
        em.persist(u3);

        // ---------- Items + colors ----------
        Item wallet = new Item("Wallet", "Leather wallet with a student card inside", "Accessories");
        wallet.addColor(new Color("Black"));

        Item phone = new Item("Smartphone", "iPhone with a cracked screen protector", "Electronics");
        phone.addColor(new Color("Blue"));
        phone.addColor(new Color("Silver"));

        Item bag = new Item("Backpack", "Backpack with a laptop pocket", "Bags");
        bag.addColor(new Color("Grey"));
        bag.addColor(new Color("Red"));

        em.persist(wallet);
        em.persist(phone);
        em.persist(bag);

        // ---------- Locations ----------
        Location library = new Location("Main Library", "Building A", 1, "Near the reading hall");
        Location cafeteria = new Location("Cafeteria", "Building B", 0, "Next to the main entrance");
        Location lab = new Location("Lab 3", "Building C", 2, "Second door on the left");

        em.persist(library);
        em.persist(cafeteria);
        em.persist(lab);

        // ---------- Reports ----------
        // r1: Ahmed lost his wallet in the library
        Report r1 = new Report("lost", "open", LocalDate.of(2026, 10, 10), LocalDate.of(2026, 10, 9));
        u1.addReport(r1);
        wallet.addReport(r1);
        library.addReport(r1);

        // r2: Sara found a phone in the cafeteria
        Report r2 = new Report("found", "resolved", LocalDate.of(2026, 10, 12), LocalDate.of(2026, 10, 12));
        u2.addReport(r2);
        phone.addReport(r2);
        cafeteria.addReport(r2);

        // r3: Omar found a backpack in lab 3
        Report r3 = new Report("found", "open", LocalDate.of(2026, 10, 15), LocalDate.of(2026, 10, 14));
        u3.addReport(r3);
        bag.addReport(r3);
        lab.addReport(r3);

        em.persist(r1);
        em.persist(r2);
        em.persist(r3);

        // ---------- Claims ----------
        // c1: Ahmed claims the phone Sara found (approved)
        Claim c1 = new Claim("Small scratch near the camera", "approved",
                LocalDate.of(2026, 10, 13), LocalDate.of(2026, 10, 14));
        u1.addClaim(c1);     // also increases Ahmed's claim_count
        r2.addClaim(c1);

        // c2: Sara claims the backpack Omar found (pending)
        Claim c2 = new Claim("Keychain shaped like a star", "pending",
                LocalDate.of(2026, 10, 16), LocalDate.of(2026, 10, 16));
        u2.addClaim(c2);
        r3.addClaim(c2);

        // c3: Omar claims the wallet Ahmed reported (rejected)
        Claim c3 = new Claim("Brown stain on the inside", "rejected",
                LocalDate.of(2026, 10, 17), LocalDate.of(2026, 10, 18));
        u3.addClaim(c3);
        r1.addClaim(c3);

        em.persist(c1);
        em.persist(c2);
        em.persist(c3);

        em.getTransaction().commit();
        System.out.println("Data seeding finished successfully.");
    }
}
