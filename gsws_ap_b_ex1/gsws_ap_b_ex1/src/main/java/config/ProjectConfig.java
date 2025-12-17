package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import parrot.Parrot;
import person.Person;

@Configuration
public class ProjectConfig {

    @Bean
    public Parrot parrot (){
        Parrot p = new Parrot();
        p.setName("Victor");
        return p;
    }

    @Bean
    public Person person(Parrot parrot){
        Person p = new Person(parrot);
        p.setName("Robert");
        return p;
    }
}
