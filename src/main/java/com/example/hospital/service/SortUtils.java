package com.example.hospital.service;

import java.util.Comparator;

public class SortUtils {
    public static Comparator<String> naturalIdComparator() {
        return (a, b) -> {
            if (a == null && b == null) return 0;
            if (a == null) return 1;
            if (b == null) return -1;
            try {
                return Long.compare(Long.parseLong(a.trim()), Long.parseLong(b.trim()));
            } catch (NumberFormatException e) {
                return a.compareToIgnoreCase(b);
            }
        };
    }
}