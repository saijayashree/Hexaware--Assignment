//package java code Practice.Day13.Insurance;

 abstract class Policy {
    private String policyNumber;      // private = encapsulated
    private String holderName;
    private PolicyStatus status;

    protected Policy(String policyNumber, String holderName, PolicyStatus status) {
        setPolicyNumber(policyNumber);   // validation happens here
        this.holderName = holderName;
        this.status = status;
    }

    // Format: 3 capital letters, dash, 4 digits  e.g. MOT-1001
    public void setPolicyNumber(String policyNumber) {
        if (policyNumber == null || !policyNumber.matches("[A-Z]{3}-\\d{4}")) {
            throw new IllegalArgumentException(
                "Invalid policy number '" + policyNumber + "'. Expected format: ABC-1234");
        }
        this.policyNumber = policyNumber;
    }

    public String getPolicyNumber()       { return policyNumber; }
    public String getHolderName()         { return holderName; }
    public PolicyStatus getStatus()       { return status; }
    public void setStatus(PolicyStatus s) { this.status = s; }

    public abstract double calculatePremium();   // each subclass must implement

    public String getType() { return getClass().getSimpleName(); }
}

 class MotorPolicy extends Policy {
    private double vehicleValue;
    private int driverAge;

    public MotorPolicy(String no, String holder, PolicyStatus st, double vehicleValue, int driverAge) {
        super(no, holder, st);
        this.vehicleValue = vehicleValue;
        this.driverAge = driverAge;
    }

    @Override
    public double calculatePremium() {
        double premium = vehicleValue * 0.03;     // 3% of vehicle value
        if (driverAge < 25) premium *= 1.25;      // young driver loading
        return premium;
    }
}

 class HealthPolicy extends Policy {
    private int age;
    private boolean smoker;

    public HealthPolicy(String no, String holder, PolicyStatus st, int age, boolean smoker) {
        super(no, holder, st);
        this.age = age;
        this.smoker = smoker;
    }

    @Override
    public double calculatePremium() {
        double premium = 5000 + age * 100;        // base + age factor
        if (smoker) premium *= 1.20;              // smoker loading
        return premium;
    }
}


 class TravelPolicy extends Policy {
    private int days;
    private boolean international;

    public TravelPolicy(String no, String holder, PolicyStatus st, int days, boolean international) {
        super(no, holder, st);
        this.days = days;
        this.international = international;
    }

    @Override
    public double calculatePremium() {
        double premium = days * 150;              // per-day rate
        if (international) premium *= 2;
        return premium;
    }
}

 class task2 {
    public static void main(String[] args) {
        System.out.println("=== TASK 2: Policy number validation ===");

        Policy ok = new MotorPolicy("MOT-1001", "Arun", PolicyStatus.ACTIVE, 800000, 22);
        System.out.println("Created: " + ok.getPolicyNumber() + " premium = " + ok.calculatePremium());

        try {
            new MotorPolicy("12345", "Test", PolicyStatus.DRAFT, 100000, 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}