package com.github.userrest.controllers;

import com.github.userrest.services.MessageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/message")
public class DeleteMessageController {

    private static final Logger log = LoggerFactory.getLogger(DeleteMessageController.class);
    private final MessageService messageService;

    public DeleteMessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication authentication) {
        log.info("Requisição DELETE para o recado ID {} pelo usuário: {}", id, authentication.getName());
        messageService.deleteMessage(id, authentication.getName(), authentication.getAuthorities());
        return ResponseEntity.noContent().build();
    }
}