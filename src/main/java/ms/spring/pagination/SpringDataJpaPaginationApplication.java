package ms.spring.pagination;

import com.github.javafaker.Faker;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringDataJpaPaginationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpaPaginationApplication.class, args);
	}

    @Bean
    public Faker faker(){
        return new Faker();
    }
}
