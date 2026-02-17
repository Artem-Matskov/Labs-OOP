void main() {
    // 1. legal and illegal variables
    // legal:
    int age = 15;
    double price = 4.5;
    boolean isWorking = true;
    /* illegal:
    int 3 = 4; // name of the variable can't start with a number
    byte numb = 382; // number is too big for the byte variable
    number = 39; // no variable is given
    */

    // 2. case sensitivity
    int score = 3;
    int Score = 45;
    int SCORE = 89;
    System.out.println("2:");
    System.out.println(score);
    System.out.println(Score);
    System.out.println(SCORE);

    // 3. the constant
    final int doorNumber = 17;
    // doorNumber = 18; // uh oh that's an error

    // 4. floating point suffixes
    // float sum = 6.53; // error, the number without f at the end is considered a double by default
    float sum = 6.53f;

    // 5. string vs char
    char c = 'A';
    String s = "A";
    // c = s; error - char is no more than 1 character, String is well more than that
    // s = c; (also char is a primitive, while String is a class)

    // 6. integer truncation
    int a = 10;
    int b = 3;
    double ab = a / b;
    System.out.println("6. " + ab); // the result is 3.0 because if we'll do math actions with integers it'll stay in int range no matter what

    // 7. implicit widening
    byte bbb = 100;
    long lll = bbb;
    System.out.println("7. " + lll);

    // 8. explicit narrowing
    double d = 9.99;
    int iii = (int)d;
    System.out.println("8. " + iii);

    // 9. the modulus logic
    int what = 157;
    int odd = what % 2;
    if (odd != 0) { System.out.println("9. The number is odd"); }
    else { System.out.println("9. The number is even"); }

    // 10. escape formatting
    System.out.println("1\t2\t3\n4\t5\t6\n7\t8\t9");

    // 11. array bounds
    int[] numbers = new int[3];
    // numbers[3] = 45; // causes ArrayIndexOutOfBoundsException
    // System.out.println(numbers[3]);

    // 12. array shortcut
    int[] favNumbers = {4, 17, 11, 20, 0};
    System.out.println("12. first: " + favNumbers[0]);
    System.out.println("12. last: " + favNumbers[favNumbers.length - 1]);

    GradeBook dude = new GradeBook("Alex", 78, 54);
    dude.calculateResult();
    dude.displaySummary();

    InvestmentTracker money = new InvestmentTracker(1000, 5, 10);
    money.calculateTotal();
}

public class GradeBook
{
    String studentName;
    int assignmentScore;
    int examScore;
    double finalGrade;

    public GradeBook(String studentName, int assignmentScore, int examScore)
    {
        this.studentName = studentName;
        this.assignmentScore = assignmentScore;
        this.examScore = examScore;
    }

    public void calculateResult()
    {
        finalGrade = (double) assignmentScore * 0.4 + examScore * 0.6;
    }

    public void displaySummary()
    {
        System.out.println("Name: " + studentName +
                "\nRaw Scores: " + assignmentScore + " | " + examScore +
                "\nFinal Weighted Grade: " + finalGrade + "%");
    }
}

public class InvestmentTracker
{
    double principal;
    double interestRate;
    int years;

    public InvestmentTracker(double principal, double interestRate, int years)
    {
        this.principal = principal;
        this.interestRate = interestRate;
        this.years = years;
    }

    /**
     * calculateTotal method uses the following formula for calculation:
     * Total = Principal * (1 + interestRate%)^years
     *
     * where:
     *  Principal - your total investment
     *  interestRate% - self-explanatory
     *  years - total length of investment
     *
     * @author Artem Matskov
     */
    public void calculateTotal()
    {
        double total = principal * Math.pow(1 + (interestRate * 0.01), years);
        double rounded = Math.round(total);
        System.out.println("Your investment will end up with $" + rounded);
    }
}