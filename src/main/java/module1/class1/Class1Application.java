package module1.class1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Class1Application implements CommandLineRunner {



//	final Notificationservices notificationservicesobj;
//
//	public Class1Application(Notificationservices notificationservicesobj){
//		this.notificationservicesobj = notificationservicesobj;
//	}

	@Autowired
	Map<String, Notificationservices> NotificationservicesMap = new HashMap<>();



	public static void main(String[] args) {
		SpringApplication.run(Class1Application.class, args);


	}

	@Override
	public void run(String... args) throws Exception {

//        notificationservicesobj.send("hello");

		for(var notificationservices : NotificationservicesMap.entrySet()){
			System.out.println(notificationservices.getKey());
			notificationservices.getValue().send("hello");
		}
	}
}
