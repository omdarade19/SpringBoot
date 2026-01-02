package module1.class1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Class1Application implements CommandLineRunner {

	@Autowired
	Paymentservices paymentservicesobj;

	public static void main(String[] args) {
		SpringApplication.run(Class1Application.class, args);


	}

	@Override
	public void run(String... args) throws Exception {

//		System.out.println(paymentservicesobj.hashCode());
//		System.out.println(paymentservicesobj.hashCode());

    paymentservicesobj.pay();
		paymentservicesobj.pay();
	}
}
