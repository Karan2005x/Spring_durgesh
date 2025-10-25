package org.country.entities;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "city")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cityId;
    private String cityName;

    @ManyToOne
    @JoinColumn(name = "state_id") // column in the `city` table
    private State state;
}