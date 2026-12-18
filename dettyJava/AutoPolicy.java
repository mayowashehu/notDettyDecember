public class AutoPolicy {
    private int accountNumber;
    private String makeAndModel;
    private String state;

    public AutoPolicy(int acc, String car, String st) {
        accountNumber = acc;
        makeAndModel = car;
        setState(st);
    }

    public void setAccountNumber(int acc) {
        accountNumber = acc;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setMakeAndModel(String car) {
        makeAndModel = car;
    }

    public String getMakeAndModel() {
        return makeAndModel;
    }

    public void setState(String st) {
        if (st.equals("CT") || st.equals("MA") || st.equals("ME") || st.equals("NH") || st.equals("NJ") || st.equals("NY") || st.equals("PA") || st.equals("VT")) {
            state = st;
        } else {
            System.out.println("Wrong state code: " + st);
        }
    }

    public String getState() {
        return state;
    }

    public static void main(String[] args) {
        AutoPolicy p1 = new AutoPolicy(101, "Toyota", "NJ");
        AutoPolicy p2 = new AutoPolicy(102, "Honda", "TX");

        System.out.println("p1 state: " + p1.getState());
        p1.setState("NY");
        System.out.println("p1 new state: " + p1.getState());

        p1.setState("CA");
        System.out.println("p1 state after bad code: " + p1.getState());
    }
}
