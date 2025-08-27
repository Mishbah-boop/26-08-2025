public class BondTest {
    public static void main(String[] args) {
        Bond b1 = new Bond ();
        b1.name = "Obligasi Damien";
        b1.balance = 1000;
        b1.setTermAndRate(24);


        for (int i = 0; i <5; i++) {
            b1.earnInterest();
        }

        System.out.println("========Obligasi Lain========");
        Bond b2 =new Bond ();
        b2.name = "Obligasi Bill";
        b2.balance = 2000;
        b2.setTermAndRate(6);

        for (int i=0;  i <7; i++){
            b2.earnInterest();
        }
    }
}
