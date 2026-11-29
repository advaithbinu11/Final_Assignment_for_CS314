/* CS 314 STUDENTS: FILL IN THIS HEADER.
 *
 * Student information for assignment:
 *
 *  On my honor, Advaith Binu, this programming assignment is my own work
 *  and I have not provided this code to any other student.
 *
 *  UTEID:
 *  email address:
 *  TA name:
 */

/**
 * Focused test cases for the 2014 season data files
 * (div12014.txt game results and 2014ap_poll.txt final poll).
 *
 * These tests pin the FootballRanker root mean square error for
 * each of the three ranking strategies, plus a couple of direct
 * Graph edge checks drawn from known 2014 game results. Expected
 * values were produced by running the reference implementation
 * against the 2014 data files.
 */
public class Ranker2014Test {

    // data files for the 2014 college football season
    private static final String GAME_RESULTS_FILE = "div12014.txt";
    private static final String POLL_FILE = "2014ap_poll.txt";

    // expected root mean square error for each ranking strategy,
    // rounded to one decimal place (matches FootballRanker output)
    private static final double EXPECTED_UNWEIGHTED_RMSE = 10.1;
    private static final double EXPECTED_WEIGHTED_RMSE = 8.5;
    private static final double EXPECTED_WIN_ADJUSTED_RMSE = 4.2;

    // placeholder edge cost used when building a tiny probe graph
    private static final double PROBE_COST = 1.0;

    private static int testsPassed;
    private static int testsRun;

    /**
     * Run all 2014 test cases and print a summary.
     * @param args None expected.
     */
    public static void main(String[] args) {
        testsPassed = 0;
        testsRun = 0;

        System.out.println("RUNNING 2014 SEASON TEST CASES\n");
        rankingErrorTests();
        graphEdgeTests();

        System.out.println("\nSUMMARY: " + testsPassed + " of "
                + testsRun + " tests passed.");
    }

    // Verify the RMSE of each ranking strategy against the 2014 poll.
    private static void rankingErrorTests() {
        System.out.println("Ranking RMSE tests:");
        FootballRanker ranker = new FootballRanker(GAME_RESULTS_FILE, POLL_FILE);

        checkDouble("doUnweighted RMSE",
                EXPECTED_UNWEIGHTED_RMSE, ranker.doUnweighted(false));
        checkDouble("doWeighted RMSE",
                EXPECTED_WEIGHTED_RMSE, ranker.doWeighted(false));
        checkDouble("doWeightedAndWinPercentAdjusted RMSE",
                EXPECTED_WIN_ADJUSTED_RMSE,
                ranker.doWeightedAndWinPercentAdjusted(false));
    }

    // Verify directed edges from a known 2014 result (Ohio State beat Navy).
    private static void graphEdgeTests() {
        System.out.println("\nGraph edge tests:");
        Graph g = new Graph();
        g.addEdge("Ohio State", "Navy", PROBE_COST);

        checkBoolean("edge Ohio State -> Navy exists",
                true, g.edgeExists("Ohio State", "Navy"));
        checkBoolean("edge Navy -> Ohio State does not exist (directed)",
                false, g.edgeExists("Navy", "Ohio State"));
    }

    // Report whether an actual double matches the expected value.
    private static void checkDouble(String label, double expected, double actual) {
        testsRun++;
        if (expected == actual) {
            testsPassed++;
            System.out.println("PASSED: " + label + " = " + actual);
        } else {
            System.out.println("FAILED: " + label
                    + " expected " + expected + " but was " + actual);
        }
    }

    // Report whether an actual boolean matches the expected value.
    private static void checkBoolean(String label, boolean expected, boolean actual) {
        testsRun++;
        if (expected == actual) {
            testsPassed++;
            System.out.println("PASSED: " + label);
        } else {
            System.out.println("FAILED: " + label
                    + " expected " + expected + " but was " + actual);
        }
    }
}
