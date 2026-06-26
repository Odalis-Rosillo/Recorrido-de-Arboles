
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.ArrayList;


    public class KaprekarProcessor {

        private static final int KAPREKAR_CONSTANT = 6174;
        private final int maxIterations;
        private final List<String[]> resultsTable = new ArrayList<>();

        public KaprekarProcessor(int maxIterations) {
            this.maxIterations = maxIterations;
        }

        private int kaprekarStep(int n) {
            String s = String.format("%04d", n);
            char[] digits = s.toCharArray();

            Arrays.sort(digits);
            String ascStr = new String(digits);


            StringBuilder descStrBuilder = new StringBuilder(ascStr);
            String descStr = descStrBuilder.reverse().toString();

            int descNum = Integer.parseInt(descStr);
            int ascNum = Integer.parseInt(ascStr);

            return descNum - ascNum;
        }

        public void runDemonstration(Set<Integer> numbers) {
            for (int initialNumber : numbers) {
                int currentNumber = initialNumber;
                int iterations = 0;

                while (currentNumber != KAPREKAR_CONSTANT && iterations < this.maxIterations) {
                    currentNumber = kaprekarStep(currentNumber);
                    iterations++;
                }

                storeResult(initialNumber, iterations, currentNumber);
            }
        }

        public Set<Integer> generateUniqueValidKaprekarNumbers(int count) {
            Set<Integer> numbers = new HashSet<>();
            Random random = new Random();
            while (numbers.size() < count) {
                int num = 1000 + random.nextInt(9000);

                if (isValidKaprekarNumber(num)) {
                    numbers.add(num);
                }
            }
            return numbers;
        }

        private boolean isValidKaprekarNumber(int num) {
            String s = String.valueOf(num);
            if (s.length() != 4) return false;

            char firstDigit = s.charAt(0);
            for (int i = 1; i < 4; i++) {
                if (s.charAt(i) != firstDigit) {
                    return true;
                }
            }
            return false;
        }


        private void storeResult(int initialNumber, int iterations, int finalNumber) {
            String initial = String.valueOf(initialNumber);
            String iters = String.valueOf(iterations);
            String finalResult;

            if (finalNumber == KAPREKAR_CONSTANT) {
                finalResult = "Llegó a " + KAPREKAR_CONSTANT + " (Constante)";
            } else {
                finalResult = "Límite: Quedó en " + finalNumber;
            }

            this.resultsTable.add(new String[]{initial, iters, finalResult});
        }


        public void printResultsTable() {
            if (this.resultsTable.isEmpty()) {
                System.out.println("\nNo hay resultados para mostrar.");
                return;
            }

            String[] headers = {"NÚMERO INICIAL", "ITERACIONES", "RESULTADO FINAL / SEMILLA"};
            int col1Width = headers[0].length();
            int col2Width = headers[1].length();
            int col3Width = headers[2].length();

            for (String[] row : this.resultsTable) {
                col1Width = Math.max(col1Width, row[0].length());
                col2Width = Math.max(col2Width, row[1].length());
                col3Width = Math.max(col3Width, row[2].length());
            }

            col1Width += 2;
            col2Width += 2;
            col3Width += 2;

            String separator = "+-" + "-".repeat(col1Width) + "-+-" + "-".repeat(col2Width) + "-+-" + "-".repeat(col3Width) + "-+";

            System.out.println("\n\n--- resultados de las demostraciones ---");
            System.out.println(separator);

            System.out.printf("| %-" + col1Width + "s | %-" + col2Width + "s | %-" + col3Width + "s |\n", headers[0], headers[1], headers[2]);
            System.out.println(separator);

            for (String[] row : this.resultsTable) {
                System.out.printf("| %" + col1Width + "s | %" + col2Width + "s | %-" + col3Width + "s |\n", row[0], row[1], row[2]);
            }

            System.out.println(separator);
        }
    }

