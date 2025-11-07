import java.util.Scanner;

public class App {

    public static void main(String[] args) throws Exception {
        Passenger[] seats = new Passenger[12];
        Scanner newScanner = new Scanner(System.in);
        Boolean running = true;

        System.out.println("\n");

        while (running) {
            System.out.println("What can i help you with? \n");
            System.out.println("1 ---INSERT PASSANGER");
            System.out.println("2 ---REMOVE PASSANGER");
            System.out.println("3 ---SWITCH SEATS");
            System.out.println("4 ---RENAME PASSANGER");
            System.out.println("5 ---COUNT PASSANGERS");
            System.out.println("6 ---PRINT PASSANGER MANIFEST");
            System.out.println("7 ---EXIT");
            System.out.println("Enter an option beetween 1-7 or type exit whenever in the program");

            int choice = newScanner.nextInt();
            String name = "";
            int age = 0;

            switch (choice) {

                default:
                    System.out.println("Invalid option, try an option beetween 1-7 \n");
                    break;

                case 1: //Insert passanger
                    System.out.println("Write your name please:");
                    newScanner.nextLine();
                    name = newScanner.nextLine();
                    System.out.println("Please write your age:");
                    age = newScanner.nextInt();
                    Passenger newPassenger = new Passenger();
                    newPassenger.setName(name);
                    newPassenger.setAge(age);

                    for (int i = 0; i < 12; i++) {
                        if (seats[i] == null) {
                            seats[i] = new Passenger(name, age);
                            System.out.println("Your seat: " + (i + 1) + "\nWelcome aboard on the flight!");
                            System.out.println();
                            break;
                        } else {
                            System.out.println("Sorry, all seats are full");
                            System.out.println();
                        }
                    }
                    break;

                case 2: //remove passanger
                    int seatToRemove = 0;
                    System.out.println("Choose the seat you want to remove");
                    seatToRemove = newScanner.nextInt();

                    if (seatToRemove < 1 || seats.length < seatToRemove) {
                        System.out.println("Invalid seat number, enter a number beetween 1-12 please!");
                        System.out.println();
                    } else if (seats[(seatToRemove - 1)] == null) {
                        System.out.println("Seat already empty");
                        System.out.println();
                    } else {
                        seats[(seatToRemove - 1)] = null;
                        System.out.println("\nPassanger removed");
                        System.out.println();
                    }
                    break;

                case 3: //switch seats
                    int currentSeat = 0;
                    System.out.println("Which seat do you want to switch?");
                    currentSeat = newScanner.nextInt();
                    System.out.println();
                    int seatToSwitchTo = 0;
                    System.out.println("Which seat would you like to switch to");
                    seatToSwitchTo = newScanner.nextInt();
                    System.out.println();

                    if (currentSeat < 1 || seats.length < currentSeat || seatToSwitchTo < 1 || seats.length < seatToSwitchTo) {
                        System.out.println("Invalid seat number, enter a number beetween 1-12 please!");
                    } else if (seats[currentSeat - 1] == null) {
                        System.out.println("Error, not possible to switch an empty seat");
                        System.out.println();
                    } else if (seats[seatToSwitchTo - 1] != null) {
                        System.out.println("The seat you wish to switch to is occupied");
                    } else {
                        Passenger temp = seats[currentSeat - 1];
                        seats[currentSeat - 1] = seats[seatToSwitchTo - 1];
                        seats[seatToSwitchTo - 1] = temp;
                        System.out.println("Seats succesfully swtiched!");
                        System.out.println();
                    }
                    break;

                case 4: //rename passenger
                    System.out.println("Tell me what seat you are in:");
                    int seatNumber = newScanner.nextInt();

                    if (seatNumber < 1 || seats.length < seatNumber) {
                        System.out.println("The seat you entered, does not exist");
                    } else if (seats[seatNumber - 1] == null) {
                        System.out.println("The seat you have selected is empty, therefore it is not possible to rename");
                    } else {
                        System.out.println("Write your new name");
                        newScanner.nextLine();
                        String newName = newScanner.nextLine();
                        seats[seatNumber - 1].setName(newName);
                        System.out.println("\nName succesfully switched to: " + seats[seatNumber - 1].getName() + "\n");
                    }
                    break;

                case 5: //count passangers
                    int countPassenger = 0;
                    for (int i = 0; i < seats.length; i++) {
                        if (seats[i] != null)
                            countPassenger++;
                    }
                    System.out.println("Passengers on-board = " + countPassenger);
                    System.out.println();
                    break;

                case 6: //print passenger manifest
                    System.out.println("##### PASSENGER MANIFEST #####");
                    System.out.println("Seat\tName\t\tAge");
                    System.out.println("-----------------------------");
                    for (int i = 0; i < seats.length; i++) {
                        if (seats[i] == null) {
                            System.out.println((i + 1) + "\tVACANT\t\tSEAT AVAILABLE");
                        } else {
                            System.out.println((i + 1) + "\t" + seats[i].getName() + "\t\t" + seats[i].getAge());
                        }
                    }
                    System.out.println("-----------------------------");
                    break;

                case 7: //exit
                    running = false;
                    System.out.println("Thanks for using our services! \n");
                    break;
            }
        }

        newScanner.close();
    }
}

