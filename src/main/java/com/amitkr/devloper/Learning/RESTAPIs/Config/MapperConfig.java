package com.amitkr.devloper.Learning.RESTAPIs.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration            // it say that we will make different bean in it

public class MapperConfig {

    @Bean  //it helps in managing specific classes if bean is bing made then that will be the functionality of object
    //2nd method to make bean is @component.@Service (Stereotype notations)
    public ModelMapper modelMapper(){
        return  new ModelMapper();
    }
}
