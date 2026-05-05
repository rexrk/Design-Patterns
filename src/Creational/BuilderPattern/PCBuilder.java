package Creational.BuilderPattern;

public class PCBuilder {
    private final String cpu;
    private final String ram;
    private final String ssd;
    private final String motherboard;
    private final String graphicsCard;

    public String getCpu() {
        return cpu;
    }

    public String getRam() {
        return ram;
    }

    public String getSsd() {
        return ssd;
    }

    public String getMotherboard() {
        return motherboard;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }

    @Override
    public String toString() {
        return "PCBuilder{" +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", ssd='" + ssd + '\'' +
                ", motherboard='" + motherboard + '\'' +
                ", graphicsCard='" + graphicsCard + '\'' +
                '}';
    }

    private PCBuilder(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.ssd = builder.ssd;
        this.motherboard = builder.motherboard;
        this.graphicsCard = builder.graphicsCard;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String cpu;
        private String ram;
        private String ssd;
        private String motherboard;
        private String graphicsCard;

        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }
        public Builder ram(String ram) {
            this.ram = ram;
            return this;
        }
        public Builder ssd(String ssd) {
            this.ssd = ssd;
            return this;
        }
        public Builder motherboard(String motherboard) {
            this.motherboard = motherboard;
            return this;
        }
        public Builder graphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public PCBuilder build() {
            return new PCBuilder(this);
        }
    }




}
