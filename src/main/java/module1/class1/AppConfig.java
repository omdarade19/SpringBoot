package module1.class1;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {


    @Bean
    @Scope("prototype")
    public Paymentservices paymentservices(){

        return new Paymentservices();
    }
}
