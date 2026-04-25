package com.ecommerce.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class TestDataGenerator {

    private static Random random = new Random();

    public static String generateUniqueEmail() {
        return "testuser_" + System.currentTimeMillis() + "_" + random.nextInt(10000) + "@test.com";
    }

    public static String generateUniqueName() {
        return "TestUser_" + System.currentTimeMillis();
    }

    public static String generatePhoneNumber() {
        return "9" + (System.currentTimeMillis() % 1000000000);
    }

    public static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    public static String generateRandomAddress() {
        String[] streets = {"Main St", "Oak Ave", "Pine Rd", "Maple Dr", "Cedar Ln"};
        String[] cities = {"New York", "Los Angeles", "Chicago", "Houston", "Phoenix"};
        String[] states = {"NY", "CA", "IL", "TX", "AZ"};

        return random.nextInt(1000) + " " + streets[random.nextInt(streets.length)];
    }

    public static String generateRandomCity() {
        String[] cities = {"New York", "Los Angeles", "Chicago", "Houston", "Phoenix",
                "Philadelphia", "San Antonio", "San Diego", "Dallas", "Austin"};
        return cities[random.nextInt(cities.length)];
    }

    public static String generateRandomState() {
        String[] states = {"CA", "NY", "TX", "FL", "IL", "PA", "OH", "GA", "NC", "MI"};
        return states[random.nextInt(states.length)];
    }

    public static String generateRandomZipCode() {
        return String.format("%05d", random.nextInt(100000));
    }

    public static String generateCardNumber() {
        // Generate a test card number (for demo purposes only)
        String[] prefixes = {"411111", "555555", "378282", "601111"};
        return prefixes[random.nextInt(prefixes.length)] + String.format("%010d", random.nextInt(1000000000));
    }

    public static String generateFutureDate(int monthsFromNow) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/yy");
        Date futureDate = new Date(System.currentTimeMillis() + (monthsFromNow * 30L * 24 * 60 * 60 * 1000));
        return sdf.format(futureDate);
    }
}