//680610751 ธนกร อัมพุกานน
    public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup;
    private String phoneNumber;

    private boolean Invalidnamelength(String name){ // verify name length
        return (name.length() <= 30);
        // namelength must be less than 30 character
    }



    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getBloodGroup() { return bloodGroup; }

    public String getPhoneNumber() { return phoneNumber; }

    public Patient() {
        this(0,"UNKNOW",2000,160,60,"Unknown", "Unknown");
        //if nothing is provided, id = 999, name is "Unknown", year = 2000 , height 160 , weight 60
    }

    public Patient(int id ,String name, int birthYear ,double height, double  weight , String bloodGroup, String phoneNumber) {
        if (weight > 0.5 && weight < 500)
            this.weight = weight;
        else
            this.weight = 60; // average Thai weight based on wikipedia

        if (height > 30 && height <= 300)// Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160; // average Thai height based on wikipedia

        if (birthYear <= 2026 ) // this year is 2026 , no future child
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;

        if (Invalidnamelength(name))
            this.name = name;
        else
            this.name = "Unknown";

        this.id = id;

        this.bloodGroup = bloodGroup;

        this.phoneNumber = phoneNumber;
    }

    public double getBMI() { // calculate Bmi
        double Height = height / 100.0;
        return weight / (Height * Height);
    }

    public int getAge(int currentYear){ // verify currentYear
        if(currentYear > 0) // check that the current year is valid (greater than 0)
            return currentYear - birthYear ;
        return -1 ; // id below -1 will be marked "high attention"
        }
    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber + "\n" +
                 "BMI: " + String.format("%.2f", getBMI());
        }
    }

// TODO: Implement getters for other fields