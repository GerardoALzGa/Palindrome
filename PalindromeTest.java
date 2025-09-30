package org.generation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PalindromeTest {
	Palindrome palindrome;
    
    @BeforeEach
    void init() {
    	palindrome = new Palindrome();
    }
    
    @Test
    void palindromeTest() {
        System.out.println("Texto: 'Oso' → " + palindrome.isPalindrome("Oso"));
        assertEquals(true, palindrome.isPalindrome("Oso"));

        System.out.println("Texto: 'Ver' → " + palindrome.isPalindrome("Ver"));
        assertEquals(false, palindrome.isPalindrome("Ver"));

        System.out.println("Texto: 'Hola' → " + palindrome.isPalindrome("Hola"));
        assertEquals(false, palindrome.isPalindrome("Hola"));

        System.out.println("Texto: 'Ocho' → " + palindrome.isPalindrome("Ocho"));
        assertEquals(false, palindrome.isPalindrome("Ocho"));

        System.out.println("Texto: 'Veronica' → " + palindrome.isPalindrome("Veronica"));
        assertEquals(false, palindrome.isPalindrome("Veronica"));

        System.out.println("Texto: 'Anita lava la tina' → " + palindrome.isPalindrome("Anita lava la tina"));
        assertEquals(true, palindrome.isPalindrome("Anita lava la tina"));
    }
}
