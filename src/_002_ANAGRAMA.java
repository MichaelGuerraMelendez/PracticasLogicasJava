//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.io.PrintStream;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class _002_ANAGRAMA {
    public _002_ANAGRAMA() {
    }

    public static void main(String[] args) {
        String word1 = palabrasValidacion();
        String word2 = palabrasValidacion();
        boolean validador = anagramaFinal(word1, word2);
        if (validador) {
            PrintStream var10000 = System.out;
            String var10001 = word1.trim().replace(" ", "");
            var10000.println(" Positivo " + var10001 + " y " + word2.trim().replace(" ", "") + " Son Anagramas");
        } else {
            System.out.println("Negativo" + word1 + " y " + word2 + " NO! son Anagramas");
        }

    }

    public static boolean anagrama(String word1, String word2) {
        String cleanLetter1 = normalizar(word1);
        String cleanLetter2 = normalizar(word2);
        int sizeWord = cleanLetter1.length();
        if (cleanLetter1.length() == cleanLetter2.length()) {
            ArrayList<Character> letter1 = new ArrayList();
            ArrayList<Character> letter2 = new ArrayList();
            if (cleanLetter1.equals(cleanLetter2)) {
                System.out.println("Son la misma palabra");
                return false;
            }

            for(int i = 0; i < sizeWord; ++i) {
                letter1.add(i, cleanLetter1.charAt(i));
            }

            for(int i = 0; i < sizeWord; ++i) {
                letter2.add(i, cleanLetter2.charAt(i));
            }

            for(int x = 0; x < sizeWord; ++x) {
                for(int j = 0; j < sizeWord; ++j) {
                    if (((Character)letter1.get(x)).equals(letter2.get(j))) {
                        letter2.set(j, ' ');
                        break;
                    }
                }
            }

            StringBuilder empty = new StringBuilder();

            for(Character c : letter2) {
                empty.append(c);
            }

            String result = empty.toString();
            if (result != null && result.isBlank()) {
                return true;
            }
        }

        return false;
    }

    public static boolean anagramaFinal(String word1, String word2) {
        String cleanLetter1 = normalizar(word1);
        String cleanLetter2 = normalizar(word2);
        int sizeWord = cleanLetter1.length();
        if (!cleanLetter1.equals(cleanLetter2)) {
            if (cleanLetter1.length() == cleanLetter2.length()) {
                boolean validacion = Arrays.equals(cleanLetter1.chars().sorted().toArray(), cleanLetter2.chars().sorted().toArray());
                return validacion;
            } else {
                return false;
            }
        } else {
            System.out.println("Son la misma palabra");
            return false;
        }
    }

    public static String normalizar(String word) {
        String protegido = word.replace("ñ", "###eneminl###").replace("Ñ", "###enemayl###");
        String wordFinal = "";
        String clean = Normalizer.normalize(protegido, Form.NFD);
        String cleaning = clean.replaceAll("\\p{M}", "");
        String normalize = cleaning.trim().replaceAll(" ", "").toLowerCase();
        wordFinal = normalize.replace("###eneminl###", "ñ").replace("###enemayl###", "ñ");
        return wordFinal;
    }

    public static String palabrasValidacion() {
        Scanner scanner = new Scanner(System.in);
        String word = "";
        int validadorSentinela = 0;

        while(validadorSentinela == 0) {
            System.out.println("ESCRIBE UNA PALABRA");
            word = scanner.nextLine();
            boolean validate = word.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
            if (validate) {
                validadorSentinela = 1;
            } else if (!validate) {
                System.out.println("Escribe solamente caracteres (Sin numeros y caracteres especiales)");
            }
        }

        return word;
    }
}
