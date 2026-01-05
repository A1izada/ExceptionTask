public class NumberFormatExample {
    public static void run(){
        try {
            String a = "12a";
            int num = Integer.parseInt(a);
            System.out.println(num);
        }catch (NumberFormatException e){
            System.out.println("Number Format Exception");
        }
    }
}
