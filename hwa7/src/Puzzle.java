import java.util.*;

/** Word puzzle.
 * @since 1.8
 */
public class Puzzle {
    private final String firstSummand;
    private final String secondSummand;
    private final String sum;

    private ArrayList<Character> firstLetters = new ArrayList<>();
    private List<Integer> leftNumbers = new ArrayList<>();

    private int solutions = 0;
    private Map<Character, Integer> solution = new HashMap<>();
    private Map<Character, Integer> solutionToShow = new HashMap<>();

   /** Solve the word puzzle.
    *  three words (addend1 addend2 sum)
    */
   public static void main (String[] args) {
       if (args.length != 3) {
           System.out.println("No input provided. Exiting.");
           return;
       }

       Puzzle puzzle = new Puzzle(args);
       puzzle.run();
   }

   public void run() {
       if (solvePuzzle()) {
           System.out.println("The program has found " + solutions + " solutions for the puzzle: " + firstSummand +
                   " + " + secondSummand + " = " + sum  + ". The following is suitable solution: " + solutionToShow + ".");
       } else {
           System.out.println("No suitable solutions found for the puzzle: " + firstSummand + " + " + secondSummand +
                   " = " + sum  + ".");
       }
   }

   public Puzzle(String input) {
       this(input.split(" "));
   }

   public Puzzle(String[] args) {
       if (args.length != 3) {
           throw new IllegalArgumentException("Given input " + Arrays.toString(args) + " is invalid. The input " +
                   "should consist of 3 words: two summands and their sum.");
       }
       this.firstSummand = args[0];
       this.secondSummand = args[1];
       this.sum = args[2];
   }

   public boolean solvePuzzle() {
       checkLengths();
       writeList();
       for (int i = 0; i < 10; i++) {
           leftNumbers.add(i);
       }

       int sumsToCheck = sum.length();
       int transfer = 0;

       int currentCycle = 0;
       tryNumbers(currentCycle,  transfer, sumsToCheck);
       return solutions != 0;
   }

    private void tryNumbers(int currentCycle, int transfer, int sumsToCheck) {
        //System.out.println("Started cycle " +  currentCycle + ". Available numbers: " + leftNumbers.toString() + ". Current solution: " + solution.toString());
        if (currentCycle >= sumsToCheck) {
            return;
        }

        int firstNum = 0;
        if (currentCycle < firstSummand.length()) {

            char currentCharacter = firstSummand.charAt(firstSummand.length() - 1 - currentCycle);

            Integer currentNum = solution.get(currentCharacter);
            if (currentNum == null) {
                ArrayList<Integer> currentPossibilities = new ArrayList<>(leftNumbers);
                for (Integer currentPossibility : currentPossibilities) {
                    if (isFirstLetter(currentCharacter) && currentPossibility == 0) {
                        continue;
                    }

                    leftNumbers.remove(currentPossibility);
                    solution.put(currentCharacter, currentPossibility);

                    tryNumbers(currentCycle, transfer, sumsToCheck);

                    solution.put(currentCharacter, null);
                    leftNumbers.add(currentPossibility);
                }
                return;
            } else {
                firstNum = currentNum;
            }
        }

        int secondNum = 0;
        if (currentCycle < secondSummand.length()) {

            char currentCharacter = secondSummand.charAt(secondSummand.length() - 1 - currentCycle);

            Integer currentNum = solution.get(currentCharacter);
            if  (currentNum == null) {
                ArrayList<Integer> currentPossibilities = new ArrayList<>(leftNumbers);
                for (Integer currentPossibility : currentPossibilities) {
                    if (isFirstLetter(currentCharacter) && currentPossibility == 0) {
                        continue;
                    }

                    leftNumbers.remove(currentPossibility);
                    solution.put(currentCharacter, currentPossibility);

                    tryNumbers(currentCycle, transfer, sumsToCheck);

                    solution.put(currentCharacter, null);
                    leftNumbers.add(currentPossibility);
                }
                return;
            } else {
                secondNum = currentNum;
            }
        }

        Integer thirdNum = firstNum + secondNum + transfer;
        int nextTransfer = 0;
        if (thirdNum > 9) {
            thirdNum = thirdNum - 10;
            nextTransfer = 1;
        }

        char sumCharacter = sum.charAt(sum.length() - 1 - currentCycle);
        if (isFirstLetter(sumCharacter) && thirdNum == 0) {
            return;
        }

        Integer sumNum = solution.get(sumCharacter);
        if (sumNum == null) {
            if (!leftNumbers.contains(thirdNum)) {
                return;
            }
            if (isFirstLetter(sumCharacter) && thirdNum == 0) {
                return;
            }

            leftNumbers.remove(thirdNum);
            solution.put(sumCharacter, thirdNum);

            tryNumbers(currentCycle, transfer, sumsToCheck);

            solution.put(sumCharacter, null);
            leftNumbers.add(thirdNum);
            return;

        }

        if (!thirdNum.equals(sumNum)) {
            return;
        }

        transfer = nextTransfer;
        if (currentCycle + 1 == sumsToCheck) {
            if (transfer == 0) {
                solutions++;
                if (solutions == 1) {
                    this.solutionToShow = new HashMap<>(solution);
                }
            } else {
                return;
            }
        }

        currentCycle++;
        tryNumbers(currentCycle, transfer, sumsToCheck);
    }

