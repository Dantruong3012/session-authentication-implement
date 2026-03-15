package com.dantruong.seesionidsecurity.repository;

import com.dantruong.seesionidsecurity.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MessageRepository extends JpaRepository<Message, Integer> {
    Optional<List<Message>> findMessagesByUserEmail(String userEmail);
}
