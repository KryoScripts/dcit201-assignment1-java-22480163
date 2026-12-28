
// Name: Egyir, Samuela Akosua Twumwaa

// 22480163

// Q1: Encapsulation


// Fields
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;



    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;

        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone Number must be 10 digits starting with a 0!");
        }
        this.phoneNumber = phoneNumber;


        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be 4 digits!");
        }
        this.pin = pin;

        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }



    // Methods

    public boolean deposit(double amount) {
        if(amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;

        return true;
    }


    public boolean withdraw(double amount, String pin) {
        if(!pin.matches("\\d{4}") || amount <= 0 || amount > this.balance || this.withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        return true;
    }


    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if(to == null || to == this || !withdraw(amount, pin)) {
            return false;
        }

        if(to.deposit(amount)) {
            return true;
        }
        balance += amount;
        withdrawnToday -= amount;
        transactionCount--;

        return false;
    }


    public boolean changePin(String oldPin, String newPin) {
        if(!oldPin.matches("\\d{4}")) {
            return false;
        }

        if(newPin == null || !newPin.matches("\\d{4}")) {
            return false;
        }
        this.pin = newPin;

        return true;
    }



    // Getters

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }

}





