package de.schauderhaft.threeway.yem;

import org.springframework.data.annotation.Id;

public class Indicateur {

    @Id
    Long id;
    String name;

    public static Indicateur create(String name) {
        Indicateur course = new Indicateur();
        course.name = name;
        return course;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
