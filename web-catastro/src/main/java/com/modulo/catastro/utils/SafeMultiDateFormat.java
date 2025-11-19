package com.modulo.catastro.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SafeMultiDateFormat extends DateFormat {
    private final List<String> formats = Arrays.asList(
            "yyyy-MM-dd HH:mm:ss",
            "yyyy-MM-dd",
            "dd/MM/yyyy",
            "dd/MM/yyyy HH:mm:ss",
            "MM/dd/yyyy",
            "MM/dd/yyyy HH:mm:ss",
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd'T'HH:mm:ss.SSSZ",
            "yyyy-MM-dd'T'HH:mm:ss.SSSXXX",
            "yyyy-MM-dd'T'HH:mm:ss'Z'",
            "yyyy-MM-dd'T'HH:mm:ssZ",
            "yyyy-MM-dd'T'HH:mm:ssXXX",
            "EEE MMM dd HH:mm:ss zzz yyyy"
    );

    private final SimpleDateFormat defaultFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    @Override
    public StringBuffer format(Date date, StringBuffer toAppendTo, java.text.FieldPosition fieldPosition) {
        synchronized (defaultFormat) {
            return defaultFormat.format(date, toAppendTo, fieldPosition);
        }
    }

    @Override
    public Date parse(String source, java.text.ParsePosition pos) {
        if (source == null || source.trim().isEmpty()) {
            pos.setIndex(1);
            return null;
        }

        String trimmedSource = source.trim();

        // Intentar con cada formato
        for (String formatStr : formats) {
            SimpleDateFormat sdf = new SimpleDateFormat(formatStr, Locale.US);
            sdf.setLenient(false);

            synchronized (sdf) {
                try {
                    Date date = sdf.parse(trimmedSource);
                    if (date != null) {
                        pos.setIndex(trimmedSource.length());
                        return date;
                    }
                } catch (ParseException e) {
                    // Continuar con el siguiente formato
                }
            }
        }

        // Si ningún formato funciona, intentar con el formato por defecto de manera más permisiva
        synchronized (defaultFormat) {
            try {
                defaultFormat.setLenient(true);
                Date date = defaultFormat.parse(trimmedSource);
                pos.setIndex(trimmedSource.length());
                return date;
            } catch (ParseException e) {
                pos.setErrorIndex(0);
                return null;
            }
        }
    }

    @Override
    public Date parse(String source) throws ParseException {
        ParsePosition pos = new ParsePosition(0);
        Date result = parse(source, pos);
        if (result == null || pos.getErrorIndex() >= 0) {
            throw new ParseException("Unparseable date: \"" + source + "\". Supported formats: " + formats, pos.getErrorIndex());
        }
        return result;
    }

    @Override
    public Object clone() {
        SafeMultiDateFormat cloned = new SafeMultiDateFormat();
        cloned.defaultFormat.setTimeZone(this.defaultFormat.getTimeZone());
        return cloned;
    }
}
