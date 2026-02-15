package com.teste.emailapi.model;

import java.io.Serializable;

import com.teste.emailapi.util.ValidacaoIntegracao;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@ValidacaoIntegracao
public class EmailDTO implements Serializable{

	private static final long serialVersionUID = -9022854527492162088L;
	
	@NotBlank(message = "Campo obrigatório")
	@Email(message="E-mail inválido")
	private String emailDestinatario;
	
	@NotBlank(message = "Campo obrigatório")
	private String nomeDestinatario;
	
	@NotBlank(message = "Campo obrigatório")
	@Email(message="E-mail inválido")
	private String emailRemetente;
	
	@NotBlank(message = "Campo obrigatório")
	private String assunto;
	
	@NotBlank(message = "Campo obrigatório")
	private String conteudo;
	
	public String getEmailDestinatario() {
		return emailDestinatario;
	}
	public void setEmailDestinatario(String emailDestinatario) {
		this.emailDestinatario = emailDestinatario;
	}
	public String getNomeDestinatario() {
		return nomeDestinatario;
	}
	public void setNomeDestinatario(String nomeDestinatario) {
		this.nomeDestinatario = nomeDestinatario;
	}
	public String getEmailRemetente() {
		return emailRemetente;
	}
	public void setEmailRemetente(String emailRemetente) {
		this.emailRemetente = emailRemetente;
	}
	public String getAssunto() {
		return assunto;
	}
	public void setAssunto(String assunto) {
		this.assunto = assunto;
	}
	public String getConteudo() {
		return conteudo;
	}
	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}

}
