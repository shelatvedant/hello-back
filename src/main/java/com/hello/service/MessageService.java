package com.hello.service;

import com.hello.dto.MessageDto;
import com.hello.repository.MessageRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MessageService {

    private static final Long MESSAGE_ID = 1L;

    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public MessageDto getMessage() {
        return repository.findById(MESSAGE_ID)
                .map(message -> new MessageDto(message.getTexte()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Message introuvable"));
    }
}
