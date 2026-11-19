public class QuizGrader {
    static void main(String[] args) {
        //So una, initializing the array, char data type yung ginamit kase single character lang yung laman ng array
        char answerKey[] = {'A', 'C', 'B', 'D', 'A', 'C', 'C', 'B', 'A', 'D'};

        //Wag gumamit ng " " sa char kase mag e error (nag error kanina kase nakalimutan ko, '' lang pala dapat haha)
        char studentAnswers[] = {'A', 'B', 'B', 'D', 'C', 'C', 'C', 'B', 'A', 'A'};

        //Next is declare tayo ng correct count para mamaya
        int correctCount = 0;

        //For loop, start sa index 0 hanggang sa length ng array, i increment para after niya sa 0, lilipat sa 1, 2, 3,...
        for (int i = 0; i < answerKey.length; i++) {

            //if else, if tumama yung studentAnswer sa answerKey, magdadagdag yung correctCount
            //bat "i", sa index po yan ng array, start niya i compare yung dalawang array sa [0] to [9] if parehas ba
            if (studentAnswers[i] == answerKey[i]) {
                correctCount++;
            }
        }
        //declare tayo scorePercentage and yung formula para makuha yung value niya
        /*bat may (double) sa formula, so labas po kase niyan is correctCount/answerKey, example nakuha niya 7/10
        7/10 is 0.7, if walang (double), 7/10 is magiging 0, 0 * 100 is 0 rin kaya mamamali yung output to
        Result: FAIL, so wag kakalimutan*/
        double scorePercentage = ((double) correctCount / answerKey.length) * 100;

        //Next is print nalang both correct asnwers and yung score percentage para madisplay sa output
        System.out.println("Correct Answers: " + correctCount + "/" + answerKey.length);
        System.out.println("Score Percentage: " + scorePercentage + "%");

        //So if ang score niya is greater than or equal to 70, i p-print po niya yung Result: Pass
        if (scorePercentage >= 70) {
            System.out.println("Result: PASS");

            //So if less than or equal to 69 ang nakuha, ang lalabas Result: FAIL
        } else {
            System.out.println("Result: FAIL");
        }
    }
}