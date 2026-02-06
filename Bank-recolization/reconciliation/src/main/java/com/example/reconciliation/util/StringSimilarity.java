package com.example.reconciliation.util;

public class StringSimilarity {

    // Very simple similarity: percentage of matching chars
    public static int similarity(String a, String b) {
        if (a == null || b == null) return 0;
        a = a.toLowerCase();
        b = b.toLowerCase();

        int matches = 0;
        int len = Math.min(a.length(), b.length());
        for (int i = 0; i < len; i++) {
            if (a.charAt(i) == b.charAt(i)) matches++;
        }
        return (int) ((matches * 100.0) / Math.max(a.length(), b.length()));
    }
}
