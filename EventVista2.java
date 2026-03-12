import java.util.*;

public class EventVista2 {

    // =====================================
    // CO2 - EVENT CLASS (Linked List Concept)
    // =====================================
    static class Event {

        String id;
        String name;
        String date;
        String start;
        String end;
        String location;
        double price;
        int passes;
        int sold;

        Event(String id,String name,String date,String start,String end,
              String location,double price,int passes){

            this.id=id;
            this.name=name;
            this.date=date;
            this.start=start;
            this.end=end;
            this.location=location;
            this.price=price;
            this.passes=passes;
        }

        int available(){
            return passes-sold;
        }

        public String toString(){
            return "["+id+"] "+name+" | "+date+" "+start+"-"+end+
                    " | "+location+" | ₹"+price+
                    " | "+sold+"/"+passes+" sold";
        }
    }

    // =====================================
    // CO3 - TICKET CLASS (Queue Concept)
    // =====================================
    static class Ticket{

        String passId;
        String eventName;
        String holder;
        String date;
        String time;
        String location;
        int qty;
        double paid;

        Ticket(String passId,String eventName,String holder,
               String date,String time,String location,
               int qty,double paid){

            this.passId=passId;
            this.eventName=eventName;
            this.holder=holder;
            this.date=date;
            this.time=time;
            this.location=location;
            this.qty=qty;
            this.paid=paid;
        }
    }

    // =====================================
    // GLOBAL DATA STRUCTURES
    // =====================================

    // CO2 - Event storage using List (similar to Linked List concept)
    static List<Event> events = new ArrayList<>();

    // CO3 - Ticket queue concept
    static List<Ticket> tickets = new ArrayList<>();

    // CO4 - Hash Table for quick event lookup
    static HashMap<String,Event> eventMap = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    static String user="";
    static int ticketCount=1000;

    // =====================================
    // MAIN
    // =====================================
    public static void main(String[] args){

        banner();
        login();
        menu();

    }

    // =====================================
    // LOGIN SYSTEM
    // =====================================
    static void login(){

        System.out.println("\nSign in");

        System.out.print("Name : ");
        user=sc.nextLine();

        System.out.print("Email : ");
        sc.nextLine();

        System.out.println("\nWelcome "+user+"!");

    }

    // =====================================
    // DASHBOARD MENU
    // =====================================
    static void menu(){

        while(true){

            System.out.println("\n=================================");
            System.out.println("1. Organize Event");
            System.out.println("2. Manage Events");
            System.out.println("3. Ticket Booking");
            System.out.println("0. Logout");
            System.out.println("=================================");

            System.out.print("Choice : ");

            String ch=sc.nextLine();

            switch(ch){

                case "1":
                    organizeEvent();
                    break;

                case "2":
                    manageEvents();
                    break;

                case "3":
                    bookTicket();
                    break;

                case "0":
                    System.out.println("Goodbye "+user);
                    return;

                default:
                    System.out.println("Invalid choice");

            }

        }

    }

    // =====================================
    // ORGANIZE EVENT
    // =====================================
    static void organizeEvent(){

        System.out.println("\nCreate Event");

        String id="EV"+System.currentTimeMillis();

        System.out.print("Name : ");
        String name=sc.nextLine();

        System.out.print("Date (YYYY-MM-DD) : ");
        String date=sc.nextLine();

        System.out.print("Start Time : ");
        String start=sc.nextLine();

        System.out.print("End Time : ");
        String end=sc.nextLine();

        System.out.print("Location : ");
        String loc=sc.nextLine();

        System.out.print("Ticket Price : ");
        double price=Double.parseDouble(sc.nextLine());

        System.out.print("Total Passes : ");
        int passes=Integer.parseInt(sc.nextLine());

        Event e=new Event(id,name,date,start,end,loc,price,passes);

        events.add(e);

        // CO4 Hash Table storage
        eventMap.put(id,e);

        System.out.println("\nEvent created successfully!");

        // CO5 Smart Timeline
        generateTimeline();

    }

