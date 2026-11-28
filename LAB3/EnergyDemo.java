import java.util.Scanner;

abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated;

    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.printf("ID: %d | Name: %s | Energy: %.2f kWh | Efficiency: %.2f%%\n",
                sourceId, sourceName, energyGenerated, calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100;
    }
}

public class EnergyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EnergySource source;

        System.out.println("--- Solar Energy ---");
        System.out.print("Enter Source ID: ");
        int sId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Source Name: ");
        String sName = sc.nextLine();
        System.out.print("Enter Energy Generated (kWh): ");
        double sEnergy = sc.nextDouble();
        source = new SolarEnergy(sId, sName, sEnergy);
        source.display();

        System.out.println("\n--- Wind Energy ---");
        System.out.print("Enter Source ID: ");
        int wId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Source Name: ");
        String wName = sc.nextLine();
        System.out.print("Enter Energy Generated (kWh): ");
        double wEnergy = sc.nextDouble();
        source = new WindEnergy(wId, wName, wEnergy);
        source.display();
System.out.println("\nNAME: Namratha\tUSN:1WN25CS142");
        sc.close();
    }
}