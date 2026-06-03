public class ParkingPlace {

    private Car[] parkedcars;
    private int totalslots;

    public ParkingPlace(int size) {
        totalslots = size;
        parkedcars = new Car[totalslots];
    }

    public String parkCar(Car car) {

        for (int i = 0; i < totalslots; i++) {

            if (parkedcars[i] == null) {

                parkedcars[i] = car;

                return "Car Parked Successfully!\nSlot Number: " + (i + 1);
            }
        }

        return "Parking is Full!";
    }

    public String removeCar(String carnum) {

        for (int i = 0; i < totalslots; i++) {

            if (parkedcars[i] != null &&
                    parkedcars[i].getCarnum().equalsIgnoreCase(carnum)) {

                parkedcars[i] = null;

                return "Car Removed Successfully!";
            }
        }

        return "Car Not Found!";
    }

    public String searchCar(String carnum) {

        for (int i = 0; i < totalslots; i++) {

            if (parkedcars[i] != null &&
                    parkedcars[i].getCarnum().equalsIgnoreCase(carnum)) {

                return "Found in Slot "
                        + (i + 1)
                        + "\n\n"
                        + parkedcars[i].getDetails();
            }
        }

        return "Car Not Found!";
    }

    public String displayAllCars() {

        StringBuilder result = new StringBuilder();

        boolean found = false;

        for (int i = 0; i < totalslots; i++) {

            if (parkedcars[i] != null) {

                result.append("Slot ")
                        .append(i + 1)
                        .append("\n");

                result.append(parkedcars[i].getDetails())
                        .append("\n\n");

                found = true;
            }
        }

        if (!found) {
            return "No Cars Parked!";
        }

        return result.toString();
    }

    public String getSlotStatus() {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < totalslots; i++) {

            if (parkedcars[i] == null) {

                result.append("Slot ")
                        .append(i + 1)
                        .append(" -> Empty\n");

            } else {

                result.append("Slot ")
                        .append(i + 1)
                        .append(" -> Occupied (")
                        .append(parkedcars[i].getCarnum())
                        .append(")\n");
            }
        }

        return result.toString();
    }

    public int getAvailableSlots() {

        int count = 0;

        for (int i = 0; i < totalslots; i++) {

            if (parkedcars[i] == null) {
                count++;
            }
        }

        return count;
    }
}