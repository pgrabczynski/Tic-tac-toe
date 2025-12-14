import java.util.Scanner;

public class Game {

    public static void main(String[] args){

        String [] valuesBoard = new String[10];

        for (int i = 0; i <valuesBoard.length; i++) {
        valuesBoard[i]= "-";
        }
        Scanner sc = new Scanner(System.in);
        String board =
                """
                123
                456
                789
                """;
        System.out.println(board);
        boolean win=false;

        int index = 1;

        while(index<10){

        Integer inputNumber = sc.nextInt();
        if(valuesBoard[inputNumber].equals("x")||(valuesBoard[inputNumber].equals("o"))){
            System.out.println("te pole jest zajete");
            index--;

        }
        else {


            if ((valuesBoard[inputNumber].equals("-")) && (index % 2 == 1)) {
                valuesBoard[inputNumber] = "x";
                System.out.println("teraz bylo x");
            } else {
                valuesBoard[inputNumber] = "o";
                System.out.println("teraz bylo o");

            }

        }

            for (int i = 1; i < valuesBoard.length; i++) {

                if(i%3==0){
                    System.out.print(valuesBoard[i]+"\n");

                }
                else {
                    System.out.print(valuesBoard[i]);
                }

            }





                if ((valuesBoard[1] + valuesBoard[2] + valuesBoard[3]).equals("xxx")) {
                    System.out.println("x wygrał");
                }
                if ((valuesBoard[4] + valuesBoard[5] + valuesBoard[6]).equals("xxx")) {
                    System.out.println("x wygrał");
                }
                if ((valuesBoard[7] + valuesBoard[8] + valuesBoard[9]).equals("xxx")) {
                    System.out.println("x wygrał");
                }
                if ((valuesBoard[1] + valuesBoard[4] + valuesBoard[7]).equals("xxx")) {
                    System.out.println("x wygrał");
                }
                if ((valuesBoard[2] + valuesBoard[5] + valuesBoard[8]).equals("xxx")) {
                    System.out.println("x wygrał");
                }
                if ((valuesBoard[3] + valuesBoard[6] + valuesBoard[9]).equals("xxx")) {
                    System.out.println("x wygrał");
                }
                if ((valuesBoard[1] + valuesBoard[5] + valuesBoard[9]).equals("xxx")) {
                    System.out.println("x wygrał");
                }
                if ((valuesBoard[3] + valuesBoard[5] + valuesBoard[7]).equals("xxx")) {
                    System.out.println("x wygrał");
                }


                if ((valuesBoard[1] + valuesBoard[2] + valuesBoard[3]).equals("ooo")) {
                    System.out.println("o wygrał");
                }
                if ((valuesBoard[4] + valuesBoard[5] + valuesBoard[6]).equals("ooo")) {
                    System.out.println("o wygrał");
                }
                if ((valuesBoard[7] + valuesBoard[8] + valuesBoard[9]).equals("ooo")) {
                    System.out.println("o wygrał");
                }
                if ((valuesBoard[1] + valuesBoard[4] + valuesBoard[7]).equals("ooo")) {
                    System.out.println("o wygrał");
                }
                if ((valuesBoard[2] + valuesBoard[5] + valuesBoard[8]).equals("ooo")) {
                    System.out.println("o wygrał");
                }
                if ((valuesBoard[3] + valuesBoard[6] + valuesBoard[9]).equals("ooo")) {
                    System.out.println("o wygrał");
                }
                if ((valuesBoard[1] + valuesBoard[5] + valuesBoard[9]).equals("ooo")) {
                    System.out.println("o wygrał");
                }
                if ((valuesBoard[3] + valuesBoard[5] + valuesBoard[7]).equals("ooo")) {
                    System.out.println("o wygrał");
                }

            index++;
                if(index==10){
                    System.out.println("REMIS");
                }

        }




    }

}
