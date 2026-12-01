
public class DinnerMenuOne{
    static int paymentFormula (int delivery, int amount ){
        return delivery * amount + 5000;
    }

    static int RiderPayment(int delivery){
        int payment = 5000;
            if (delivery >= 70){
            payment = paymentFormula(delivery, 500);
            }else if(delivery >= 60){
                payment = paymentFormula(delivery, 250);
            }else if(delivery >= 50){
                payment = paymentFormula(delivery, 200);
            }else{
                payment = paymentFormula(delivery, 160);
            }
            return payment;
    }

    public static void main(String[]args){
        System.out.println(RiderPayment(25));
    }
}