package Creational.BuilderPattern;

public class App {
    public static void main(String[] args) {
        System.out.println("Builder pattern");
        PCBuilder pc = PCBuilder.builder()
                .cpu("Intel i5 12500K")
                .ram("Samsung sd 320")
                .motherboard("Asus h17")
                .ssd("Crucial nvme m2 CT")
                .graphicsCard("Nvidia rtx 3050Ti")
                .build();

        System.out.println("Built pc: " + pc);

    }
}
