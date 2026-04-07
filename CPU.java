//create a class name cpu with attribute price, 
//Create an inner class, processor [no of cores,manufacturer] 
//and static nested class ram [attribute memory , manufacuturer]
public class CPU {

    int price;

    class Processor {
        int noOfCores;
        String manufacturer;

        Processor(int noOfCores, String manufacturer) {
            this.noOfCores = noOfCores;
            this.manufacturer = manufacturer;
        }
    }

    static class RAM {
        int memory;
        String manufacturer;

        RAM(int memory, String manufacturer) {
            this.memory = memory;
            this.manufacturer = manufacturer;
        }
    }

    public static void main(String args[]) {

        CPU cpu = new CPU();
        cpu.price = 45000;

        CPU.Processor processor = cpu.new Processor(8, "Intel");

        CPU.RAM ram = new CPU.RAM(16, "Corsair");

        System.out.println("CPU Price: " + cpu.price);
        System.out.println("Processor: " + processor.noOfCores + " cores, " + processor.manufacturer);
        System.out.println("RAM: " + ram.memory + "GB, " + ram.manufacturer);
    }
}
