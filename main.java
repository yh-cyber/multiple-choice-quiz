//Name: Hossain,Yusyra
//Date: July 8, 2024
import java.util.Scanner;
import java.text.DecimalFormat;
public class Main {
public static void main(String[] args) {
// Create a Scanner object for user input
Scanner input = new Scanner(System.in);
// Create a decimal format to round the final percentage to two decimal
places
DecimalFormat rounded = new DecimalFormat("#.##");
//Constant declaration
final int numberOfQuestions = 7;
//Variable declaration
int correctAnswers = 0;
int incorrectAnswers = 0;
//Purpose of Program
System.out.println("Welcome to the Ultimate General Knowledge Quiz!");
System.out.println("");
System.out.println("How much do you really know about the world? Test
your knowledge across Literature, Arts, Sciences, History, Fiction, and
Geography. Are you ready to challenge yourself and discover how much you know
about the world's highlights? Good luck!");
System.out.println("");
System.out.println("To play, read each question and choose the correct
answer by entering ONLY the corresponding letter. At any given time, you can
type '0' to exit the quiz.");
//First Question
System.out.println("");
System.out.println("");
System.out.println("");
System.out.println("Question 1: What is the capital of Belgium?");
System.out.println("A) Brussels");
System.out.println("B) Berlin");
System.out.println("C) Rome");
System.out.println("D) Madrid");
System.out.print("Enter your answer (A, B, C, or D): ");
//Take User Input
String answer1 = input.nextLine();
//Correct Answer
if (answer1.equals("A") || answer1.equals("a"))
{
System.out.println("Correct! Good Job!");
correctAnswers = correctAnswers + 1; //Add 1 to the correct answer
counter
}
//Quit Quiz
else if (answer1.equals("0"))
{
System.out.println("Sorry to see you go!" + " You got " +
correctAnswers + " out of " + numberOfQuestions + " correct!");
System.exit(0); //End Program
}
//Incorrect Answer
else
{
System.out.println("Incorrect. The capital of Belgium is
Brussels.");
incorrectAnswers = incorrectAnswers + 1; //Add 1 to the incorrect
answer counter
}
//Second Question
System.out.println("");
System.out.println("");
System.out.println("Question 2: Who painted the famous work 'Starry
Night'?");
System.out.println("A) Pablo Picasso");
System.out.println("B) Claude Monet");
System.out.println("C) Vincent van Gogh");
System.out.println("D) Leonardo da Vinci");
System.out.print("Enter your answer (A, B, C, or D): ");
//Take User Input
String answer2 = input.nextLine();
//Correct Answer
if (answer2.equals("C") || answer2.equals("c"))
{
System.out.println("Correct! Good Job!");
correctAnswers = correctAnswers + 1; //Add 1 to the correct
answer counter
}
//Quit Quiz
else if (answer2.equals("0"))
{
System.out.println("Sorry to see you go!" + " You got " +
correctAnswers + " out of " + numberOfQuestions + " correct!");
System.exit(0); //End Program
}
//Incorrect Answer
else
{
System.out.println("Incorrect. The painting 'Starry Night' was
painted by Vincent van Gogh.");
incorrectAnswers = incorrectAnswers + 1; //Add 1 to the
incorrect answer counter
}
//Third Question
System.out.println("");
System.out.println("");
System.out.println("Question 3: What is the largest ocean on Earth by
area?");
System.out.println("A) Atlantic Ocean");
System.out.println("B) Pacific Ocean");
System.out.println("C) Indian Ocean");
System.out.println("D) Arctic Ocean");
System.out.print("Enter your answer (A, B, C, or D): ");
//Take User Input
String answer3 = input.nextLine();
//Correct Answer
if (answer3.equals("B") || answer3.equals("b"))
{
System.out.println("Correct! Good Job!");
correctAnswers = correctAnswers + 1; //Add 1 to the correct answer
counter
}
//Quit Quiz
else if (answer3.equals("0"))
{
System.out.println("Sorry to see you go!" + " You got " +
correctAnswers + " out of " + numberOfQuestions + " correct!");
System.exit(0); //End Program
}
//Incorrect Answer
else
{
System.out.println("Incorrect. The largest ocean on Earth by area
is the Pacific Ocean.");
incorrectAnswers = incorrectAnswers + 1; //Add 1 to the incorrect
answer counter
}
//Fourth Question
System.out.println("");
System.out.println("");
System.out.println("Question 4: Who is the author of the famous novel
'To Kill a Mockingbird'?");
System.out.println("A) J.K. Rowling");
System.out.println("B) Harper Lee");
System.out.println("C) Roald Dahl");
System.out.println("D) Robert Louis Stevenson");
System.out.print("Enter your answer (A, B, C, or D): ");
//Take User Input
String answer4 = input.nextLine();
//Correct Answer
if (answer4.equals("B") || answer4.equals("b"))
{
System.out.println("Correct! Good Job!");
correctAnswers = correctAnswers + 1; //Add 1 to the correct answer
counter
}
//Quit Quiz
else if (answer4.equals("0"))
{
System.out.println("Sorry to see you go!" + " You got " +
correctAnswers + " out of " + numberOfQuestions + " correct!");
System.exit(0); //End Program
}
//Incorrect Answer
else
{
System.out.println("Incorrect. The author of the novel 'To Kill a
Mockingbird' is Harper Lee.");
incorrectAnswers = incorrectAnswers + 1; //Add 1 to the incorrect
answer counter
}
//Fifth Question
System.out.println("");
System.out.println("");
System.out.println("Question 5: Which of the following Marvel
characters is not a member of the Avengers?");
System.out.println("A) Black Widow");
System.out.println("B) Thor");
System.out.println("C) Hawkeye");
System.out.println("D) Dark Phoenix");
System.out.print("Enter your answer (A, B, C, or D): ");
//Take User Input
String answer5 = input.nextLine();
//Correct Answer
if (answer5.equals("D") || answer5.equals("d"))
{
System.out.println("Correct! Good Job!");
correctAnswers = correctAnswers + 1; //Add 1 to the correct answer
counter
}
//Quit Quiz
else if (answer5.equals("0"))
{
System.out.println("Sorry to see you go! You got " +
correctAnswers + " out of " + numberOfQuestions + " correct!");
System.exit(0); //End Program
}
//Incorrect Answer
else
{
System.out.println("Incorrect. The Marvel character who is not a
member of the Avengers is Dark Phoenix.");
incorrectAnswers = incorrectAnswers + 1; //Add 1 to the incorrect
answer counter
}
//Sixth Question
System.out.println("");
System.out.println("");
System.out.println("Question 6: What is the largest organ in the human
body?");
System.out.println("A) Liver");
System.out.println("B) Skin");
System.out.println("C) Intestines");
System.out.println("D) Lungs");
System.out.print("Enter your answer (A, B, C, or D): ");
//Take User Input
String answer6 = input.nextLine();
//Correct Answer
if (answer6.equals("B") || answer6.equals("b"))
{
System.out.println("Correct! Good Job!");
correctAnswers = correctAnswers + 1; //Add 1 to the correct answer
counter
}
//Quit Quiz
else if (answer5.equals("0"))
{
System.out.println("Sorry to see you go! You got " +
correctAnswers + " out of " + numberOfQuestions + " correct!");
System.exit(0); //End Program
}
//Incorrect Answer
else
{
System.out.println("Incorrect. The largest organ in the human
body is the skin.");
incorrectAnswers = incorrectAnswers + 1; //Add 1 to the incorrect
answer counter
}
//Seventh Question
System.out.println("");
System.out.println("");
System.out.println("Question 7: In which year did Christopher Columbus
first reach America?");
System.out.println("A) 1492");
System.out.println("B) 1776");
System.out.println("C) 1812");
System.out.println("D) 1620");
System.out.print("Enter your answer (A, B, C, or D): ");
//Take User Input
String answer7 = input.nextLine();
//Correct Answer
if (answer7.equals("D") || answer7.equals("d"))
{
System.out.println("Correct! Good Job!");
correctAnswers = correctAnswers + 1;
}
//Quit Quiz
else if (answer5.equals("0"))
{
System.out.println("Sorry to see you go! You got " +
correctAnswers + " out of " + numberOfQuestions + " correct!");
System.exit(0); //End Program
}
//Incorrect Answer
else
{
System.out.println("Incorrect. Christopher Columbus first reached
the Americas in 1620.");
incorrectAnswers = incorrectAnswers + 1; //Add 1 to the incorrect
answer counter
}
//Game Statistics
System.out.println("");
System.out.println("");
System.out.println("");
System.out.println("Congratulations for completing the quiz! You got "
+ correctAnswers + " out of " + numberOfQuestions + " correct!");
System.out.println("");
System.out.println("Game Statistics:");
System.out.println("Answers Correct: " + correctAnswers);
System.out.println("Answers Incorrect: " + incorrectAnswers);
//Calculate Percentage of Correct Answers:
double percentageCorrect = (double) correctAnswers / (double)
numberOfQuestions * 100;
System.out.println("Percentage of Correct Answers: " +
rounded.format(percentageCorrect) + "%");
//Calculate Grade
if (percentageCorrect == 100)
{
System.out.println("Woah! You got a perfect score! You must be a
genius!");
}
else if (percentageCorrect >= 90)
{
System.out.println("Grade: A");
}
else if (percentageCorrect >= 80)
{
System.out.println("Grade: B");
}
else if (percentageCorrect >= 70)
{
System.out.println("Grade: C");
}
else if (percentageCorrect >= 60)
{
System.out.println("Grade: D");
}
else
{
System.out.println("Grade: F");
}
//Conclusion
System.out.println("");
System.out.println("Thank you for playing the Ultimate General
Knowledge Quiz!");
//Close Scanner object to release resources
input.close();
}
}