public class Buyer implements Runnable{
    private final TicketBox box;
    public Buyer (TicketBox box) {
        this.box = box;
    }
    @Override
    public void run() {
        while (true) {
            int ticket = box.takeTicket();
            if (ticket == -1) break;
            System.out.println(Thread.currentThread().getName()
                    + " took ticket " + ticket);
        }
    }
}
