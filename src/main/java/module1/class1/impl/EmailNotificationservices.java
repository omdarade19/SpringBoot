package module1.class1.impl;

import module1.class1.Notificationservices;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Emailnotifyer")
public class EmailNotificationservices implements Notificationservices {


    @Override
    public void send(String message) {
        System.out.println("Email sending..."+message);
    }
}
