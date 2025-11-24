package congreg.src.meeting.congregsrvdatabase.resource;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import congreg.src.meeting.congregsrvdatabase.service.MeetingsService;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @Autowired
    MeetingsService service;

    /**
     * Retrieves all the meetings and saves them for a given date.
     *
     * @param date the date for which to save the meetings
     * @return the response entity containing the success message
     */
    @GetMapping(value = "/insertAll/{date}")
    public ResponseEntity<String> insertAll(
            @PathVariable("date") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        // Call the service to save the meetings for the given date
        String data = service.saveMeetings(date);

        // Return the success message with the inserted date
        return ResponseEntity.ok("Insert Completed successfully by date " + data);
    }
}
