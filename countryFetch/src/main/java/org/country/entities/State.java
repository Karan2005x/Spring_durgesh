package org.country.entities;

import lombok.*;

import javax.persistence.*;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "state")
@Getter
@Setter
@EqualsAndHashCode
public class State {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stateId;

    private String stateName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id")
    private Country country;

    @OneToMany(mappedBy = "state", cascade = CascadeType.ALL)
    private List<City> cities;

    @Override
    public String toString() {
        return "State{" +
                "id=" + stateId +
                ", stateName='" + stateName + '\'' +
                ", countryId=" + (country != null ? country.getCountryId() : null) +
                '}';
    }

}

