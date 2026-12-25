package com.hello.entity;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "message")
public class Message {

    @Id
    private Long id;

    private String texte;

    public Long getId() {
        return id;
    }

    public String getTexte() {
        return texte;
    }
}
