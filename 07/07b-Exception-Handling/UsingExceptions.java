//UsingExceptions.java
//try...catch...finally exception handling mechanism

public class UsingExceptions {
    public static void main(String[] args) {
        try {
            //throwException();
            method1();
        }
        catch (Exception exception) { //exception thrown by throwExcetpion or method1
            //System.err.println("Exception handled in main");
            System.err.printf("%s%n%n",exception.getMessage());
            exception.printStackTrace();

            //obtain the stack-trace information
            StackTraceElement traceElement[] = exception.getStackTrace();

            System.out.printf("%nStack trace from getStackTrace:%n");
            System.out.println("Class\t\tfile\t\t\tLine\tMethod");

            //loop through traceElements to eget exception description
            for (StackTraceElement element: traceElement) {
                System.out.printf("%S\t",element.getClassName());
                System.out.printf("%S\t",element.getFileName());
                System.out.printf("%S\t",element.getLineNumber());
                System.out.printf("%S\t",element.getMethodName());
            }
        }
        //doesNotThrowException();
    }//end main

    //demonstrates try..catch..finally
    public static void throwException() throws Exception {
        try { //throw an exception nad imediately catch it
            System.out.println("Method throwException");
            throw new Exception();//generate exception
        }
        catch (Exception exception) { //catch exception thrown in try
            System.err.println("Exception handled in method throwException");
            throw exception; //rethrow for further precessing

            //code here would not be reached; would cause compilation errors
        }
        finally { //executes regardless of what occurs in try...catch
            System.err.println("Finally executed in throwException");
        }
        //code here would not be rached; would cause compilation errors
    }

    //demonstrates finally when no exception occurs
    public static void doesNotThrowException() {
        try { //try block does not throw an exception
            System.out.println("Method doesNotThrowException");
        }
        catch (Exception exception) { //does not execute
            System.err.println(exception);
        }
        finally { //executes regardless of what occurs in try...catch
            System.err.println("Finally executed in doesNotThrowException");
        }
        System.out.println("End of method doesNotThrowException");
    }

    //call method2; throw exceptions back to main
    public static void method1() throws Exception {
        method2();
    }

    //call method3; throw exceptions back to method1
    public static void method2() throws Exception {
        method3();
    }

    //throw Exception back to method2
    public static void method3() throws Exception {
        throw new Exception("Exception thrown in method3");
    }
}//end class UsingExceptions
