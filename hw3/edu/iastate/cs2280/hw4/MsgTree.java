package edu.iastate.cs2280.hw4;

/**
 * An AST like struct to represent a decompression key
 * @author Brady Bangasser
 */
public class MsgTree {
    public char payloadChar;
    public MsgTree left;
    public MsgTree right;
    private MsgTree parent;

    //Constructor building the tree from a string
    public MsgTree(String encodingString) {
        MsgTree curs = this;

        for (char c : encodingString.toCharArray()) {
            if (c == '^') {
                curs.left = new MsgTree();
                curs.left.parent = curs;
                curs = curs.left;
            } else {
                curs.payloadChar = c;

                if (curs.parent == null) break;

                if (curs == curs.parent.left) {
                    curs = curs.parent;
                } else {
                    while (curs != null) {
                        if (curs.payloadChar == '\0' && curs.right == null) break;
                        curs = curs.parent;
                    }

                    if (curs == null) {
                        break;
                    }
                }

                curs.right = new MsgTree();
                curs.right.parent = curs;
                curs = curs.right;
            }
        }
    }

    //Constructor for a single node with null children
    public MsgTree(char payloadChar) {
        this.payloadChar = payloadChar;
        this.left = null;
        this.right = null;
    }

    private MsgTree() {
        this.payloadChar = '\0';
        this.right = null;
        this.left = null;
    }

    //method to print characters and their binary codes
    public static void printCodes(MsgTree root, String code) {
        if (code == null) throw new NullPointerException();
        if (root == null) return;
        if (code.isEmpty()) System.out.println("character code\n-------------------------");
        if (root.payloadChar != '\0') {
            System.out.println("   " + root.payloadChar + "      " + code);
            return;
        }

        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public void printCodes() {
        MsgTree.printCodes(this, "");
    }
}