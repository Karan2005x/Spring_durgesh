package org.country.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.country.entities.State;
import java.util.List;


@Getter
@Setter
@EqualsAndHashCode
public class CountryBO {

    private Long countryId;
    private String countryName;
    private List<State> states;

    @Override
    public String toString() {
        return "Country{" +
                "id=" + countryId +
                ", name='" + countryName + '\'' +
                '}';
    }
}
