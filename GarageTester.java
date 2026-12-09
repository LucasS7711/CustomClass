public class GarageTester {
   Garage miata = new Garage();
   Garage e30 = new Garage("BMW E30 M3", 1988, 82000);
   Garage f40 = new Garage("Ferrari F40", 1991, 20000);
   public void main(String[] args) {
      System.out.println(miata.toString());
      System.out.println(e30.toString());
      System.out.println(f40.toString());
      Garage.whatsInMyGarage();
   }
}