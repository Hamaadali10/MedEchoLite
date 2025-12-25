package com.ss.medecho.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.InputStream;

@Configuration
public class ReferenceConfig {

    @Bean
    public ReferenceValues referenceValues() {
        try (InputStream in = new ClassPathResource("reference-values.yml").getInputStream()) {

            LoaderOptions options = new LoaderOptions();
            Constructor constructor = new Constructor(ReferenceValues.class, options);
            Yaml yaml = new Yaml(constructor);

            ReferenceValues values = yaml.load(in);
            return (values != null) ? values : new ReferenceValues();

        } catch (Exception e) {
            throw new IllegalStateException("Failed to load reference-values.yml from classpath", e);
        }
    }
}
