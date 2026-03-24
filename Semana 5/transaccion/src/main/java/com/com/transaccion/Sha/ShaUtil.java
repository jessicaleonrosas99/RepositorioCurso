package com.com.transaccion.Sha;

import java.security.MessageDigest;

public class ShaUtil {
    public static String generarSHA512(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] bytes = md.digest(data.getBytes());

            StringBuilder sb = new StringBuilder();

            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }

            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error generando SHA", e);
        }
    }
}
