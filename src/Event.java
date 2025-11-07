public interface Event {
    void getDetails();
}

class Concert implements Event {
    String title;
    String description;
    String Date;
    String Place;
    Concert(String title, String description, String Date, String Place) {
        this.title = title;
        this.description = description;
        this.Date = Date;
        this.Place = Place;
    }
    @Override
    public void getDetails() {

    }
}

class Conference implements Event {
    String title;
    String description;
    String Date;
    String Place;
    Conference(String title, String description, String Date, String Place) {
        this.title = title;
        this.description = description;
        this.Date = Date;
        this.Place = Place;
    }
    @Override
    public void getDetails() {
    }
}

class Workshop implements Event {
    String title;
    String description;
    String Date;
    String Place;
    Workshop(String title, String description, String Date, String Place) {
        this.title = title;
        this.description = description;
        this.Date = Date;
        this.Place = Place;
    }
    @Override
    public void getDetails() {

    }
}
class EventFactory{
        public static Event createEvent(String type, String title, String description, String Date, String Place){
            if (type.equals("koncert")){
                return new Concert(title, description, Date, Place);
            } else if (type.equals("konference")){
                return new Conference(title, description, Date, Place);
            } else if (type.equals("workshop")){
                return new Workshop(title, description, Date, Place);
            }
            return null;
        }
}

