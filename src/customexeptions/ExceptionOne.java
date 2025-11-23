package customexeptions;

public class ExceptionOne {



    public static void main(String[] args) throws ArithmException {
        int a = 2;
        int b =0;

        devideTwoMembers(a, b);
    }

    private static void devideTwoMembers(int a, int b) throws ArithmException {
        if (a / b == 0) {
            throw new ArithmException("Cannot devide by b, since it is a 0");
        }
    }
}
