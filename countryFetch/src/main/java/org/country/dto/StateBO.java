package org.country.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.country.entities.City;
import org.country.entities.Country;

import java.util.List;


@Getter
@Setter
@EqualsAndHashCode
public class StateBO {

    private Long stateId;

    private String stateName;

    private Country country;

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

