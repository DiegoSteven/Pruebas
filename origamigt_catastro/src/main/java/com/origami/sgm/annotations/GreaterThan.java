/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.annotations;

import com.origami.sgm.annotations.config.GreaterMode;
import com.origami.sgm.annotations.validations.GreaterThanValidation;
import java.lang.annotation.Documented;
import static java.lang.annotation.ElementType.*;
import java.lang.annotation.Retention;
import static java.lang.annotation.RetentionPolicy.*;
import java.lang.annotation.Target;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

/**
 *
 * @author OrigamiDi1
 */
@Target({METHOD, FIELD, ANNOTATION_TYPE})
@Retention(RUNTIME)
@Constraint(validatedBy = GreaterThanValidation.class)
@Documented
public @interface GreaterThan {

    /**
     *
     * @return
     */
    String message() default "Valor debe ser mayor a 0";

    /**
     *
     * @return
     */
    double valor() default 0;

    /**
     *
     * @return
     */
    GreaterMode mode() default GreaterMode.GREATERTHAN;

    /**
     *
     * @return
     */
    Class<?>[] groups() default {};

    /**
     *
     * @return
     */
    Class<? extends Payload>[] payload() default {};

}
