package br.com.eutawan.ms_customer.enums;
import com.fasterxml.jackson.annotation.JsonCreator;

public enum Species {
    FELINO,
    CANINO,
    AVE;

    @JsonCreator
    public static Species fromString(String value) {
        if (value == null) {
            return null;
        } else {
            return Species.valueOf(value.toUpperCase());
        }
    }
}
