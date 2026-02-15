package com.teste.emailapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.teste.emailapi.model.EmailAwsDTO;
import com.teste.emailapi.model.EmailDTO;
import com.teste.emailapi.model.EmailOciDTO;

import jakarta.validation.Valid;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("email")
public class EmailController {

	@Autowired
	Environment environment;

	@PostMapping(path = "enviar")
	public ResponseEntity<?> enviarEmail(@Valid @RequestBody EmailDTO email) {
		String integracao = environment.getProperty("mail.integracao");

		if (integracao == null || (!integracao.equals("OCI") && !integracao.equals("AWS"))) {
			System.err.println("Sistema com configuração inesperada!");
			throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Sistema com configuração inesperada!");
		}
		
		ObjectMapper mapper = new ObjectMapper();
		if (integracao.equals("OCI")) {
			EmailOciDTO emailOciDTO = new EmailOciDTO(email);
			System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(emailOciDTO));
		} else {
			EmailAwsDTO emailAwsDTO = new EmailAwsDTO(email);
			System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(emailAwsDTO));
		}
		
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

}
