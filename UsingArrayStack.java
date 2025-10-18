import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.EmptyStackException;

public class UsingArrayStack <X> {
    private static final int Initial_capacity=2;
    private int Top_elementcount;
    private X[] dataarray;

    //no argument constructure
    UsingArrayStack(){
        this(Initial_capacity);}

        //prametrized constructure
        UsingArrayStack(int startsize ){
        Top_elementcount=0;
        dataarray= (X[])  (new Object[startsize]);
        }

//return element size
    public int getElementCount() {
        return Top_elementcount;
    }

//push
public void addElement(X newItem) {
    if (getElementCount() == dataarray.length)
        increaseCapacity();
    dataarray[Top_elementcount] = newItem;
    Top_elementcount++;
}
//pop
public X removeElemen(){
        if (checkEmpty())
            throw new EmptyStackException();
        else {
            //top--
            Top_elementcount --;
            X removeditem = dataarray [ Top_elementcount];
             dataarray[Top_elementcount]=null;
             return removeditem;
        }
}

//check if its empty
    public boolean checkEmpty() {
        return Top_elementcount == 0;
    }
    //read top elements using peek
    public X viewtopelement(){
        if (checkEmpty())
            throw new EmptyStackException();
        return dataarray[Top_elementcount-1];



    }
    //expand the array
    public void increaseCapacity(){
        dataarray= Arrays.copyOf(dataarray,dataarray.length*2);
    }
    //display all elements
    public void printElements() {
        if (checkEmpty())
            throw new EmptyStackException();

        System.out.println("Items already in the stack:");
        for (int i = 0; i < Top_elementcount; i++)
            System.out.println(dataarray[i] + " ");
        System.out.println();
    }



//main

    public static void main(String[] args) {
        UsingArrayStack<String> myStack = new UsingArrayStack<>();

        // Push elements
        myStack.addElement("Aisha");
        myStack.addElement("Ayaan");
        myStack.addElement("Hodan");

        // Display stack
        System.out.println("After pushing 3 elements:");
        myStack.printElements();

        // Peek top element
        System.out.println("Top element: " + myStack.viewtopelement());

        // Pop element
        System.out.println("Removed element: " + myStack.removeElemen());

        // Display after pop
        System.out.println("After popping one element:");
        myStack.printElements();

        // Show size
        System.out.println("original size: " + myStack.getElementCount());

        // Check if empty
        System.out.println("Is stack empty? " + myStack.checkEmpty());
    }}






