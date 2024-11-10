package com.example.freelasdb.freelasdb;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TipoUsuarioConverter implements AttributeConverter<User.TipoUsuario, String> {

    @Override
    public String convertToDatabaseColumn(User.TipoUsuario tipoUsuario) {
        return tipoUsuario == null ? null : tipoUsuario.name().toLowerCase();
    }

    @Override
    public User.TipoUsuario convertToEntityAttribute(String dbData) {
        return dbData == null ? null : User.TipoUsuario.valueOf(dbData.toUpperCase());
    }
}
