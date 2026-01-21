package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");

        try
        {
            System.out.println("exception may occur");
            add(2,0);

        } catch (CustomCheckedException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Exception handled and finally called");
        }
    }

    static void add(int a, int b) throws CustomCheckedException {
        if(b==0)
        {
            throw new CustomCheckedException("Custom checked exception occured");
        }
    }
}
