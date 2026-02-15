package com.teste.emailapi.model;

import java.io.Serializable;

public class EmailOciDTO implements Serializable{

	private static final long serialVersionUID = -1173957417298972848L;
	
	private String recipientEmail;
	private String recipientName;
	private String senderEmail;
	private String subject;
	private String body;
	
	public EmailOciDTO(EmailDTO email) {
		this.recipientEmail = email.getEmailDestinatario();
		this.recipientName = email.getNomeDestinatario();
		this.senderEmail = email.getEmailRemetente();
		this.subject = email.getAssunto();
		this.body = email.getConteudo();
	}
	
	
	public String getRecipientEmail() {
		return recipientEmail;
	}
	public void setRecipientEmail(String recipientEmail) {
		this.recipientEmail = recipientEmail;
	}
	public String getRecipientName() {
		return recipientName;
	}
	public void setRecipientName(String recipientName) {
		this.recipientName = recipientName;
	}
	public String getSenderEmail() {
		return senderEmail;
	}
	public void setSenderEmail(String senderEmail) {
		this.senderEmail = senderEmail;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	
}
