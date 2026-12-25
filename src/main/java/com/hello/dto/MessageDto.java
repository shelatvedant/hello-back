package com.hello.dto;

public class MessageDto {

    private final String texte;

    public MessageDto(String texte) {
        this.texte = texte;
    }

    public String getTexte() {
        return texte;
    }
}
