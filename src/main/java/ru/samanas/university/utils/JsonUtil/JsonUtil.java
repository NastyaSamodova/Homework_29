package ru.samanas.university.utils.JsonUtil;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static void write(Object obj, String fileName) {
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(fileName), obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}