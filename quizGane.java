import java.util.Scanner;

public class quizGane {
    public static void main(String[] args) {
        //Java Quiz Game

        //First we need a questions array
        //we need options array of 2D
        //declare variables
        //Welcome Message
        //Question (loop)
        //  options
        //  get guess from user
        //  check our guess
        //Display Final Score

        String[] questions = {"In what Verse did Jesus wept?",
                              "Who was eaten by a big fish?",
                              "How many books in the bible?",
                              "Who was Marys Husband?",
                              "Who is the Way the Truth and the Life?"};

        String[][] options = {{"1. John 11:35",
                               "2. Psalm 118:24",
                               "3. John 16:33",
                               "4. Proverbs 3:5"},
                              {"1. Adam",
                               "2. Paul",
                               "3. Jonah",
                               "4. Daniel"},
                              {"1. 66",
                               "2. 73",
                               "3. 54",
                               "4. 25"},
                              {"1. Jacob",
                               "2. Juda",
                               "3. Abraham",
                               "4. Joseph"},
                              {"1. Jesus ",
                               "2. Mary",
                               "3. Buddah",
                               "4. Muhhammed"}};

        int[] answers = {1,3,1,4,1};
        int score = 0;
        int guess;

        Scanner scanner = new Scanner(System.in);


        System.out.println("***************************");
        System.out.println("Welcome to Bible Quiz Game ");
        
        System.out.println("***************************");

        for(int i = 0; i < questions.length; i++){
            System.out.println(questions[i]);
            for(String ans : options[i] ){
                System.out.println(ans);


            }

            System.out.println("Enter Your Guess ");
            guess = scanner.nextInt();

            if(guess == answers[i]){
                System.out.println("Correct! ");
                score++;

            }else{
                System.out.println("Incorrect :(");
            }
           }
           System.out.println("Your Final Score is " + score + " out of " + questions.length);

        
        
        
        
        
        scanner.close();

    }
    
}
