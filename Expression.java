package Lab5;

import dataStructures.BinaryTreeNode;
import dataStructures.LinkedBinaryTree;

import java.lang.reflect.Field;
import java.util.Scanner;
import java.util.Stack;

public class Expression extends LinkedBinaryTree {

    private static Scanner sc = new Scanner(System.in);

    private BinaryTreeNode getTreeRoot() {
        try {
            Field f = LinkedBinaryTree.class.getDeclaredField("root");
            f.setAccessible(true);
            return (BinaryTreeNode) f.get(this);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setTreeRoot(BinaryTreeNode node) {
        try {
            Field f = LinkedBinaryTree.class.getDeclaredField("root");
            f.setAccessible(true);
            f.set(this, node);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setLeft(BinaryTreeNode parent, BinaryTreeNode child) {
        try {
            Field f = BinaryTreeNode.class.getDeclaredField("leftChild");
            f.setAccessible(true);
            f.set(parent, child);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void setRight(BinaryTreeNode parent, BinaryTreeNode child) {
        try {
            Field f = BinaryTreeNode.class.getDeclaredField("rightChild");
            f.setAccessible(true);
            f.set(parent, child);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Object getElement(BinaryTreeNode node) {
        try {
            Field f = BinaryTreeNode.class.getDeclaredField("element");
            f.setAccessible(true);
            return f.get(node);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private BinaryTreeNode left(BinaryTreeNode n) {
        try {
            Field f = BinaryTreeNode.class.getDeclaredField("leftChild");
            f.setAccessible(true);
            return (BinaryTreeNode) f.get(n);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private BinaryTreeNode right(BinaryTreeNode n) {
        try {
            Field f = BinaryTreeNode.class.getDeclaredField("rightChild");
            f.setAccessible(true);
            return (BinaryTreeNode) f.get(n);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void buildFromPostfix(String postfix) {
        Stack<BinaryTreeNode> st = new Stack<>();

        for (char ch : postfix.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                st.push(new BinaryTreeNode(ch));
            } else if (isOperator(ch)) {
                BinaryTreeNode right = st.pop();
                BinaryTreeNode left = st.pop();

                BinaryTreeNode node = new BinaryTreeNode(ch);
                setLeft(node, left);
                setRight(node, right);

                st.push(node);
            }
        }
        setTreeRoot(st.pop());
    }

    public void buildFromPrefix(String prefix) {
        Stack<BinaryTreeNode> st = new Stack<>();

        for (int i = prefix.length() - 1; i >= 0; i--) {
            char ch = prefix.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                st.push(new BinaryTreeNode(ch));
            } else if (isOperator(ch)) {
                BinaryTreeNode left = st.pop();
                BinaryTreeNode right = st.pop();

                BinaryTreeNode node = new BinaryTreeNode(ch);
                setLeft(node, left);
                setRight(node, right);

                st.push(node);
            }
        }
        setTreeRoot(st.pop());
    }

    public void buildFromInfix(String infix) {
        Stack<Character> ops = new Stack<>();
        Stack<BinaryTreeNode> vals = new Stack<>();

        for (char ch : infix.toCharArray()) {
            if (ch == ' ')
                continue;

            if (ch == '(')
                ops.push(ch);

            else if (Character.isLetterOrDigit(ch)) {
                vals.push(new BinaryTreeNode(ch));
            }

            else if (isOperator(ch)) {
                ops.push(ch);
            }

            else if (ch == ')') {
                char op = ops.pop();
                ops.pop(); // remove '('

                BinaryTreeNode right = vals.pop();
                BinaryTreeNode left = vals.pop();

                BinaryTreeNode node = new BinaryTreeNode(op);
                setLeft(node, left);
                setRight(node, right);

                vals.push(node);
            }
        }
        setTreeRoot(vals.pop());
    }

    public void printPrefix() {
        preorder(getTreeRoot());
        System.out.println();
    }

    private void preorder(BinaryTreeNode n) {
        if (n == null)
            return;
        System.out.print(getElement(n) + " ");
        preorder(left(n));
        preorder(right(n));
    }

    public void printInfix() {
        inorder(getTreeRoot());
        System.out.println();
    }

    private void inorder(BinaryTreeNode n) {
        if (n == null)
            return;

        char ch = getElement(n).toString().charAt(0);
        boolean isOp = isOperator(ch);

        if (isOp)
            System.out.print("(");
        inorder(left(n));
        System.out.print(ch);
        inorder(right(n));
        if (isOp)
            System.out.print(")");
    }

    public void printPostfix() {
        postorder(getTreeRoot());
        System.out.println();
    }

    private void postorder(BinaryTreeNode n) {
        if (n == null)
            return;
        postorder(left(n));
        postorder(right(n));
        System.out.print(getElement(n) + " ");
    }

    public int evaluate() {
        return eval(getTreeRoot());
    }

    private int eval(BinaryTreeNode n) {
        char ch = getElement(n).toString().charAt(0);

        if (Character.isDigit(ch)) {
            return ch - '0';
        }

        if (Character.isLetter(ch)) {
            System.out.print("Утга оруул ( " + ch + " = ): ");
            return sc.nextInt();
        }

        int L = eval(left(n));
        int R = eval(right(n));

        switch (ch) {
            case '+':
                return L + R;
            case '-':
                return L - R;
            case '*':
                return L * R;
            case '/':
                return L / R;
        }
        return 0;
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    public static void main(String[] args) {
        Expression e = new Expression();

        System.out.println(" POSTFIX ");
        String postfix = "ab+c*";
        System.out.println("Postfix input : " + postfix);

        e.buildFromPostfix(postfix);

        System.out.print("Prefix  : ");
        e.printPrefix();

        System.out.print("Infix   : ");
        e.printInfix();

        System.out.print("Postfix : ");
        e.printPostfix();

        System.out.println("Result  : " + e.evaluate());
        System.out.println();

        System.out.println(" PREFIX ");
        String prefix = "*+abc";
        System.out.println("Prefix input  : " + prefix);

        e.buildFromPrefix(prefix);

        System.out.print("Prefix  : ");
        e.printPrefix();

        System.out.print("Infix   : ");
        e.printInfix();

        System.out.print("Postfix : ");
        e.printPostfix();

        System.out.println("Result  : " + e.evaluate());
        System.out.println();

        System.out.println(" INFIX ");
        String infix = "((a+b)*c)";
        System.out.println("Infix input  : " + infix);

        e.buildFromInfix(infix);

        System.out.print("Prefix  : ");
        e.printPrefix();

        System.out.print("Infix   : ");
        e.printInfix();

        System.out.print("Postfix : ");
        e.printPostfix();

        System.out.println("Result  : " + e.evaluate());
    }

}