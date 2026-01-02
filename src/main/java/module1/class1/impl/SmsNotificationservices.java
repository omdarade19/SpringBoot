package module1.class1.impl;

import module1.class1.Notificationservices;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("Smsnotifyer")
public class SmsNotificationservices implements Notificationservices {
    @Override
    public void send(String message) {
        System.out.println("Sms sending..."+message);
    }
}
