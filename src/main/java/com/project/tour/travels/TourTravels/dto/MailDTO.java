package com.project.tour.travels.TourTravels.dto;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public class MailDTO extends AbstractDTO {
	/**
	 * 
	 */
	private static final long serialVersionUID = -3939787006287389385L;

	private final String messageTo;
	private final String messageSubject;
	private final Map<String, Object> model;
	private final String messageTemplate;
	private final String attachmentPath;
	private List<String> messageBCC;
	private List<String> attachments;

	public MailDTO(String messageTo, String messageSubject, Map<String, Object> model, String messageTemplate) {
		this.messageTo = messageTo;
		this.messageSubject = messageSubject;
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachmentPath = null;
		this.messageBCC = null;
	}

	public MailDTO(List<String> messageBCC, String messageSubject, Map<String, Object> model, String messageTemplate) {
		this.messageBCC = messageBCC;
		this.messageSubject = messageSubject;
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachmentPath = null;
		this.messageTo = null;
	}

	/**
	 * for SMS
	 * 
	 * @param model
	 * @param messageTemplate
	 */
	public MailDTO(String mobileNumber, Map<String, Object> model, String messageTemplate, Locale locale) {
		this.messageTo = mobileNumber;
		this.messageSubject = "";
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachmentPath = null;
		this.messageBCC = null;
	}

	public MailDTO(String messageTo, String messageSubject, Map<String, Object> model, String messageTemplate,
			Locale locale) {
		this.messageTo = messageTo;
		this.messageSubject = messageSubject;
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachmentPath = null;
		this.messageBCC = null;
	}

	public MailDTO(String messageTo, String messageSubject, Map<String, Object> model, String messageTemplate,
			String attachmentPath) {
		this.messageTo = messageTo;
		this.messageSubject = messageSubject;
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachmentPath = attachmentPath;
		this.messageBCC = null;
	}

	public MailDTO(List<String> messageBCC, String messageSubject, Map<String, Object> model, String messageTemplate,
			Locale locale) {
		this.messageTo = null;
		this.messageSubject = messageSubject;
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachmentPath = null;
		this.messageBCC = messageBCC;
	}

	public MailDTO(List<String> messageBCC, String messageSubject, Map<String, Object> model, String messageTemplate,
			List<String> attachments) {
		this.messageTo = null;
		this.messageSubject = messageSubject;
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachments = attachments;
		this.messageBCC = messageBCC;
		this.attachmentPath = null;
	}

	public MailDTO(String messageTo, String messageSubject, Map<String, Object> model, String messageTemplate,
			List<String> attachments) {
		this.messageTo = messageTo;
		this.messageSubject = messageSubject;
		this.model = model;
		this.messageTemplate = messageTemplate;
		this.attachmentPath = null;
		this.messageBCC = null;
		this.attachments = attachments;
	}

	public String getMessageTo() {
		return messageTo;
	}

	public String getMessageSubject() {
		return messageSubject;
	}

	public Map<String, Object> getModel() {
		return model;
	}

	public String getMessageTemplate() {
		return messageTemplate.contains(".txt") ? messageTemplate : messageTemplate.concat(".html");
	}

	public String getAttachmentPath() {
		return attachmentPath;
	}

	public List<String> getMessageBCC() {
		return messageBCC;
	}

	public void setMessageBCC(List<String> messageBCC) {
		this.messageBCC = messageBCC;
	}

	public List<String> getAttachments() {
		return attachments;
	}

	public void setAttachments(List<String> attachments) {
		this.attachments = attachments;
	}

}
