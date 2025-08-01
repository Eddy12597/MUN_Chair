import java.util.*;

public class Main {
    //Todo
    //For future developments: print a calculated number of indents for clearer output
    public static int numIndents = 0;
    public static void printIndents() {
        for (int i = 0; i < numIndents; i++){
            System.out.print("\t");
        }
    }

    //Global variables
    public static String committeeName;
    public static ArrayList<Delegate> countryList = new ArrayList<>();
    public static ArrayList<String> countryNameList = new ArrayList<>();
    public static ArrayList<String> topicList = new ArrayList<>();
    public static ArrayList<Integer> votingStatus = new ArrayList<>();
    public static ArrayList<ArrayList<Delegate>> blocs = new ArrayList<>();
    public static int speechLength;

    //Global finals
    //0: to set the agenda
    //1: to extend the speaker's list
    //2. to extend POIs
    //3. to divide the house
    //4. to adjourn the session
    //5. to move into voting procedure
    //6. to move into unmod
    //7. to move into mod
    public static final String[] motionList = {
            "to set the agenda", "to extend the speaker's list", "to extend POIs",
            "to divide the house","to adjourn the session", "to move into voting procedure",
            "to move into un-moderated caucus", "to move into moderated caucus"
    };
    public static final double TWO_THIRDS_THRESHOLD = 2.0/3.0;
    public static final double HALF_THRESHOLD = 0.5;

    //Prints country list
    static void printCountryList() {
        System.out.println("Country List:");
        for (Delegate delegate : countryList) {
            System.out.println(delegate);
        }
    }
    //Converts Integers to roman numerals (lower case)
    public static String intToRoman(int num) {
        // Arrays to hold Roman numeral symbols and their values
        String[] romanSymbols = {"i", "ii", "iii", "iv", "v", "vi", "vii", "viii", "ix", "x",
                "xi", "xii", "xiii", "xiv", "xv", "xvi", "xvii", "xviii", "xix", "xx"};

        if (num >= 1 && num <= 20) {
            return romanSymbols[num - 1];  // Return the Roman numeral for the given number
        }

        return "Out of range";  // Handle numbers outside the range of 1-20
    }

