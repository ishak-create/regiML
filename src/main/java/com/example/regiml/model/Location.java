package com.example.regiml.model;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter

public class Location {
    @Size(min = 5, max = 100)
    private String street;
    @Size(min = 2, max = 30)
    private String city;
    @Size(min = 2, max = 30)
    private String state;
    @Size(min = 2, max = 30)
    private String country;
    @Pattern(regexp = "[+-](?:(?:0?[0-9]|1[0-7]):[0-5][0-9]|18:00)")
    private String timezone;
}
