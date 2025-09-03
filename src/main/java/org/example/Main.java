package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    
    public static boolean condition(int i) {
        int totalLoop = 5;
        return i <= totalLoop;
    }

    public static void main(String[] args) {
        // BREAK
        int todo = 0;
        int task = 10;
        while (todo < task) {
            System.out.println(todo);
            todo++;
            if (todo == 6) {
                break;
            }
        }

        System.out.println("===================");

        int myTodo = 0;
        int allTask = 20;

        while (myTodo < allTask) {
            myTodo++;
            if (myTodo % 4 == 0) {
                continue;
            } else {
                System.out.println(myTodo);
            }
        }

    }
}