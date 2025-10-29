package management;


import java.util.*;

interface Manageable {
    void addEvent(Event event);
    void showAllEvents();
}

abstract class Person {
    protected String name;
    protected String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    abstract void showDetails();
}

class Participant extends Person {
    private String ticketType;

    public Participant(String name, String email, String ticketType) {
        super(name, email);
        this.ticketType = ticketType;
    }

    @Override
    void showDetails() {
        System.out.println("Participant: " + name + ", Email: " + email + ", Ticket: " + ticketType);
    }
}

class Organizer extends Person {
    private String role;

    public Organizer(String name, String email, String role) {
        super(name, email);
        this.role = role;
    }

    @Override
    void showDetails() {
        System.out.println("Organizer: " + name + ", Role: " + role);
    }
}

class Event {
    private String eventName;
    private String date;
    private Participant[] participants;
    private int participantCount = 0;

    public Event(String eventName, String date, int capacity) {
        this.eventName = eventName;
        this.date = date;
        this.participants = new Participant[capacity];
    }

    public void addParticipant(Participant p) {
        if (participantCount < participants.length) {
            participants[participantCount++] = p;
            System.out.println(p.name + " registered for " + eventName);
        } else {
            System.out.println("Event full! Cannot add " + p.name);
        }
    }

    public void showEventDetails() {
        System.out.println("\n--- Event: " + eventName + " | Date: " + date + " ---");
        System.out.println("Participants:");
        for (int i = 0; i < participantCount; i++) {
            participants[i].showDetails();
        }
    }

    public String getEventName() {
        return eventName;
    }
}

class EventManager implements Manageable {
    private Event[] events;
    private int eventCount = 0;

    public EventManager(int capacity) {
        events = new Event[capacity];
    }

    @Override
    public void addEvent(Event event) {
        if (eventCount < events.length) {
            events[eventCount++] = event;
            System.out.println("Event added: " + event.getEventName());
        } else {
            System.out.println("Cannot add more events!");
        }
    }

    @Override
    public void showAllEvents() {
        System.out.println("\n===== All Events =====");
        for (int i = 0; i < eventCount; i++) {
            events[i].showEventDetails();
        }
    }
}

class NotificationService extends Thread {
    private String message;

    public NotificationService(String message) {
        this.message = message;
    }

    @Override
    public void run() {
        System.out.println("\n[Notification Thread Started]");
        try {
            for (int i = 3; i > 0; i--) {
                System.out.println("Sending notification in " + i + " seconds...");
                Thread.sleep(1000);
            }
            System.out.println("✅ Notification Sent: " + message);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

public class Main {
    public static void main(String[] args) {

        EventManager manager = new EventManager(5);

        Event concert = new Event("Music Concert", "2025-11-10", 3);
        Event workshop = new Event("AI Workshop", "2025-12-01", 2);

        manager.addEvent(concert);
        manager.addEvent(workshop);

        Participant p1 = new Participant("Alice", "alice@mail.com", "VIP");
        Participant p2 = new Participant("Bob", "bob@mail.com", "Regular");
        Participant p3 = new Participant("Charlie", "charlie@mail.com", "Regular");

        concert.addParticipant(p1);
        concert.addParticipant(p2);
        concert.addParticipant(p3);

        manager.showAllEvents();

        Organizer org = new Organizer("Sophia", "sophia@events.com", "Coordinator");
        org.showDetails();

        NotificationService notifier = new NotificationService("Upcoming Event Reminder!");
        notifier.start();
    }
}
