package LLD.BuilderPattern;

public class GamingPc {
    //Mandatory
    private  final String cpu;
    private  final String motherBoard;

    //Optional
    private final int ramGB;
    private  final String gpu;
    private final boolean isWaterCooled;
    private final boolean hasRGB;

    //private constructor that taking the builder as argument
    private GamingPc(Builder builder){
        this.cpu = builder.cpu;
        this.motherBoard = builder.motherBoard;
        this.hasRGB = builder.hasRGB;
        this.gpu = builder.gpu;
        this.isWaterCooled = builder.isWaterCooled;
        this.ramGB = builder.ramGB;
    }

    
    
    @Override
    public String toString() {
        return "GamingPc [cpu=" + cpu + ", motherBoard=" + motherBoard + ", ramGB=" + ramGB + ", gpu=" + gpu
                + ", isWaterCooled=" + isWaterCooled + ", hasRGB=" + hasRGB + "]";
    }



    public String getCpu() {
        return cpu;
    }



    public String getMotherBoard() {
        return motherBoard;
    }



    public int getRamGB() {
        return ramGB;
    }



    public String getGpu() {
        return gpu;
    }



    public boolean isWaterCooled() {
        return isWaterCooled;
    }



    public boolean isHasRGB() {
        return hasRGB;
    }



    public static class Builder{
    //Mandatory
    private  final String cpu;
    private  final String motherBoard;

    //Optional
    private int ramGB = 8;
    private String gpu = "Integrated Grapics";
    private boolean isWaterCooled = false;
    private boolean hasRGB = false;


    public Builder(String cpu, String motherBoard) {
        this.cpu = cpu;
        this.motherBoard = motherBoard;
    }


    public Builder setRamGB(int ramGB) {
        this.ramGB = ramGB;
        return this;
    }


    public Builder setGpu(String gpu) {
        this.gpu = gpu;
        return this;
    }


    public Builder setWaterCooled(boolean isWaterCooled) {
        this.isWaterCooled = isWaterCooled;
        return this;
    }


    public Builder setHasRGB(boolean hasRGB) {
        this.hasRGB = hasRGB;
        return this;
    }

    public GamingPc build(){
        return new GamingPc(this);
    }

    
    
}

public static void main(String[] args) {
    GamingPc personalPc = new GamingPc.Builder("Intel Core i9", "ASUS ROG")
    .setGpu("NVIDIA")
    .setRamGB(8)
    .setWaterCooled(true)
    .build();

    GamingPc officePc = new GamingPc.Builder("Intel Core i3", "DELL")
    .setGpu("RYZEN")
    .build();

    System.out.print(personalPc.toString());
    System.out.print(officePc.toString());
}

}



