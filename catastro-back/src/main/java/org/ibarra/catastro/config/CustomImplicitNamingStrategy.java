package org.ibarra.catastro.config;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.ImplicitForeignKeyNameSource;
import org.hibernate.boot.model.naming.ImplicitNamingStrategyJpaCompliantImpl;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Estrategia global para nombrar FKs como: <tabla>_<col1>[_<colN>]_fkey
 * Ajusta automáticamente a minúsculas y respeta el límite de 63 caracteres de PostgreSQL.
 */
public class CustomImplicitNamingStrategy extends ImplicitNamingStrategyJpaCompliantImpl {

    @Override
    public Identifier determineForeignKeyName(ImplicitForeignKeyNameSource source) {
        try {
            String table = source.getTableName().getText();
            String cols = source.getColumnNames().stream()
                    .map(Identifier::getText)
                    .collect(Collectors.joining("_"));

            String base = (table + "_" + (cols.isBlank() ? "fk" : cols) + "_fkey")
                    .toLowerCase(Locale.ROOT);

            String name = shortenTo63(base);
            return toIdentifier(name, source.getBuildingContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return super.determineForeignKeyName(source);
    }

    private static String shortenTo63(String input) {
        try {
            final int PG_MAX = 63;
            if (input.length() <= PG_MAX) {
                return input;
            }
            String hash = shortHash(input);
            // Reservamos 1 para '_' y 8 para hash => 9
            int headLen = PG_MAX - 1 - hash.length();
            String head = input.substring(0, Math.max(0, headLen));
            return head + "_" + hash;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return input;
    }

    private static String shortHash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] b = md.digest(input.getBytes(StandardCharsets.UTF_8));
            // 8 chars de hash (hex) es suficiente para evitar colisiones prácticas en nombres de constraints
            StringBuilder sb = new StringBuilder(8);
            for (int i = 0; i < 4; i++) {
                sb.append(String.format("%02x", b[i]));
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return Integer.toHexString(input.hashCode());
        }
    }
}