   private void checkLengths() {
       int firstSummandLength = firstSummand.length();
       if (firstSummandLength > 18) {
           throw new RuntimeException("The first summand is invalid: " + firstSummand + ". The word cannot be " +
                   "longer than 18 characters.");
       } else if (firstSummandLength == 0) {
           throw new RuntimeException("The first summand is empty.");
       }

       int secondSummandLength = secondSummand.length();
       if (secondSummandLength > 18) {
           throw new RuntimeException("The second summand is invalid: " + secondSummand + ". The word cannot be " +
                   "longer than 18 characters.");
       } else if (secondSummandLength == 0) {
           throw new RuntimeException("The second summand is empty.");
       }

       int sumLength = sum.length();
       if (sumLength > 18) {
           throw new RuntimeException("The sum is invalid: " + sum + ". The word cannot be longer than 18 characters.");
       }  else if (sumLength == 0) {
           throw new RuntimeException("The sum is empty.");
       }

       if (sumLength < firstSummandLength || sumLength < secondSummandLength) {
           throw new RuntimeException("There are no solutions in this puzzle because the sum is too little: " + sum +
                   ". Sum must be larger than any of the summands.");
       }
   }

   private void writeList() {
       List<Character> uniqueCharacters = new ArrayList<>();

       readWord(firstSummand, uniqueCharacters);
       readWord(secondSummand, uniqueCharacters);
       readWord(sum,uniqueCharacters);

       int length = uniqueCharacters.size();
       if (length > 10) {
           throw new RuntimeException("There are no solutions in this puzzle since words include too many unique " +
                   "letters: " + length + ". Should be no more than 10.");
       }

       for (Character uniqueCharacter : uniqueCharacters) {
           solution.put(uniqueCharacter, null);
       }

   }

   private void readWord(String word, List<Character> uniqueCharacters) {
       char[] chars = word.toCharArray();
       for (int i = 0; i < chars.length; i++) {
           if ((chars[i] >= 'A' && chars[i] <= 'Z')) {
               if (i == 0) {
                   firstLetters.add(chars[i]);
               }
               if (!uniqueCharacters.contains(chars[i])) {
                   uniqueCharacters.add(chars[i]);
               }
           } else {
               throw new RuntimeException("The word is invalid: " + word + ". The word contains invalid character: " +
                       chars[i] + ". The word should be written using only uppercase Latin letters.");
           }
       }
   }

   private boolean isFirstLetter(Character character) {
       for (int i = 0; i < 3; i++) {
           if (firstLetters.get(i) == character) {
               return true;
           }
       }
       return false;
   }
}

