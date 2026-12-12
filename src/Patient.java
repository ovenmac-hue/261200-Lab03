//680610757 นายธรรศ เตชะทัศนสุนทร
public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup; // patient's blood group
    private String phoneNumber; // patient's phone number but can not use int

    public Patient(){
        //if nothing is provided, id = 9000, name is "Unknown", yob=2026, use default height and weight , O+ is the most Thai people's blood group, phone numbe
        this(9000,"Unknown",2026,160,60,"O+","Unknown");
    }

    private boolean validatename(String name){
        return (name.length() <= 30);
    }

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber){

        this.id = id;
        this.name = name;
        if (birthYear <= 2026)
            this.birthYear = birthYear;
        else
            this.birthYear = 2000; //assume that default birthyear is 2000

        if (30 <= height && height <= 300) //Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160; //average Thai height

        if (0.5 <= weight && weight <= 500) // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60; //average Thai weight


    }

    // These function below this is for print out Patient data
    public int getId(){
        return this.id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {return bloodGroup;}

    public String getPhoneNumber(){return phoneNumber;}


    public double getBMI(){
        return weight/((height*0.01)*(height*0.01));
    }

    public double getAge(int currentYear){ //This function is for check that input corrected number of this year
        if (currentYear >= birthYear)
            return currentYear- birthYear;
        else
            return  -1;
    }

    public String getDetails(int currentYear) { // assumption is that the system is used after 2000
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight;
    }


}
