package com.company.researchpaperapi.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;

public class JSONUtil {
    private final static ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T readFileToObject(String fileName, Class<T> clazz) throws Exception {
        ClassPathResource resource = new ClassPathResource(fileName);
        InputStream inputStream = resource.getInputStream();
        return objectMapper.readValue(inputStream, clazz);
    }
}
