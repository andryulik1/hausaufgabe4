package h2;

public class H2_main {
    public static void main(String[] args) {

        boolean x = false;
        boolean y = false;

        boolean a = false;
        boolean b = false;
        boolean c = false;

        int input = 1;

        switch (input) {
            case 1:
                y = true;
                break;

            case 10:
                x = true;
                break;

            case 11:
                x = true;
                y = true;
                break;

            default:
                break;
        }

                if (x) {
                    if (y) {
                        a = true;
                        b = true;
                    }
                    else {
                    b = true;
                    c = true;
                    }
                }
                else if (y) {
                    b = true;
                }
                else {
                    c = true;
                }

        System.out.println("Eingabe input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);



    }
    }

