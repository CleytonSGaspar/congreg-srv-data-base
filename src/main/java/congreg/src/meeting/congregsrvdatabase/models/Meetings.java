package congreg.src.meeting.congregsrvdatabase.models;

import java.sql.Date;

import org.springframework.data.annotation.Id;



public class Meetings {

    @Id
    public Long id;
    public Date datareuniao;
    public String jsonlista;

    public void setDatareuniao(Date date) {
        this.datareuniao = date;
    }

    public void setJsonlista(String replace) {
        this.jsonlista = replace;
    }
}
