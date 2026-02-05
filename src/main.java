import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        new main().showMainMenu();
    }

    public void showMainMenu() {
        String[] tittleBooks = {"Buku 1", "Buku 2", "Buku 3"};
        int[] priceBooks = {1000, 5000, 8000};
        Scanner scanner = new Scanner(System.in);
        int chosen = 0;
        do{

        System.out.println("1. View Book");
        System.out.println("2. Buy Book");
        System.out.println("3. Exit");
        System.out.print("Pilih [1-3] : ");


        chosen = scanner.nextInt();
        if (chosen == 1) {
            viewBook(tittleBooks, priceBooks);
        } else if (chosen == 2) {
            buyBook(tittleBooks, priceBooks);
        }
    }while(chosen != 3);
}

    public void viewBook(String [] tittleBooks, int [] priceBooks){
        for(int i = 0; i< tittleBooks.length; i++){
            System.out.println((i+1) + ". " + tittleBooks[i] + " @" + priceBooks[i]);
        }

    }

    public void buyBook(String [] tittleBooks, int[] priceBooks){
        System.out.println("Pilih buku yang ingin di pilih 1-3: ");

        Scanner scanner = new Scanner (System.in);
        int bookchosen = scanner.nextInt();

        System.out.println("Jumlah buku yang dibeli 1-3: ");
        int amountbookchosen = scanner.nextInt();

        System.out.println("Anda Membeli buku " + tittleBooks[bookchosen-1] + " @" + priceBooks[bookchosen-1] + " sebanyak" + amountbookchosen + " dengan total" + priceBooks[bookchosen-1]*amountbookchosen);

    }

}
