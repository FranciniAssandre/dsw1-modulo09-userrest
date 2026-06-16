package com.github.userrest.controllers;

import com.github.userrest.domain.dtos.MessageListForm;
import com.github.userrest.services.MessageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/message")
public class ListMessageController {

    private static final Logger log = LoggerFactory.getLogger(ListMessageController.class);
    private final MessageService messageService;

    public ListMessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping
    public ResponseEntity<List<MessageListForm>> list(Authentication authentication) {
        log.info("Requisição GET para listar recados pelo usuário: {}", authentication.getName());
        List<MessageListForm> messages = messageService.listMessages(authentication.getName(), authentication.getAuthorities());
        return ResponseEntity.ok(messages);
    }
}