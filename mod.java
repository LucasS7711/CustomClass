public class Mod {
   private String modName;
   private int horsepowerIncrease;
   private double weightChange;
   
   // constructor
   public Mod(String modName, int horsepowerIncrease, double weightChange) {
      this.modName = modName;
      this.horsepowerIncrease = horsepowerIncrease;
      this.weightChange = weightChange;
   }
   public String toString() {
      return "Mod: " + modName + ", which increases hp by " + horsepowerIncrease + " hp, and adds " + weightChange + "kg";
   }
}