    // Simple Majority Vote Method (Pass or Fail based on majority)
    static boolean simpleMajorityVote(String topic) {
        Scanner scanner = new Scanner(System.in);
        String result;
        int numCountries = countryList.size();
        int votingMode = 1; // 0 = simple vote, 1 = roll call vote
        int mustVote;
        int votingCountries = 0;

        System.out.println("Allow abstentions? 0 = allow, 1 = must vote");
        mustVote = scanner.nextInt();

        if (mustVote == 0) {
            System.out.println("Roll call vote? 0 = simple vote, 1 = roll call vote:");
            votingMode = scanner.nextInt();
        }

        int sum = 0;
        if (votingMode == 1) {
            // Roll call vote
            for (int i = 0; i < numCountries; i++) {
                System.out.println("Enter Vote for Country: " + countryList.get(i));
                if (votingStatus.get(i) == 1 && mustVote == 0) {
                    System.out.println("Country " + countryList.get(i) + " must vote");
                }
                int vote;
                if (mustVote == 0) {
                    // Allow abstentions
                    System.out.println("0 = against, 1 = for, 2 = abstain");
                    vote = scanner.nextInt();
                    if (vote != 2) {
                        votingCountries++;
                        sum += vote;
                    }
                } else {
                    // Must vote (no abstentions)
                    System.out.println("0 = against, 1 = for (no abstentions)");
                    vote = scanner.nextInt();
                    if (vote != 0) sum++; // Count only "for" votes
                    votingCountries++;
                }
                // Print out delegate vote
                System.out.println("Vote for delegate of " + countryList.get(i) + ": " + ((vote == 0 || vote == 1) ?
                        (vote == 0 ? "for" : "against"):"abstain"));
            }
        } else {
            // Simple majority vote
            System.out.println("Enter the number of countries voting for:");
            sum = scanner.nextInt();
            votingCountries = numCountries; // All countries vote
        }

        // Use HALF_THRESHOLD instead of numCountries / 2
        result = sum >= HALF_THRESHOLD * votingCountries ? "Pass" : "Fail";

        System.out.println("Vote result for topic: " + topic);
        System.out.println(result);
        scanner.close();
        return result.equals("Pass");
    }
    // Majority Vote Method (Pass or Fail based on two-thirds majority)
    static boolean majorityVote(String topic) {
        Scanner scanner = new Scanner(System.in);
        String result;
        int numCountries = countryList.size();
        int votingMode = 1; // 0 = simple vote, 1 = roll call vote
        int mustVote;
        int votingCountries = 0;
        int forVotes = 0;
        int againstVotes = 0;

        System.out.println("Allow abstentions? 0 = allow, 1 = must vote");
        mustVote = scanner.nextInt();

        if (mustVote == 0) {
            System.out.println("Roll call vote? 0 = simple vote, 1 = roll call vote:");
            votingMode = scanner.nextInt();
        }

        if (votingMode == 1) {
            // Roll call vote
            for (int i = 0; i < numCountries; i++) {
                System.out.println("Enter Vote for Country: " + countryList.get(i));
                if (votingStatus.get(i) == 1 && mustVote == 0) {
                    System.out.println("Country " + countryList.get(i) + " must vote");
                }
                int vote;
                if (mustVote == 0) {
                    // Allow abstentions
                    System.out.println("0 = against, 1 = for, 2 = abstain");
                    vote = scanner.nextInt();
                    if (vote == 1) forVotes++;
                    else if (vote == 0) againstVotes++;
                    if (vote != 2) votingCountries++;
                } else {
                    // Must vote (no abstentions)
                    System.out.println("0 = against, 1 = for (no abstentions)");
                    vote = scanner.nextInt();
                    if (vote == 1) forVotes++;
                    else if (vote == 0) againstVotes++;
                    votingCountries++;
                }
                // Print out delegate vote
                System.out.println("Vote for delegate of " + countryList.get(i) + ": " + ((vote == 0 || vote == 1) ?
                        (vote == 0 ? "for" : "against"):"abstain"));
            }
        } else {
            // Simple majority vote
            System.out.println("Enter the number of countries voting for:");
            forVotes = scanner.nextInt();
            System.out.println("Enter the number of countries voting against:");
            againstVotes = scanner.nextInt();
            votingCountries = numCountries; // All countries vote
        }

        // Use TWO_THIRDS_THRESHOLD instead of 2.0 / 3.0
        result = forVotes >= TWO_THIRDS_THRESHOLD * votingCountries ? "Pass" : "Fail";

        System.out.println("Vote result for topic: " + topic);
        System.out.println(result);
        scanner.close();
        return result.equals("Pass");
    }
    // POI Method
    static void POISession(int numPOIs, @org.jetbrains.annotations.NotNull Delegate delegate) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("POI Session for " + delegate.getCountryName());
        if (numPOIs <= 0) {
            System.out.println("No POIs");
        } else {
            List<String> POIList = new ArrayList<>();
            for (int i = 0; i < numPOIs; i++) {
                System.out.print("Enter country for POI " + (i + 1) + " ('exit' to break): ");
                String temp = scanner.next();
                if (!temp.equals("exit")){
                    POIList.add(temp);
                } else break;
            }

            for (String country : POIList) {
                System.out.println("POI from " + country + ":");
                // Simulate POI handling
                while (scanner.next().charAt(0) != 'f') {
                    // Wait for 'f' to complete POI
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }

                System.out.println("POI from " + country + " complete");

                // Follow-up
                System.out.print("Follow up from country " + country + "? (true/false): ");
                boolean followUp = scanner.nextBoolean();
                if (followUp) {
                    System.out.println("Follow Up from country " + country);
                    while (scanner.next().charAt(0) != 'f') {
                        // Wait for 'f' to complete Follow Up
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.println("Follow Up from country " + country + " complete");
                }
            }
        }

        // Extend POIs
        System.out.print("Motion to extend POIs? (1 for yes, 0 for no): ");
        boolean extPOIList = scanner.nextInt() == 1;
        if (extPOIList) {
            System.out.print("Enter the number of additional POIs: ");
            int additionalPOIs = scanner.nextInt();
            List<Delegate> POIList = new ArrayList<>();
            for (int i = 0; i < additionalPOIs; i++) {
                System.out.print("Enter additional POI " + (i + 1) + ": ");
                String temp = scanner.next();
                POIList.add(new Delegate(temp));
            }
//
//            for (String country : POIList) {
//                System.out.println("POI from " + country + ":");
//                // Simulate POI handling
//                while (scanner.next().charAt(0) != 'f') {
//                    // Wait for 'f' to complete POI
//                    try {
//                        Thread.sleep(1000);
//                    } catch (InterruptedException e) {
//                        Thread.currentThread().interrupt();
//                    }
//                }
//                System.out.println("POI from " + country + " complete");
//            }
            for (Delegate delegate1 : POIList) {
                POISession(additionalPOIs, delegate1);
            }
        }
    }
    // Speech Method
    static void speech(int seconds) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Starting speech for " + seconds + " seconds...");

