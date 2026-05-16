package com.yoot.day1.services;

import com.yoot.day1.dto.room.RoomResponse;

import com.yoot.day1.dto.room.RoomUpsertRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface RoomService {
    List<RoomResponse> findAll();
    Optional<RoomResponse> findById(Long id);
    RoomResponse save(RoomUpsertRequest rq);
    RoomResponse update(Long id, RoomUpsertRequest rq);
    void delete(Long id);
}

