package org.country.dto;

import lombok.*;
import org.country.entities.State;

@Getter
@Setter
@ToString

public class CityBO {

    private Long cityId;
    private String cityName;
    private State state;
}