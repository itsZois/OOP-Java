//Book.java
//Declaring a enum type with a constructor and explicit instance fields and accessors from these fields

public enum Book{
    //declare constants of enum type
    JHTP("Java How To Program","2015"),
    CHTP("C How To Program","2013"),
    IW3HTP("Internet & World Wide Web How To Program","2012"),
    CPPHTP("C++ How To Program","2014"),
    VBHTP("Visual Basic How To Program","2014"),
    CSHARPHTP("Visual C# How To Program","2014");

    //instance fields
    private final String title; //book title
    private final String copyrightYear; //copyright year

    //enum constructor
    Book(String title, String copyrightYear) {
        this.title = title;
        this.copyrightYear = copyrightYear;
    }

    //accessor for field title
    public String getTitle() {
        return title;
    }

    //accessor for field copyrightYear
    public String getCopyrightYear() {
        return copyrightYear;
    }
}//end enum Book
