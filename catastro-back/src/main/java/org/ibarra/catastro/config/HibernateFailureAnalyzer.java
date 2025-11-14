package org.ibarra.catastro.config;

import org.springframework.beans.factory.BeanCreationException;
import org.springframework.boot.diagnostics.AbstractFailureAnalyzer;
import org.springframework.boot.diagnostics.FailureAnalysis;
import org.springframework.stereotype.Component;

@Component
public class HibernateFailureAnalyzer extends AbstractFailureAnalyzer<BeanCreationException> {

    @Override
    protected FailureAnalysis analyze(Throwable rootFailure, BeanCreationException cause) {
        if (cause.getMessage().contains("entityManagerFactory")) {
            String description = "Error al crear EntityManagerFactory. Posibles causas:\n" +
                    "1. Conflicto en mapeo de entidades (relación OneToOne/ManyToOne mal configurada)\n" +
                    "2. Tipo de dato incorrecto en relaciones JPA\n" +
                    "3. Conflicto entre anotaciones JPA y Hibernate\n" +
                    "\nStack trace completo:";

            String action = "Revise las entidades JPA, especialmente:\n" +
                    "- Verifique anotaciones @OneToOne, @ManyToOne, @JoinColumn\n" +
                    "- Asegúrese que los tipos de datos en relaciones sean entidades, no tipos básicos\n" +
                    "- Revise imports de anotaciones (javax.persistence vs jakarta.persistence)";

            return new FailureAnalysis(description, action, cause);
        }
        return null;
    }
}