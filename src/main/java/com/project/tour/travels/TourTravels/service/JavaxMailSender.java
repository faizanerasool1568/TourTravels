package com.project.tour.travels.TourTravels.service;

import java.util.Map;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.Message.RecipientType;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.util.StringUtils;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.dto.MailDTO;

public class JavaxMailSender {

	private final Properties mailProps;
	private final static Logger logger = LoggerFactory.getLogger(JavaxMailSender.class);

	private final String username;
	private final String password;
	private final String senderName;
	private @Autowired WebAppProperties props;
	private ApplicationContext applicationContext;

	public JavaxMailSender(String smtpHost, Integer smtpPort, String username, String password, String senderName,
			Map<String, String> properties) {
		this.username = username;
		this.senderName = senderName;
		mailProps = new Properties();
		mailProps.put("mail.smtp.host", smtpHost);
		mailProps.put("mail.smtp.port", smtpPort);
		mailProps.put("mail.smtp.connectiontimeout", "100000");
		mailProps.put("mail.smtp.timeout", "100000");
		this.password = password;
		mailProps.putAll(properties);
	}

	public void sendMail(MailDTO mailDto) {
		try {
			boolean skipEmailSending = props.getMail().isSkipEmailSending();
			logger.info("Mail Client - Javax Mail Selected skip flag {}", skipEmailSending);
			if (!skipEmailSending && StringUtils.hasLength(mailDto.getMessageTo())) {
				sendMail(mailDto.getMessageTo(), mailDto.getMessageSubject(), getContent(mailDto),
						mailDto.getAttachmentPath());
			} else {
				logger.info("EMail Address is Empty or skipEmailSending is true in config file");
			}

		} catch (RuntimeException e) {
			logger.info("EMail Address Sent Error " + e);

		}
	}

	public String getContent(MailDTO mailDto) {
		Context ctx = new Context();
		if (mailDto.getModel() != null) {
			ctx.setVariables(mailDto.getModel());
		}
		logger.info("Template processing for mail....");
		TemplateEngine engine = this.applicationContext.getBean("emailTemplateEngine", TemplateEngine.class);
		return engine.process(mailDto.getMessageTemplate(), ctx);
	}

	public void sendMail(String toEmail, String subject, String messageText, String attachmentPath) {
		if (logger.isTraceEnabled()) {
			logger.trace("MAIL Content : {} ", messageText);
		}
		Session session = createSession();
		this.sendMail(toEmail, subject, messageText, attachmentPath, null, session);
	}

	public Session createSession() {
		Session session = null;
		if (mailProps.get("mail.smtp.auth") != null && "true".equals(mailProps.get("mail.smtp.auth"))) {
			logger.info("Creating Mail Session using hasAuth...");
			String[] credentials = password.split(":");
			session = Session.getInstance(mailProps, new javax.mail.Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(credentials[0], credentials[1]);
				}
			});
		} else {
			logger.info("Creating Mail Session....");
			session = Session.getInstance(mailProps);
		}
		session.setDebug(false);
		return session;
	}

	public void sendMail(String toEmail, String subject, String messageText, String attachmentPath, String replyTo,
			Session session) {
		if (logger.isTraceEnabled()) {
			logger.trace("MAIL Content : {} ", messageText);
		}
		try {
			logger.info("Creating Message part...");
			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(this.username, senderName));
			InternetAddress[] iaddress = InternetAddress.parse(toEmail);
			message.setRecipients(RecipientType.TO, iaddress);
			message.setSubject(subject);
			if (org.apache.commons.lang3.StringUtils.isNotBlank(replyTo))
				message.setReplyTo(InternetAddress.parse(replyTo));

			logger.info("Creating Message Body part...Content");
			// Create the message part
			BodyPart messageBodyPart = new MimeBodyPart();
			messageBodyPart.setContent(messageText, "text/html; charset=UTF-8");
			// Create a multipart message
			Multipart multipart = new MimeMultipart();

			// Set text message part
			multipart.addBodyPart(messageBodyPart);
			logger.info("the attachment as part of this email is {} ", attachmentPath);
			if (attachmentPath != null) {
				logger.info("Creating Message Attachment part...Attachment");
				// Part two is attachment
				MimeBodyPart messageBodyPart1 = new MimeBodyPart();
				DataSource source = new FileDataSource(attachmentPath);
				messageBodyPart1.setDataHandler(new DataHandler(source));
				messageBodyPart1.setFileName(source.getName());
				multipart.addBodyPart(messageBodyPart1);
			}

			// Send the complete message parts
			message.setContent(multipart);
			logger.info("About to Send Mail to {}", toEmail);
			Transport.send(message);
			logger.info("Email send to {} Successfully", toEmail);
		} catch (Exception ex) {
			logger.info("Failed to send Email to {} ", toEmail);
			logger.info("ERROR sending email Error: {}", ex.getMessage());
			logger.info(ex.getMessage(), ex);
			throw new RuntimeException(ex);
		}
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

}
