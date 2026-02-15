package com.teste.emailapi.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = Validador.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidacaoIntegracao {
	String message() default "Dados inválidos para o tipo informado";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
