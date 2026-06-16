package com.github.userrest.services;

import com.github.userrest.domain.dtos.MessageAddForm;
import com.github.userrest.domain.dtos.MessageListForm;
import com.github.userrest.domain.entities.Message;
import com.github.userrest.repositories.MessageRepository;
import com.github.userrest.repositories.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public MessageService(MessageRepository messageRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    public List<MessageListForm> listMessages(String username, Collection<? extends GrantedAuthority> authorities) {
        boolean isAdmin = authorities.stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

        List<Message> messages = isAdmin ? messageRepository.findAll() : messageRepository.findByUserUsername(username);

        return messages.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    public MessageListForm save(MessageAddForm form, String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado no sistema"));

        Message message = new Message(form.getTitle(), form.getContent(), user);
        Message savedMessage = messageRepository.save(message);

        return convertToDto(savedMessage);
    }

    public void deleteMessage(Long id, String username, Collection<? extends GrantedAuthority> authorities) {
        Message message = messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recado não encontrado"));

        boolean isAdmin = authorities.stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin && !message.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Acesso negado: Você não tem permissão para apagar este recado");
        }

        messageRepository.delete(message);
    }

    private MessageListForm convertToDto(Message message) {
        MessageListForm dto = new MessageListForm();
        dto.setId(message.getId());
        dto.setTitle(message.getTitle());
        dto.setContent(message.getContent());
        dto.setAuthor(message.getUser().getUsername());
        return dto;
    }
}