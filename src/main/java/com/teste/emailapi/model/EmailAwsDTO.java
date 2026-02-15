package com.teste.emailapi.model;

import java.io.Serializable;

public class EmailAwsDTO implements Serializable{

	private static final long serialVersionUID = 2198851913554638688L;
	
	private String recipient;
	private String recipientName;
	private String sender;
	private String subject;
	private String content;
	
	public EmailAwsDTO(EmailDTO email) {
		this.recipient = email.getEmailDestinatario();
		this.recipientName = email.getNomeDestinatario();
		this.sender = email.getEmailRemetente();
		this.subject = email.getAssunto();
		this.content = email.getConteudo();
	}
	
	public String getRecipient() {
		return recipient;
	}
	public void setRecipient(String recipient) {
		this.recipient = recipient;
	}
	public String getRecipientName() {
		return recipientName;
	}
	public void setRecipientName(String recipientName) {
		this.recipientName = recipientName;
	}
	public String getSender() {
		return sender;
	}
	public void setSender(String sender) {
		this.sender = sender;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	
}
