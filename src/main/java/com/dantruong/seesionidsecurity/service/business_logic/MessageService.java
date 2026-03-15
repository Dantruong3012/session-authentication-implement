package com.dantruong.seesionidsecurity.service.business_logic;

import com.dantruong.seesionidsecurity.entity.Message;
import com.dantruong.seesionidsecurity.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MessageService {
    private final MessageRepository messageRepository;

    public Optional<List<Message>> getMessages(String email){
        return messageRepository.findMessagesByUserEmail(email);
    }
}
