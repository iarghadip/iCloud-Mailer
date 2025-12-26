import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class Mail {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("{\"success\": false}");
            return;
        }

        String to = args[0];
        String from = "";
        String appPassword = "";

        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.mail.me.com");
        props.put("mail.smtp.port", "465");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.enable", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, appPassword);
            }
        });

        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject("Test Email");
            message.setText("Hello — this is a test email sent using JavaMail via iCloud SMTP.");

            Transport.send(message);
            System.out.println("{\"success\": true}");
        } catch (MessagingException e) {
            System.out.println("{\"success\": false}");
        }
    }
}