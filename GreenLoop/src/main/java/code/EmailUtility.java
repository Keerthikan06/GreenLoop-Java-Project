/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package code;
import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;

/**
 *
 * @author workspace2
 */

public class EmailUtility {


    // Configuration - Change these to your actual SMTP details
    private static final String HOST = "smtp.gmail.com";
    private static final String PORT = "587"; // TLS Port
    private static final String SENDER_EMAIL = "shajishankarVR@gmail.com";
    private static final String PASSWORD = "docc fhhd rirb ovoj"; 

    public static void sendEmail(String recipient, String subject, String htmlMessage) throws MessagingException {
        // 1. Set SMTP server properties
        Properties properties = new Properties();
        properties.put("mail.smtp.host", HOST);
        properties.put("mail.smtp.port", PORT);
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true"); // Secure connection

        // 2. Create a session with authentication
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SENDER_EMAIL, PASSWORD);
            }
        });

        // 3. Draft the message
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(SENDER_EMAIL));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
        message.setSubject(subject);
        
        // Using Content-Type "text/html" allows you to send styled emails
        message.setContent(htmlMessage, "text/html; charset=utf-8");

        // 4. Send the email
        Transport.send(message);
        System.out.println("Email sent successfully to: " + recipient);
    }

    
}
