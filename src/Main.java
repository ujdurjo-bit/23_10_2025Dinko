
public class Main {
    public static void main(String[] args) {

        //IF
//        int a = 3;
//        if (a > 5) {
//            System.out.println("Broj je veći od 5");
//        }

// IF - ELSE
/*        int a = 5;
        if (a >= 5) {
            System.out.println("Broj je veći ili jednak od 5");
        } else {
            System.out.println("Broj je manji od 5");
        }*/

/*        char x = 'm';

        if (x == 'm') {
            System.out.println("Korisnik je muško ");
        } else if (x == 'ž') {
            System.out.println("Korisnik je žensko ");
        }  else {
            System.out.println("Uneseni znak nije ispravan!");
        }*/

        //za svaku unešenu brojčanu ocjenu, ispiši njenu opisnu vrijednost...nedovoljan, dovoljan, dobar, vrlo dobar, odličan
/*        int ocjena = 7;
        if (ocjena == 1) {
            System.out.println("Ocjena je nedovoljan!");
        } else if (ocjena == 2) {
            System.out.println("Ocjena je dovoljan!");
        } else if (ocjena == 3) {
            System.out.println("Ocjena je dobar!");
        } else if (ocjena == 4) {
            System.out.println("Ocjena je vrlo dobar!");
        } else if (ocjena == 5) {
            System.out.println("Ocjena je odličan!");
        } else {
            System.out.println("Nije unesena ispravna ocjena");
        }*/

/*
        int broj = 93;
        if (broj < 10) {
            System.out.println("Uneseni broj (" + broj + ") je jednoznamenkast.");
        } else if (broj < 100) {
            System.out.println("Uneseni broj (" + broj + ") je dvoznamenkast.");
        } else if (broj < 1000) {
            System.out.println("Uneseni broj (" + broj + ") je troznamenkast.");
        } else if (broj < 10000) {
            System.out.println("Uneseni broj (" + broj + ") je četveroznamenkast.");
        } else if (broj < 100000) {
            System.out.println("Uneseni broj (" + broj + ") je peteroznamenkast.");
        } else if (broj < 1000000) {
            System.out.println("Uneseni broj (" + broj + ") je šesteroznamenkast.");
        } else {
            System.out.println("Uneseni broj (" + broj + ") je sedmeroznamenkast.");
        }
*/

  /*      if ((broj <= 9)) {
            System.out.println("Uneseni broj je jednoznamenkast");
        } else if ((broj >= 100) && (broj <= 999)) {
            System.out.println("Uneseni broj je troznamenkast");
        }  else if ((broj >= 10) && (broj <= 99)) {
            System.out.println("Uneseni broj je dvoznamenkast");
        }*/

        //SWITCH
       /* int ocjena = 5;
        switch (ocjena) {
            case 1:
                System.out.println("Ocjena je nedovoljan!");
                break;
            case 2:
                System.out.println("Ocjena je dovoljan!");
                break;
            case 3:
                System.out.println("Ocjena je dobar!");
                break;
            case 4:
                System.out.println("Ocjena je vrlo dobar!");
                break;
            case 5:
                System.out.println("Ocjena je odličan!");
                break;
            default:
                System.out.println("Ocjena nije ispravna!");

        }*/

        //provjera parnih i neparnih brojeva za prvih 5 brojeva
        int brojevi = 2;

        //provjera jednakosti
        switch (brojevi) {
            case 1:
            case 3:
            case 5:
                System.out.println("Broj je neparan");
                break;

            case 2:
            case 4:
                System.out.println("Broj je paran");
                break;

            default:
                System.out.println("Ocjena nije ispravna!");

        }

    }
}