        // Create a new thread for handling the countdown and reminders
        Thread countdownThread = new Thread(() -> {
            // Variables to track reminder state
            boolean reminder1Issued = false;
            boolean reminder2Issued = false;
            for (int i = 0; i < seconds; i++) {
                // Print reminder 1 (15 seconds remaining)
                if (i == seconds - 15 && !reminder1Issued) {
                    System.out.println("Reminder 1: 15 seconds remaining");
                    reminder1Issued = true;  // Avoid printing this again
                }

                // Print reminder 2 (5 seconds remaining)
                if (i == seconds - 5 && !reminder2Issued) {
                    System.out.println("Reminder 2: 5 seconds remaining");
                    reminder2Issued = true;  // Avoid printing this again
                }

                try {
                    Thread.sleep(1000);  // Wait for one second before continuing
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Time's up!");
            Thread.currentThread().interrupt();
        });

        // Start the countdown thread
        countdownThread.start();

        // Allow the user to finish the speech early
        while (countdownThread.isAlive()) {
            String input = scanner.nextLine();
            if (input.equals("f")) {
                System.out.println("Speech finished");
                countdownThread.interrupt();  // Interrupt the countdown thread if speech finishes early
                break;
            }
        }
    }
    //Roll Call method
    static void rollCall() {
        System.out.println("Roll call");
        Scanner scanner = new Scanner(System.in);
        for (Delegate country : countryList) {
            System.out.println(country);
            System.out.print("Enter Voting status (0 = P, 1 = PnV): ");
            int tmp = scanner.nextInt();
            if (tmp == 1 || tmp == 0) {
                votingStatus.add(tmp);
            } else {
                votingStatus.add(0);
            }
        }

        for (int i = 0; i < countryList.size(); i++) {
            System.out.println(countryList.get(i) + ": " + (votingStatus.get(i) == 0 ? "Present" : "Present and Voting"));
        }
    }
    // Opening Speech Method
    static void openingSpeech() {
        Scanner in = new Scanner(System.in);
        // Start Opening speeches, iterate by topic
        for (String s : topicList) {
            //Print out topic
            System.out.println("Topic: " + s);
            // Iterate by delegate/country
            for (int j = 0; j < countryList.size(); j++) {
                System.out.println(countryList.get(j) + " making an opening speech");
                speechAndPOI(in, j, speechLength);
                System.out.println("Delegate of " + countryList.get(j) + " finished opening speech section");
            }
        }
    }
    // Extracted Method
    private static void speechAndPOI(Scanner in, int j, int speechLength) {
        speech(speechLength);
        int numPOIs;
        System.out.println("Speech from the delegate of " + countryList.get(j) + " finished.");
        System.out.println("Enter Number of POIs the delegate of" + countryList.get(j) + " would wish to open to:");
        numPOIs = in.nextInt();
        POISession(numPOIs, countryList.get(j));
    }
    // moderated Caucus method
    static void modCaucus() {
        Scanner in = new Scanner(System.in);
        String temp;
        System.out.println("Move on to moderated caucus? 'no' or 'yes'");
        temp = in.next();
        if (temp.equals("yes")) {
            System.out.println("Enter Speech Length");
            int len = in.nextInt();
            for (String s : topicList) {
                System.out.println("Topic: " + s);
                for (int j = 0; j < countryList.size(); j++) {
                    System.out.println(countryList.get(j) + " making a moderated caucus speech");
                    speechAndPOI(in, j, len);
                    System.out.println("Delegate of " + countryList.get(j) + " finished moderated caucus speech section");
                }
            }
        }
    }
    // un-moderated Caucus Method
    static void unmodCaucus() {
        Scanner in = new Scanner(System.in);
        String temp;
        System.out.println("Enter un=moderated caucus? 'no' or 'yes'");
        temp = in.next();
        if (temp.equals("yes")) {
            System.out.println("Enter time for un-moderated caucus");
            int len = in.nextInt();
            System.out.println("Press 'f' to exit");
            for (int i = 0; i < len; i+= 5) {
                if (in.next().charAt(0) == 'f') {
                    System.out.println("Are you sure to exit un-moderated caucus early? Time remaining: " + (len - i) +
                            "seconds. Press 'f' to confirm exit");
                    if (in.next().charAt(0) == 'f') {
                        System.out.println("Caucus finished early");
                        break;
                    }
                }
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
    // Initialize committee; includes
    // 1. Committee name
    // 2. Speech Length
    // 3. Topic List
    // 4. Country List
    // 5. Sort country List
    static void init() {
        Scanner in = new Scanner(System.in);
        System.out.println("Model UN Conference Starts");

        //Initialize committee
        String temp;
        System.out.println("Enter committee: ");
        committeeName = in.nextLine();
        System.out.println("Committee: " + committeeName);

        //Initialize speech length
        System.out.println("Enter speech length: ");
        speechLength = in.nextInt();
        in.nextLine();
        System.out.println("Speech length: " + speechLength);

        //Input topic list
        while (true) {
            System.out.println("Enter topic list ('exit' to exit): ");
            temp = in.nextLine();
            if (!temp.equals("exit")) {
                topicList.add(temp);
            } else break;
        }

        //Todo: sort topicList according to motions on the floor

        //Input country list
        while (true) {
            System.out.println("Enter country name ('exit' to exit)");
            temp = in.nextLine();
            if (!temp.equals("exit")) {
                countryList.add(new Delegate(temp));
                countryNameList.add(temp);
            } else break;
        }
        Collections.sort(countryList);

        rollCall();

    }

    //Form blocs
    //Potential bug
    static void formBlocs() {
        Scanner in = new Scanner(System.in);
        int numCountries = countryList.size();
        int delegatesInBloc = 0;
        int numBlocs = 0;
        boolean exit = false;

        // Loop until all countries have been added to a bloc
        while (delegatesInBloc < numCountries) {
            ArrayList<Delegate> bloc = new ArrayList<>();  // Temporary bloc for delegates
            Delegate temp;
            String tmp;

            System.out.println("Forming bloc " + (numBlocs + 1));

            // Iterate over each country in the bloc
            while (delegatesInBloc < numCountries) {
                // Handle invalid country input and append delegate to bloc
                do {
                    System.out.println("Enter countries joining bloc " + (numBlocs + 1) + ", or 'exit' to exit");
                    tmp = in.next();
                    if (tmp.equals("exit")) {
                        exit = true;
                        break;  // Exit the inner loop if the user chooses 'exit'
                    }

                    temp = new Delegate(tmp); // Create a new delegate for the country
                    System.out.println("Confirm country " + tmp + " joining bloc " + (numBlocs + 1) + "? 'yes'/'no'");
                    tmp = in.next();

                    if (tmp.equals("yes")) {
                        if (countryList.contains(temp)) {
                            bloc.add(temp);  // Add the delegate to the current bloc
                            delegatesInBloc++;
                        } else {
                            System.out.println("Country not found in the list. Please enter a valid country.");
                        }
                    }
                } while (!countryList.contains(temp) && !tmp.equals("exit"));

                // Exit outer loop if the user chooses to exit
                if (exit) {
                    break;
                }
            }

            // Add the current bloc to the list of blocs
            blocs.add(bloc);
            numBlocs++;

            // Print the countries in the current bloc
            System.out.println("Bloc " + numBlocs + " formed:");
            for (Delegate delegate : bloc) {
                System.out.println(delegate.getCountryName());
            }

            // Exit the main loop if the user chose to exit
            if (exit) {
                break;
            }
        }

        // Print the final formation of all blocs
        System.out.println("Bloc forming completed, with " + numBlocs + " blocs formed.");
        for (ArrayList<Delegate> bloc : blocs) {
            for (Delegate delegate : bloc) {
                System.out.print(delegate.getCountryName() + " ");
            }
            System.out.println();
        }

        in.close();
    }

    //Todo: finish Resolution Drafting method
    static void resolutionDrafting() {
        Scanner in = new Scanner(System.in);
        //First layer: topic
        //Second layer: bloc
        ArrayList<ArrayList<Resolution>> resolutions = new ArrayList<>();

        // Iterate over each topic
        for (int i = 0; i < topicList.size(); i++) {
            // Iterate over blocs and their resolutions
            for (int j = 0; j < blocs.size(); j++) {
                // Handle invalid country input: check if the inputted country is in the country list
                // Input Main Submitter
                String temp = "";
                Delegate tempMainSub = null;
                while (tempMainSub == null) {
                    System.out.println("Input Main Submitter (Country Name): ");
                    temp = in.next();
                    if (countryNameList.contains(temp)) {
                        tempMainSub = new Delegate(temp);  // Assuming a constructor that takes country name
                    } else {
                        System.out.println("Invalid country. Please input a valid country name.");
                    }
                }

                // Delegates and ArrayLists of Delegates
                ArrayList<Delegate> tempCoSubs = new ArrayList<>();
                ArrayList<Delegate> tempSAS = new ArrayList<>();

                // Input Co-Submitters
                while (true) {
                    System.out.println("Input Co-Submitters (Country Name or type 'exit' to finish): ");
                    temp = in.next();
                    if (temp.equals("exit")) {
                        break;
                    }
                    if (countryNameList.contains(temp)) {
                        tempCoSubs.add(new Delegate(temp));
                    } else {
                        System.out.println("Invalid country. Please input a valid country name.");
                    }
                }

                // Input Sponsors and Signatories
                while (true) {
                    System.out.println("Input Sponsors and Signatories (Country Name or type 'exit' to finish): ");
                    temp = in.next();
                    if (temp.equals("exit")) {
                        break;
                    }
                    if (countryNameList.contains(temp)) {
                        tempSAS.add(new Delegate(temp));
                    } else {
                        System.out.println("Invalid country. Please input a valid country name.");
                    }
                }

                // Add the resolution to the list
                resolutions.add(new ArrayList<>());
                resolutions.get(i).add(new Resolution(i, tempMainSub, tempCoSubs, tempSAS));

                // Todo: process each resolution, handle special case if committee is SC
                int numClauses;
                //Non-SC case
                if (!committeeName.equals("SC") && !committeeName.equals("UNSC")) {
                    System.out.println("Non-SC Committee: go through resolution by resolution");

                } else {
                    //SC Case
                    System.out.println("Committee: SC: go through clause by clause");
                    System.out.println("Enter number of clauses: ");
                    numClauses = in.nextInt();

                    for (int k = 0; k <numClauses; k++) {
                        // Add main submitter
                        while (true) {
                            System.out.println("Input Main Submitter of clause " + k + " , 'exit' to exit");
                            temp = in.next();
                            if (countryNameList.contains(temp)) {
                                resolutions.get(i).get(j).setMainSubmitter(new Delegate(temp));
                                break;
                            } else System.out.println("Enter valid country");
                        }

//                        //Add co-submitters
//                        while (true) {
//                            System.out.println("Input Co-Submitters of clause " + k + ", 'exit' to exit");
//                            temp = in.next();
//                            if (temp.equals("exit")) {
//                                break;
//                            }
//                            if (countryNameList.contains(temp)) {
//                                resolutions.get(i).get(j).addCoSubmitter(new Delegate(temp));
//                            } else {
//                                System.out.println("Enter valid country");
//                            }
//                        }
                    }
                }
            }
        }
        in.close();
    }

    static void resolutionDebate() {
        Scanner in = new Scanner(System.in);

        //Todo

        in.close();
    }

    public static void main(String[] args) {
        init();
        //--- Initialization complete ---
        for (int i = 0; i < countryList.size(); i++) {
            openingSpeech();
        }
        modCaucus();
        unmodCaucus();

        // finished un-moderated caucus, move on to reso drafting
        formBlocs();
        resolutionDrafting();
        resolutionDebate();
    }
}