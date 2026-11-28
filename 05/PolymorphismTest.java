//PolymorphismTest.java
//Assigning superclass and sublass refrences to superclass and subclass variables

public class PolymorphismTest {

    public static void main(String[] args) {
        //

        //εκχωρει την αναφορα υπερκλασης στη μεταβλητη υπερκλασης
        CommissionEmployee3 commissionEmployee = new CommissionEmployee3("Sue","Jones","222-22-2222",10000,.06);

        //εκχωρει την αναφορα υποκλασης στην μεταβλητη υποκλασης
        BasePlusCommissionEmployee4 basePlusCommissionEmployee = new BasePlusCommissionEmployee4("Bob","Lewis","333-33-3333",5000,.04,300);

        //καλει την toString στο αντικειμενο υπερκλασης με μεταβλητη υπερκλασης
        System.out.printf("%s %s:\n\n%s\n\n","Call CommissionEmployee3's toString with superclass reference ","to superclass object", commissionEmployee.toString());
        
        //καλει την toString στο αντικειμενο υπερκλασης με μεταβλητη υπερκλασης
        System.out.printf("%s %s:\n\n%s\n\n","Call BasePlusCommissionEmployee4's toString with subclass reference ","to subclass object", basePlusCommissionEmployee.toString());
        
        //invoke to String on subclass object using superclass variable 
        CommissionEmployee3 commissionEmployee2 = basePlusCommissionEmployee;
        System.out.printf("%s %s:\n\n%s\n","Call BasePlusCommissionEmployee4's toString with superclass","refrence to subclass object", commissionEmployee2.toString());
    }//end main
}//end class PolymorphismTest

