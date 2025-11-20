package edu.iastate.cs2280.hw4;

/**
 * The main driver code for Homework 4
 * @author Brady Bangasser
 */
class Main {
    public static void main(String args[]) {
        if (args.length < 1) {
            System.out.println("Homework 4 requires one argument.");
            return;
        }

        Decoder d = new Decoder(args[0]);
        d.decode();
    }
}