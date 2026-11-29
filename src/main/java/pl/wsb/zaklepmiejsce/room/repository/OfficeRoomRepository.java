package pl.wsb.zaklepmiejsce.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.zaklepmiejsce.room.entity.OfficeRoom;

public interface OfficeRoomRepository extends JpaRepository<OfficeRoom, Long> {
}
