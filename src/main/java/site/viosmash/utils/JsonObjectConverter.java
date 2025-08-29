package site.viosmash.utils;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class JsonObjectConverter implements AttributeConverter<Object, String> {
    @Override
    public String convertToDatabaseColumn(Object attribute) {
        return "";
    }

    @Override
    public Object convertToEntityAttribute(String dbData) {
        return null;
    }
}
