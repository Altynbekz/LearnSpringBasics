package spring.code.project.learning.configs;

import org.springframework.context.annotation.Bean;
import org.modelmapper.ModelMapper;


public class ModelMapperConfig {
    @Bean
    public ModelMapper getModelMapper() {
        return new ModelMapper();
    }
}
