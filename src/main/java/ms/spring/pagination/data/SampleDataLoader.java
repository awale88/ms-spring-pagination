package ms.spring.pagination.data;

import com.github.javafaker.Faker;
import lombok.extern.slf4j.Slf4j;
import ms.spring.pagination.model.Address;
import ms.spring.pagination.model.Person;
import ms.spring.pagination.repo.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.IntStream;

@Component
@Slf4j
public class SampleDataLoader implements CommandLineRunner {

    private final PersonRepository repository;
    private final Faker faker;

    public SampleDataLoader(PersonRepository repository, Faker faker) {
        this.repository = repository;
        this.faker = faker;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Loading sample data ......");
        //create 50 rows of people in the database
        List<Person> people = IntStream.rangeClosed(1, 50)
                .mapToObj(p -> new Person(
                        faker.name().firstName(),
                        faker.name().lastName(),
                        faker.phoneNumber().cellPhone(),
                        faker.internet().emailAddress(),

                        new Address(
                                faker.address().streetAddress(),
                                faker.address().city(),
                                faker.address().state(),
                                faker.address().zipCode()
                        )
                )).toList();
        repository.saveAll(people);
    }
}
