package com.yoot.day1.services.Implements;

import com.yoot.day1.dto.room.RoomResponse;
import com.yoot.day1.dto.room.RoomUpsertRequest;
import com.yoot.day1.models.entity.Room;
import com.yoot.day1.repositorys.RoomRepository;
import com.yoot.day1.services.RoomService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;
    private  final ModelMapper mapper;

   private RoomResponse map(Room room){
        return mapper.map(room, RoomResponse.class);
    }

    public List<RoomResponse> findAll() {
        return roomRepository.findAll().stream()
                .map(r-> map(r))
                .toList();
    }
 public Optional<RoomResponse> findById(Long id){
       return roomRepository.findById(id)
               .map(r-> map(r));

 }
    public RoomResponse save(RoomUpsertRequest rq){
        Room room = mapper.map(rq, Room.class);
        Room result = roomRepository.save(room);
        return map(result);

    }

        public RoomResponse update(Long id, RoomUpsertRequest rq){
            Room room = roomRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Room not found"));
            mapper.map(rq, room);
            Room result = roomRepository.save(room);
            return map(result);
        }


    @Override
    public void delete(Long id) {

        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        roomRepository.delete(room);
    }

}

