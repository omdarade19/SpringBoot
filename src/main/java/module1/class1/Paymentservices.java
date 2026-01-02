package module1.class1;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Paymentservices {


    public void pay(){

        System.out.println("Paying");
    }

    @PostConstruct
    public void afterinit(){
        System.out.println("Before paying");
    }

    @PreDestroy
    public void beforedestroy(){
        System.out.println("after payment done");
    }
}
