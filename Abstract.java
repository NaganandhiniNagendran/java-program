import java.util.*;
public class Abstract{
    public static void main(String[] args){

    }
}
class BMW extends Car{
    void run(){
        System.out.println("running");
    }
    void start(){
        System.out.println("Start");
    }
    void engine(){
        System.out.println("this is engine");
    }

    abstract class Car{
        abstract void run();
        abstract void start();
        abstract void engine();

    }