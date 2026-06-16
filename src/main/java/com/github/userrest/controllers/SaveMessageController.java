package com.github.userrest.controllers;

import com.github.userrest.domain.dtos.MessageAddForm;
import com.github.userrest.domain.dtos.MessageListForm;
import com.github.userrest.services.MessageService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/message")
public class SaveMessageController {

    private static final Logger log = LoggerFactory.getLogger(SaveMessageController.class);
    private final MessageService messageService;

    public SaveMessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<MessageListForm> save(@RequestBody @Valid MessageAddForm form, Authentication authentication) {
        log.info("Requisição POST para cadastrar recado pelo usuário: {}", authentication.getName());
        MessageListForm savedMessage = messageService.save(form, authentication.getName());
        return ResponseEntity.ok(savedMessage);
    }
}