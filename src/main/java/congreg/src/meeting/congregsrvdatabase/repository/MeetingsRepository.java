package congreg.src.meeting.congregsrvdatabase.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.repository.CrudRepository;

import congreg.src.meeting.congregsrvdatabase.models.Meetings;

@Repository
public interface MeetingsRepository extends CrudRepository<Meetings, Long>{
    
}
