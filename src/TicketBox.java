import java.util.concurrent.atomic.AtomicInteger;

public class TicketBox {
   private AtomicInteger nextTicket = new AtomicInteger(1);

   public int takeTicket() {
       int ticket = nextTicket.getAndIncrement();
       if (ticket > 100) return -1;
       return ticket;
   }
}
