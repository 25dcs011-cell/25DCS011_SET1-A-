package club.app;

import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;
import club.model.Freezeable;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];

        memberships[0] = new BasicMembership("Asha", 3);
        System.out.println("Created: " + memberships[0].receipt());

        memberships[1] = new BasicMembership("Ravi", 1);
        System.out.println("Created: " + memberships[1].receipt());

        memberships[2] = new PremiumMembership("Meera", 6);
        System.out.println("Created: " + memberships[2].receipt());

        memberships[3] = new PremiumMembership("Karan", 12);
        System.out.println("Created: " + memberships[3].receipt());

        try {
            Membership invalid = new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership meera = memberships[2];
        PremiumMembership premiumMeera = (PremiumMembership) meera;
        try {
            freezePremium(premiumMeera, 20);
            System.out.println("Meera: frozen 20 day(s)");
        } catch (FreezeLimitException e) {
        }

        try {
            freezePremium(premiumMeera, 15);
        } catch (FreezeLimitException e) {
            System.out.println("Meera: " + e.getMessage());
        }
        try {
            freezepremium(premiumMeera,10)        }
        }
    }