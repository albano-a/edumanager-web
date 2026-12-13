package com.albano.edumanager.regras;

public final class FormatosBr {

    private FormatosBr() {
    }

    public static String somenteDigitos(String s) {
        return s == null ? "" : s.replaceAll("\\D", "");
    }

    public static boolean cpfValido(String s) {
        return s != null && s.matches("\\d{11}");
    }

    public static boolean cpfComDigitosVerificadores(String s) {
        if (!cpfValido(s) || s.chars().distinct().count() == 1) {
            return false;
        }
        return dv(s, 9) == s.charAt(9) - '0' && dv(s, 10) == s.charAt(10) - '0';
    }

    public static boolean telefoneValido(String s) {
        return s != null && s.matches("\\d{10,11}");
    }

    private static int dv(String s, int n) {
        int soma = 0;
        for (int i = 0; i < n; i++) {
            soma += (s.charAt(i) - '0') * (n + 1 - i);
        }
        int r = (soma * 10) % 11;
        return r == 10 ? 0 : r;
    }
}
