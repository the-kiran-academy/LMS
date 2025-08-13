package com.lms.api.mail;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import lombok.RequiredArgsConstructor; 

@Service
@RequiredArgsConstructor
public class MailService {

  private final JavaMailSender mailSender;
  private final TemplateEngine templateEngine; // if using Thymeleaf
  
 

  @Value("${app.mail}")
  private String from;

  @Async("asyncExecutor")
  public void sendText(String to, String subject, String text) {
	  //t2
    SimpleMailMessage msg = new SimpleMailMessage();
    msg.setFrom(from);
    msg.setTo(to);
    msg.setSubject(subject);
    msg.setText(text);
    mailSender.send(msg);
  }
  
  @Async("asyncExecutor")
	public void sendOtp(String to, String subject, String otp) throws MessagingException {
	  //t2
	  String[] otpDigits = otp.split("");
	  
	  
	  Context context = new Context();
      context.setVariable("otpDigits", Arrays.asList(otpDigits));
      
   String text=   templateEngine.process("otp-template", context);
	  
   MimeMessage mime = mailSender.createMimeMessage();
 MimeMessageHelper helper = new MimeMessageHelper(
     mime, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED, StandardCharsets.UTF_8.name());
    helper.setFrom(from);
    helper.setTo(to);
    helper.setSubject(subject);
    helper.setText(text,true);
    mailSender.send(mime);
  }


//  public void sendHtml(String to, String subject, String html) throws MessagingException {
//    MimeMessage mime = mailSender.createMimeMessage();
//    MimeMessageHelper helper = new MimeMessageHelper(
//        mime, MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED, StandardCharsets.UTF_8.name());
//    helper.setFrom(from);
//    helper.setTo(to);
//    helper.setSubject(subject);
//    helper.setText(html, true); // true = HTML
//    mailSender.send(mime);
//  }
//
//  public void sendWithAttachment(String to, String subject, String html, Resource attachment)
//      throws MessagingException {
//    MimeMessage mime = mailSender.createMimeMessage();
//    MimeMessageHelper helper = new MimeMessageHelper(mime, true, StandardCharsets.UTF_8.name());
//    helper.setFrom(from);
//    helper.setTo(to);
//    helper.setSubject(subject);
//    helper.setText(html, true);
//    helper.addAttachment(attachment.getFilename(), attachment);
//    mailSender.send(mime);
//  }
//
//  public void sendWithInlineImage(String to, String subject, String htmlWithImgTagCid,
//                                  Resource image, String contentId) throws MessagingException {
//    MimeMessage mime = mailSender.createMimeMessage();
//    MimeMessageHelper helper = new MimeMessageHelper(mime, true, StandardCharsets.UTF_8.name());
//    helper.setFrom(from);
//    helper.setTo(to);
//    helper.setSubject(subject);
//    helper.setText(htmlWithImgTagCid, true);
//    helper.addInline(contentId, image); // <img src="cid:logoCid">
//    mailSender.send(mime);
//  }
//
//  public void sendUsingTemplate(String to, String subject, String templateName, Map<String, Object> model)
//      throws MessagingException {
//    Context ctx = new Context();
//    ctx.setVariables(model);
//    String html = templateEngine.process(templateName, ctx);
//    sendHtml(to, subject, html);
//  }


}
