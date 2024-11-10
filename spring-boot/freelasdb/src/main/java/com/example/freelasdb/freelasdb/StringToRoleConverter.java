package com.example.freelasdb.freelasdb;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToRoleConverter implements Converter<String, User.Role> {

    @Override
    public User.Role convert(String source) {
        return User.Role.valueOf(source.toUpperCase());
    }
}