package org.ibarra.catastro.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

public class JasperreportsObjectInputStream extends ObjectInputStream {

    public JasperreportsObjectInputStream(InputStream in) throws IOException {
        super(in);
    }

    @Override
    protected Class<?> resolveClass(ObjectStreamClass desc) throws ClassNotFoundException, IOException {
        /*if (desc.getName().equals("net.sf.jasperreports.engine.base.JRBaseReport")) {
            try {
                Class<?> cls = Class.forName(desc.getName());
                JRBaseReport report = (JRBaseReport) cls.newInstance();
                Constructor<?> constructor = cls.getDeclaredConstructor();
                constructor.setAccessible(true);
                Object reportInstance = constructor.newInstance();
                System.out.println("report " + report.getColumnCount());

                Field columnCountField = cls.getDeclaredField("columnCount");
                columnCountField.setAccessible(true);
                System.out.println("\\\\\\\\ " + columnCountField + " " + columnCountField.getType());

                Object columnCountValue = null;
                try {
                    columnCountValue = columnCountField.get(reportInstance);
                    System.out.println("Column " + columnCountValue);
                } catch (Exception e) {
                    System.out.println("Error al obtener el valor del campo: " + e.getMessage());
                }
                if (columnCountValue == null || !(columnCountValue instanceof Integer)) {
                    columnCountField.set(reportInstance, 10);
                }
                System.out.println("ColumnCount ajustado correctamente: " + columnCountField.get(reportInstance));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }*/
        return super.resolveClass(desc);
    }
}