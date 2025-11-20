package edu.iastate.cs2280.hw4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * The decoder for supplied compressed messages
 * @author Brady Bangasser
 */
public class Decoder {
    private MsgTree key;
    private String input;

    public Decoder(String filename) {
        if (filename == null) {
            throw new NullPointerException();
        }

        try {
            File f = new File(filename);
            Scanner scnr = new Scanner(f);

            StringBuilder keyBuilder = new StringBuilder();
            keyBuilder.append(scnr.nextLine());

            String ck = scnr.nextLine();

            if (scnr.hasNextLine()) {
                keyBuilder.append("\n");
                keyBuilder.append(ck);
                input = scnr.nextLine();
            } else {
                input = ck;
            }

            key = new MsgTree(keyBuilder.toString());
        } catch (FileNotFoundException err) {
            System.out.printf("File \"%s\" not found.\n", filename);
            return;
        } catch (NoSuchElementException err) {
            System.out.printf("File \"%s\" has illegal syntax.\n", filename);
        }
    }

    /**
     * Decode a provided key/message pair
     * @note I have no clue why the assignment wanted this method signature for this method
     * @param tree The key tree
     * @param msg The message
     */
    public void decode(MsgTree tree, String msg) {
        MsgTree curs = tree;

        tree.printCodes();
        System.out.println("MESSAGE:\n");

        for (char c : msg.toCharArray()) {
            if (c == '1') {
                if (curs.right == null) {
                    throw new NullPointerException();
                }

                curs = curs.right;
            } else if (c == '0') {
                if (curs.left == null) {
                    throw new NullPointerException();
                }

                curs = curs.left;
            } else {
                throw new InputMismatchException();
            }

            if (curs.payloadChar != '\0') {
                System.out.print(curs.payloadChar);
                curs = tree;
            }
        }
    }

    /**
     * The normal use function for decode
     */
    public void decode() {
        decode(this.key, this.input);
    }
}