    // =====================================
    // CO1 - SEARCH & SORT EVENTS
    // =====================================
    static void manageEvents(){

        if(events.isEmpty()){

            System.out.println("No events available");
            return;

        }

        System.out.println("\nEvents List");

        for(Event e:events)
            System.out.println(e);

        System.out.println("\nOptions");
        System.out.println("1 Delete Event");
        System.out.println("2 Search Event");
        System.out.println("3 Sort Events");
        System.out.println("0 Back");

        System.out.print("Choice : ");

        String ch=sc.nextLine();

        switch(ch){

            case "1":

                System.out.print("Enter Event ID : ");
                String id=sc.nextLine();

                events.removeIf(e->e.id.equals(id));
                eventMap.remove(id);

                System.out.println("Event removed");

                break;

            case "2":

                System.out.print("Enter Event Name : ");
                String name=sc.nextLine();

                // CO1 Searching
                for(Event e:events){

                    if(e.name.equalsIgnoreCase(name))
                        System.out.println("Found : "+e);

                }

                break;

            case "3":

                // CO1 Sorting by name
                events.sort(Comparator.comparing(e -> e.name));

                System.out.println("Events Sorted by Name");

                for(Event e:events)
                    System.out.println(e);

                break;

        }

    }

    // =====================================
    // CO3 - TICKET BOOKING
    // =====================================
    static void bookTicket(){

        if(events.isEmpty()){

            System.out.println("No events available");
            return;

        }

        System.out.println("\nAvailable Events");

        for(int i=0;i<events.size();i++){

            Event e=events.get(i);

            System.out.println((i+1)+". "+e.name+
                    " | ₹"+e.price+
                    " | "+e.available()+" left");

        }

        System.out.print("Select event : ");
        int idx=Integer.parseInt(sc.nextLine())-1;

        if(idx<0 || idx>=events.size()){

            System.out.println("Invalid");
            return;

        }

        Event ev=events.get(idx);

        System.out.print("Your Name : ");
        String holder=sc.nextLine();

        System.out.print("Quantity : ");
        int qty=Integer.parseInt(sc.nextLine());

        if(qty>ev.available()){

            System.out.println("Not enough tickets");
            return;

        }

        double total=ev.price*qty;

        String pid="EV-"+(++ticketCount);

        Ticket t=new Ticket(pid,ev.name,holder,ev.date,
                ev.start,ev.location,qty,total);

        tickets.add(t);

        ev.sold+=qty;

        printTicket(t);

    }

    // =====================================
    // PRINT TICKET
    // =====================================
    static void printTicket(Ticket t){

        System.out.println("\n===== TICKET =====");

        System.out.println("Pass ID : "+t.passId);
        System.out.println("Event : "+t.eventName);
        System.out.println("Holder : "+t.holder);
        System.out.println("Date : "+t.date);
        System.out.println("Time : "+t.time);
        System.out.println("Location : "+t.location);
        System.out.println("Quantity : "+t.qty);
        System.out.println("Paid : ₹"+t.paid);

        System.out.println("===================");

    }

    // =====================================
    // CO5 - SMART TIMELINE GENERATOR
    // =====================================
    static void generateTimeline(){

        System.out.println("\nGenerating Smart Timeline (CO5)...");

        System.out.println("-----------------------------------------------------------");
        System.out.println("#   Session                        Start    End     Dur");
        System.out.println("-----------------------------------------------------------");

        String[] session = {

                "Welcome & Registration",
                "Opening Ceremony",
                "Chief Guest Address",
                "Main Event Session",
                "Break / Refreshments",
                "Activities & Performances",
                "Awards / Recognition",
                "Vote of Thanks"
        };

        int[] duration = {30,36,45,90,24,45,15,9};

        int hour=10;
        int minute=0;

        for(int i=0;i<session.length;i++){

            int startH=hour;
            int startM=minute;

            minute+=duration[i];

            hour+=minute/60;
            minute%=60;

            int endH=hour;
            int endM=minute;

            System.out.printf("%-2d  %-28s %02d:%02d   %02d:%02d   %3d m\n",
                    i+1,
                    session[i],
                    startH,startM,
                    endH,endM,
                    duration[i]);
        }

        System.out.println("-----------------------------------------------------------");

    }

    // =====================================
    // BANNER
    // =====================================
    static void banner(){

        System.out.println("=====================================");
        System.out.println("        EVENTVISTA SYSTEM");
        System.out.println("  Student Event Management Platform");
        System.out.println("=====================================");

    }

}