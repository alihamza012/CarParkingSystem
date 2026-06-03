public class Car {

    private String carnum;
    private String ownernum;
    private String entrtime;

    public Car(String carnum, String ownernum, String entrtime) {
        this.carnum = carnum;
        this.ownernum = ownernum;
        this.entrtime = entrtime;
    }

    public String getCarnum() {
        return carnum;
    }

    public String getOwnernum() {
        return ownernum;
    }

    public String getEntrtime() {
        return entrtime;
    }

    public String getDetails() {
        return "Car Number: " + carnum +
                "\nOwner Name: " + ownernum +
                "\nEntry Time: " + entrtime;
    }
}