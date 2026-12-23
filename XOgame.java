import java.util.*;

public class XOgame {
    static Scanner input = new Scanner(System.in);
    static Random rand = new Random();
    static int score = 0;
    static String[][] gamespace = new String[3][3]; 

    public static void main(String[] args) {
        int choose = 0;
        do {
            System.out.println("======Welcome to X-O Game======");
            System.out.println("1- Start game");
            System.out.println("2- Exit");
            System.out.print("Choose a number: ");
            choose = input.nextInt();
            
            switch (choose) {
                case 1:
                    System.out.print("Enter Number of Round you want to play: ");
                    int NumberRound = input.nextInt();
                    score = 0;
                    for (int i = 0; i < NumberRound; i++) {
                        if (NumberRound > 1) {
                            System.out.println("\n====== Round " + (i + 1) + " ======");
                        }
                        for(int l = 0;l < 3;l++){
                            for(int u = 0;u < 3;u++){
                                gamespace[l][u] = String.valueOf(l * 3 + u + 1);
                            }
                        }
                        while (true) { 
                            printBoard();
                            System.out.print("Choose position : ");
                            int num = input.nextInt();
                            switch(num){
                                case 1:
                                    if(gamespace[0][0] == "X" || gamespace[0][0] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[0][0] = "X";
                                    }
                                    break;
                                case 2:
                                    if(gamespace[0][1] == "X" || gamespace[0][1] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[0][1] = "X";
                                    }
                                    break;
                                case 3:
                                    if(gamespace[0][2] == "X" || gamespace[0][2] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[0][2] = "X";
                                    }
                                    break;
                                case 4:
                                    if(gamespace[1][0] == "X" || gamespace[1][0] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[1][0] = "X";
                                    }
                                    break;
                                case 5:
                                    if(gamespace[1][1] == "X" || gamespace[1][1] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[1][1] = "X";
                                    }
                                    break;
                                case 6:
                                    if(gamespace[1][2] == "X" || gamespace[1][2] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[1][2] = "X";
                                    }
                                    break;
                                case 7:
                                    if(gamespace[2][0] == "X" || gamespace[2][0] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[2][0] = "X";
                                    }
                                    break;
                                case 8:
                                    if(gamespace[2][1] == "X" || gamespace[2][1] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[2][1] = "X";
                                    }
                                    break;
                                case 9:
                                    if(gamespace[2][2] == "X" || gamespace[2][2] == "O"){
                                        System.out.println("This position is occupied");
                                        continue;
                                    }else{
                                        gamespace[2][2] = "X";
                                    }
                                    break;
                                default:
                                    System.out.println("Invalid choice!");
                                    continue;
                            }

                            if (checkWin("X")) {
                                printBoard();
                                System.out.println("You win!");
                                score += 3;
                                break;
                            }
                            if (isDraw()) {
                                printBoard();
                                System.out.println("Draw!");
                                score += 1;
                                break;
                            }

                            int computer;
                            do {
                                computer = rand.nextInt(9); 
                            } while (!isFree(computer / 3, computer % 3));
                            gamespace[computer / 3][computer % 3] = "O";
                            System.out.println("Computer chose: " + (computer + 1));

                            if (checkWin("O")) {
                                printBoard();
                                System.out.println("Computer wins!");
                                break;
                            }
                        }
                        System.out.println("Score after round " + (i + 1) + ": " + score);
                    }
                    System.out.println("Your final score: " + score);
                    break;
                case 2:
                    System.out.println("Thank you For using our app!");
                    return;
                default:
                    System.out.println("Invalid Choose!");
                    break;
            }

        } while (choose != 2);

    }

    static void printBoard() {
        for (int k = 0; k < 3; k++) {
            System.out.println(" " + gamespace[k][0] + " | " + gamespace[k][1] + " | " + gamespace[k][2]);
            if (k < 2) System.out.println("---+---+---");
        }
    }

    static boolean isFree(int r, int c) {
        return !gamespace[r][c].equals("X") && !gamespace[r][c].equals("O");
    }

    static boolean checkWin(String p) {
        for (int i = 0; i < 3; i++) {
            if (gamespace[i][0].equals(p) && gamespace[i][1].equals(p) && gamespace[i][2].equals(p)){
                return true;
            }
            if (gamespace[0][i].equals(p) && gamespace[1][i].equals(p) && gamespace[2][i].equals(p)) {
                return true;
            }
        }
        return (gamespace[0][0].equals(p) && gamespace[1][1].equals(p) && gamespace[2][2].equals(p))
            || (gamespace[0][2].equals(p) && gamespace[1][1].equals(p) && gamespace[2][0].equals(p));
    }

    static boolean isDraw() {
    for (int r = 0; r < 3; r++) {         
        for (int c = 0; c < 3; c++) {     
            if (isFree(r, c)) {
                return false;             
            }
        }
    }
    return true;                          
}
}