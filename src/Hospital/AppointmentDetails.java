package Hospital;

public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = Person.isValidText(date) ? date.trim() : "TBD";
        this.time = Person.isValidText(time) ? time.trim() : "TBD";
        this.room = Person.isValidText(room) ? room.trim() : "TBD";
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return date + " " + time + " (Room " + room + ")";
    }
}
