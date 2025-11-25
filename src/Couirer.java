import java.util.Scanner;

public class Couirer {
    public static void main(String[] args) {
        System.out.println("Zehmet olmasa catdirilma olacaq seheri qeyd edin.");
        Scanner sc = new Scanner(System.in);
        String seher = sc.nextLine();
        int price;

        switch (seher) {
            case "Bakı":
                System.out.println("Zehmet olmasa sifarisin meblegini qeyd edin");
                price = sc.nextInt();
                if(price >= 50) {
                    System.out.println("Catdirilma PULSUZDUR!!");
                }else if (price <= 50 && price > 0) {
                    System.out.println("Catdirilma 5 AZN");
                }else{
                    System.out.println("Sifarisin meblegini duzgun qeyd edin.");
                }

                break;
            case "Sumqayıt":
                System.out.println("Zehmet olmasa sifarisin meblegini qeyd edin");
                price = sc.nextInt();
                if(price >= 50) {
                    System.out.println("Catdirilma PULSUZDUR!!");
                }else if (price <= 50 && price > 0) {
                    System.out.println("Catdirilma 7 AZN");
                }else{
                    System.out.println("Sifarisin meblegini duzgun qeyd edin.");
                }
                break;
            case "Xırdalan":
                System.out.println("Zehmet olmasa sifarisin meblegini qeyd edin");
                price = sc.nextInt();
                if(price >= 50) {
                    System.out.println("Catdirilma PULSUZDUR!!");
                }else if (price <= 50 && price > 0) {
                    System.out.println("Catdirilma 6 AZN");
                }else{
                    System.out.println("Sifarisin meblegini duzgun qeyd edin.");
                }
                break;
                default:
                    System.out.println("Xidmət mövcud deyil");
        }
    }
}
