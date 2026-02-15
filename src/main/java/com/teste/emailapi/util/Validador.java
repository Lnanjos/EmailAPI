package com.teste.emailapi.util;

import org.springframework.core.env.Environment;

import com.teste.emailapi.model.EmailDTO;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class Validador implements ConstraintValidator<ValidacaoIntegracao, EmailDTO> {

	private Environment environment;

	public Validador(Environment env) {
		this.environment = env;
	}

	@Override
	public boolean isValid(EmailDTO value, ConstraintValidatorContext context) {
		boolean valido = true;
		String integracao = environment.getProperty("mail.integracao");

		if (integracao.equals("AWS")) {
			
			valido = value.getEmailDestinatario().length() <= 45;
			
			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("E-mail do destinatário inválido, máximo 45 caracteres!")
						.addPropertyNode("emailDestinatario").addConstraintViolation();
				return valido;
			}
			
			valido = value.getNomeDestinatario().length() <= 60;
			
			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("Nome do destinatário inválido, máximo 60 caracteres!")
						.addPropertyNode("nomeDestinatario").addConstraintViolation();
				return valido;
			}
			
			valido = value.getEmailRemetente().length() <= 45;
			
			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("-Email do remetente inválido, máximo 45 caracteres!")
						.addPropertyNode("emailRementente").addConstraintViolation();
				return valido;
			}
			
			valido = value.getAssunto().length() <= 120;
			
			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("Assunto inválido, máximo 120 caracteres!")
						.addPropertyNode("assunto").addConstraintViolation();
				return valido;
			}
			
			valido = value.getConteudo().length() <= 256;
			
			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("Conteúdo inválido, máximo 256 caracteres!")
						.addPropertyNode("conteudo").addConstraintViolation();
				return valido;
			}
		}

		if (integracao.equals("OCI")) {

			valido = value.getEmailDestinatario().length() <= 40;

			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("E-mail do destinatário inválido, máximo 40 caracteres!")
						.addPropertyNode("emailDestinatario").addConstraintViolation();
				return valido;
			}

			valido = value.getNomeDestinatario().length() <= 50;

			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("Nome do destinatário inválido, máximo 50 caracteres!")
						.addPropertyNode("nomeDestinatario").addConstraintViolation();
				return valido;
			}

			valido = value.getEmailRemetente().length() <= 40;

			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("E-mail do remetente inválido, máximo 40 caracteres!")
						.addPropertyNode("emailRemetente").addConstraintViolation();
				return valido;
			}

			valido = value.getAssunto().length() <= 100;

			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("Assunto inválido, máximo 100 caracteres!")
						.addPropertyNode("assunto").addConstraintViolation();
				return valido;
			}

			valido = value.getConteudo().length() <= 250;

			if (!valido) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate("Conteúdo inválido, máximo 250 caracteres!")
						.addPropertyNode("conteudo").addConstraintViolation();
				return valido;
			}
		}
		return valido;
	}

}
