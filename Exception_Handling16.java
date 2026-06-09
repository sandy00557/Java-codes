14. Exception Handling Coding
Question

Handle divide by zero.

Answer
try{

    int result = 10/0;

}catch(ArithmeticException e){

    System.out.println("Cannot divide by zero");
}




Difference between throw and throws?
throw  -> actually throws exception
throws -> declares exception

Example:
throw new Exception();
public void test() throws Exception
