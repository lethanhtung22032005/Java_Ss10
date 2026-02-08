package btth;

public class Main {
    public static void main(String[] args) {

        Payable card = new CreditCard(
                "Nguyen Van A",
                "CC01",
                "1234567812345678",
                "123",
                5000000
        );

        Payable wallet = new EWallet(
                "Tran Van B",
                "EW01",
                "0912345678",
                2000000
        );

        ((PaymentMethod) card).validate();
        ((PaymentMethod) wallet).validate();

        card.pay(1000000);
        wallet.pay(300000);

        Payable reward = new Payable() {
            @Override
            public void pay(double money) {
                int point = (int)(money / 1000);
                System.out.println("Thanh toán bằng điểm thưởng");
                System.out.println("Đã dùng: " + point + " điểm");
            }
        };

        reward.pay(500000);
    }
}
