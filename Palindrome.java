package org.generation;

public class Palindrome {
    public boolean isPalindrome(String text) {
        if (text == null) return false;

        // Normalizar: eliminar espacios y convertir a minúsculas
        String normalized = text.replaceAll("\\s+", "").toLowerCase();

        // Comparar con su reverso
        String reversed = new StringBuilder(normalized).reverse().toString();

        return normalized.equals(reversed);
    }
}