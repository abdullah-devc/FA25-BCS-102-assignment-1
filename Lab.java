public class Lab {

    // Static variables
    private static int counter = 0;
    private static final String ID_PREFIX = "LAB-";

    // Instance variables
    private String id;
    private String universityName;
    private String departmentName;
    private String sectionName;
    private String labName;
    private int totalComputers;
    private int bookedComputers;
    private Date labDate;

    // Private method to generate ID
    private String generateID(){
        counter++;
        return ID_PREFIX + String.format("%03d", counter);
    }

    // Default constructor
    public Lab(){
        this("Unknown");
    }

    // Constructor 1
    public Lab(String universityName){
        this(universityName, "Unknown");
    }

    // Constructor 2
    public Lab(String universityName, String departmentName){
        this(universityName, departmentName, "Unknown");
    }

    // Constructor 3
    public Lab(String universityName, String departmentName, String sectionName){
        this(universityName, departmentName, sectionName, "Default Lab", 30, 0, new Date(3,9,2026));
    }

    // Full constructor
    public Lab(String universityName, String departmentName, String sectionName,
               String labName, int totalComputers, int bookedComputers, Date labDate){

        this.id = generateID();
        this.universityName = universityName;
        this.departmentName = departmentName;
        this.sectionName = sectionName;
        this.labName = labName;
        this.totalComputers = totalComputers;
        this.bookedComputers = bookedComputers;
        this.labDate = new Date(labDate); // deep copy
    }

    // Copy constructor
    public Lab(Lab other){
        this.id = generateID();
        this.universityName = other.universityName;
        this.departmentName = other.departmentName;
        this.sectionName = other.sectionName;
        this.labName = other.labName;
        this.totalComputers = other.totalComputers;
        this.bookedComputers = other.bookedComputers;
        this.labDate = new Date(other.labDate);
    }

    // Static method
    public static int getTotalLabs(){
        return counter;
    }

    // Getters and setters
    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }

    public int getTotalComputers() {
        return totalComputers;
    }

    public void setTotalComputers(int totalComputers) {
        if(totalComputers > 0)
            this.totalComputers = totalComputers;
    }

    public int getBookedComputers() {
        return bookedComputers;
    }

    public void setBookedComputers(int bookedComputers) {
        if(bookedComputers >= 0 && bookedComputers <= totalComputers)
            this.bookedComputers = bookedComputers;
    }

    public Date getLabDate(){
        return labDate;
    }

    public void setLabDate(Date labDate){
        this.labDate = labDate;
    }

    // Booking method
    public void bookComputers(int count){
        if(bookedComputers + count <= totalComputers){
            bookedComputers += count;
        }
    }

    // Cancel booking
    public void cancelBooking(int count){
        if(bookedComputers - count >= 0){
            bookedComputers -= count;
        }
    }

    // Available computers
    public int availableComputers(){
        return totalComputers - bookedComputers;
    }

    // equals method
    public boolean equals(Lab other){
        return this.id.equals(other.id);
    }

    @Override
    public String toString() {
        return String.format(
                "Lab ID: %s\nUniversity: %s\nDepartment: %s\nSection: %s\nLab Name: %s\nTotal Computers: %d\nBooked Computers: %d\nAvailable Computers: %d\nDate: %s\n",
                id, universityName, departmentName, sectionName,
                labName, totalComputers, bookedComputers,
                availableComputers(), labDate);
    }
}