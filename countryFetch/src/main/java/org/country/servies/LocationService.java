package org.country.servies;

import org.country.dto.CityBO;
import org.country.dto.CountryBO;
import org.country.dto.StateBO;

import org.country.entities.City;
import org.country.entities.Country;
import org.country.entities.State;

import org.country.repository.CountryRepository;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



@Service
public class LocationService {
    private final CountryRepository countryRepository;



    public LocationService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;

    }

    @Transactional(readOnly = true)
    public Map<String, Map<String, List<CityBO>>> getCountryStateCityMap() {

        Map<String, Map<String, List<CityBO>>> result = new HashMap<>();

        List<CountryBO> countries = countryEntityToDTO(countryRepository.findAll());



        for(CountryBO country : countries)
        {
            List<StateBO> states=  stateEntityToDTO(country.getStates());
            Map<String, List<CityBO>> cityStateWise = new HashMap<String, List<CityBO>>();
                for(StateBO state : states)
                {
                    cityStateWise.put(state.getStateName(),cityEntityToDTO(state.getCities()));

                }
            result.put(country.getCountryName(),cityStateWise);
        }
        System.out.println(result);
        return result;
    }

    private List<CityBO> cityEntityToDTO(List<City> cities)
    {
        List<CityBO> cityBoList = new ArrayList<CityBO>();
        for(City city : cities)
        {
            CityBO cityLocal = new CityBO();
            cityLocal.setCityId(city.getCityId());
            cityLocal.setCityName(city.getCityName());
            cityLocal.setState(city.getState());
            cityBoList.add(cityLocal);
        }
       return  cityBoList;
    }

    private List<StateBO> stateEntityToDTO(List<State> stateList)
    {
        List<StateBO> stateBo = new ArrayList<StateBO>();
        for(State stateObj : stateList){
            StateBO state = new StateBO();
            state.setCities(stateObj.getCities());
            state.setCountry(stateObj.getCountry());
            state.setStateId(stateObj.getStateId());
            state.setStateName(stateObj.getStateName());
            stateBo.add(state);
        }
        return  stateBo;
    }

    private List<CountryBO> countryEntityToDTO(List<Country> countryList)
    {
        List<CountryBO> countriesBo = new ArrayList<CountryBO>();
        for(Country country : countryList){
            CountryBO countryBO = new CountryBO();
            countryBO.setCountryId(country.getCountryId());
            countryBO.setCountryName(country.getCountryName());
            countryBO.setStates(country.getStates());
            countriesBo.add(countryBO);
        }

        return  countriesBo;
    }

    }

