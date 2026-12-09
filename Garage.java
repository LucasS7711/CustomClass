import java.util.List;
import java.util.ArrayList;

public class Garage {
   
   
   // instance varibles
   private int horsepower;
   private int numSeats;
   private int year;
   private int LastMaintenanceYear;
   private double cost;
   private double weight;
   private double mileage;
   private boolean isManual;
   private boolean isGas;
   private String driveTrainType;
   private String carType;
   private String modList;
   private String name;
   private String color;
   
   private Mod turbo;
   
   public static int numberOfCars = 0;
   public static List<String> Cars = new ArrayList<>();
   
   public void main(String args[]) {
      maintenance();
   }
   //constructors
   
   // use this constructor to just add the car name, year, and mileage. This is to support the ability to add a stock car that you just baught, and edit and mod it later.
   public Garage(String name, int year, double mileage) {
      this.name = name;
      this.year = year;
      this.mileage = mileage;
      numberOfCars++;
      Cars.add(name);
   }
   
   public  Garage() {
      this.horsepower = 215;
      this.numSeats = 2;
      this.year = 1989;
      this.LastMaintenanceYear =2025;
      this.cost = 14000;
      this.weight = 2137.75;
      this.mileage  = 12000;
      this.isManual = true;
      this.isGas = true;
      this.driveTrainType = "5 speed manual";
      this.carType = "Eunos Roadster";
      this.modList = "wide body kit, turbo";
      this.name = "NA mx5 Miata";
      this.color  = "Midnight Purple";
      this.turbo = null;
      numberOfCars++;
      Cars.add("NA mx5 Miata");
   }
   
   public Garage(String name, String carType, String driveTrainType, String color, String modList, boolean isManual, boolean isGas, double mileage, double weight, double cost, int horsepower, int numSeats, int year, int LastMaintenanceYear, Mod Turbo) {
      this.horsepower = horsepower;
      this.numSeats = numSeats;
      this.year = year;
      this.LastMaintenanceYear = LastMaintenanceYear;
      this.cost = cost;
      this.weight = weight;
      this.mileage  = mileage;
      this.isManual = isManual;
      this.isGas = isGas;
      this.driveTrainType = driveTrainType;
      this.carType = carType;
      this.modList = modList;
      this.name = name;
      this.color  = color;
      this.turbo = turbo;
      numberOfCars++;
      Cars.add(name);
   }
   
   //methods
   
   // This is a static method to display cars you own
   public static void whatsInMyGarage() {
      System.out.println(Cars);
   }
   
   // add mods allows you to add a mod to a list of mods, and says "(mod) has been added to (car name)"
   public void addMod(String mod) {
      
   }
   
   // remove mod allows you to take a mod off the list and says "(mod) has been removed from (car name)"
   public void removeMod(String mod) {
   
   }
   
   // maintenance updates the year maintenance was done to the current year and says the time since last maintenance
   public void maintenance() {
      System.out.println("You just did maintenance on " + getName() + ", it has been " + LastMaintenanceYear + " years's since last Maintenance.");
   }
   
   // drive allows you to add a specific number of miles to the car and displays the current milage
   public void drive(double miles) {
   
   }
   
   // paint allows you to change the color of the car
   public void paint(String color) {
      this.color = color;
   }
   public String getName() {
      return name;
   }
   
   // stats displays the current stats of the car
   public String stats() {
      return null;
   }
   public String toString() {
      return name + " is a " + year + " " + color + " " + carType + " that has " +  numSeats + "seats";
   }
}