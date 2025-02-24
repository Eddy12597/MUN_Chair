import java.util.*;

public class Resolution implements Comparable<Resolution> {
    private Scanner in = new Scanner(System.in);
    //Declare variables: Each resolution has clauses, a main sub, co subs, signatories and sponsors, and a topic
    private final ArrayList<Clause> Clauses;
    private Delegate mainSubmitter;
    private ArrayList<Delegate> coSubmitters;
    private ArrayList<Delegate> sponsorsAndSignatories;
    private final ArrayList<Delegate> totalMembers;
    private int topic;

    @Override
    public int compareTo(Resolution o) {
        return mainSubmitter.getCountryName().compareTo(o.mainSubmitter.getCountryName());
    }

    //Constructors
    //Overload: from ArrayList
    public Resolution(int topic, ArrayList<Clause> clauses, Delegate mainSubmitter, ArrayList<Delegate> coSubmitters, ArrayList<Delegate> sponsorsAndSignatories) {
        this.Clauses = clauses;
        this.mainSubmitter = mainSubmitter;
        this.coSubmitters = coSubmitters;
        this.sponsorsAndSignatories = sponsorsAndSignatories;
        totalMembers = new ArrayList<>();
        totalMembers.add(mainSubmitter);
        totalMembers.addAll(coSubmitters);
        this.topic = topic;
    }

    //Overload: from Array
    public Resolution(int topic, Clause[] clauses, Delegate mainSubmitter, ArrayList<Delegate> coSubmitters, ArrayList<Delegate> sponsorsAndSignatories) {
        Clauses = new ArrayList<>();
        this.Clauses.addAll(Arrays.asList(clauses));
        this.mainSubmitter = mainSubmitter;
        this.coSubmitters = coSubmitters;
        this.sponsorsAndSignatories = sponsorsAndSignatories;
        totalMembers = new ArrayList<>();
        totalMembers.add(mainSubmitter);
        totalMembers.addAll(coSubmitters);
        this.topic = topic;
    }

    //Overload: from only number of Clauses
    public Resolution(int topic, int numClauses, Delegate mainSubmitter, ArrayList<Delegate> coSubmitters, ArrayList<Delegate> sponsorsAndSignatories) {
        Clauses = new ArrayList<>();
        for (int i = 1; i <= numClauses; i++) {
            if (Main.committeeName.equals("UNSC") || Main.committeeName.equals("SC")) {
                System.out.println("Enter main submitter for clause " + i);
                String temp = in.nextLine();
                Delegate delegate = new Delegate(temp);
                Clauses.add(new Clause(delegate));
            } else {
                Clauses.add(new Clause());
            }
        }
        this.mainSubmitter = mainSubmitter;
        this.coSubmitters = coSubmitters;
        totalMembers = new ArrayList<>();
        totalMembers.add(mainSubmitter);
        totalMembers.addAll(coSubmitters);
        this.topic = topic;
        this.sponsorsAndSignatories = sponsorsAndSignatories;
    }

    //Overload: empty
    public Resolution(int topic, Delegate mainSubmitter, ArrayList<Delegate> coSubmitters, ArrayList<Delegate> sponsorsAndSignatories) {
        Clauses = new ArrayList<>();
        this.mainSubmitter = mainSubmitter;
        this.coSubmitters = coSubmitters;
        this.sponsorsAndSignatories = sponsorsAndSignatories;
        totalMembers = new ArrayList<>();
        totalMembers.add(mainSubmitter);
        totalMembers.addAll(coSubmitters);
        this.topic = topic;
    }

    //---------Methods---------

    //Add, Amend, and Strike methods
    public void Add(int idx, int subIdx, int subSubIdx, String submitter) {
        if (Main.committeeName.equals("SC") || Main.committeeName.equals("UNSC") || Main.committeeName.equals("SecurityCouncil")) {
            if (idx > 0 && subSubIdx > 0 && subIdx > 0) {
                System.out.println("The Delegate of " + submitter + " adds clause " + idx);
                System.out.println("The Delegate of " + submitter + " adds sub-clause " + subIdx);
                System.out.println("The Delegate of " + submitter + " adds sub-sub-clause " + subSubIdx);
                // Create and add the sub-sub-clause to the specified clause
                Clause clause = Clauses.get(idx - 1);  // Get the specified clause (1-based index)
                Subclause subclause = clause.getSubClauses().get(subIdx - 1);  // Get the sub-clause
                subclause.Add(subSubIdx, submitter);  // Add the sub-sub-clause to the sub-clause
            } else if (idx > 0 && subIdx > 0) {
                System.out.println("The Delegate of " + submitter + " adds clause " + idx);
                System.out.println("The Delegate of " + submitter + " adds sub-clause " + subIdx);
                Clause clause = Clauses.get(idx - 1);  // Get the specified clause
                clause.getSubClauses().get(subIdx - 1).Add(subIdx, submitter);  // Add the sub-clause to the clause
            } else if (idx > 0) {
                System.out.println("The Delegate of " + submitter + " adds clause " + idx);
                Clauses.get(idx - 1).Add(idx, submitter);  // Add the clause
            } else {
                System.out.println("Invalid Index");
            }
        } else {
            Clauses.add(new Clause());
            System.out.println("The Delegate of " + submitter + " adds clause " + idx);
        }
    }

    public void Amend(int idx, int subIdx, int subSubIdx, String submitter) {
        if (idx > 0 && subSubIdx > 0 && subIdx > 0) {
            System.out.println("The Delegate of " + submitter + " amends clause " + idx);
            System.out.println("The Delegate of " + submitter + " amends sub-clause " + subIdx);
            System.out.println("The Delegate of " + submitter + " amends sub-sub-clause " + subSubIdx);
            Clause clause = Clauses.get(idx - 1);  // Get the clause
            Subclause subclause = clause.getSubClauses().get(subIdx - 1);  // Get the sub-clause
            subclause.Amend(subSubIdx, submitter);  // Amend the sub-sub-clause
        } else if (idx > 0 && subIdx > 0) {
            System.out.println("The Delegate of " + submitter + " amends clause " + idx);
            System.out.println("The Delegate of " + submitter + " amends sub-clause " + subIdx);
            Clause clause = Clauses.get(idx - 1);  // Get the clause
            clause.getSubClauses().get(subIdx - 1).Amend(subIdx, submitter);  // Amend the sub-clause
        } else if (idx > 0) {
            System.out.println("The Delegate of " + submitter + " amends clause " + idx);
            Clauses.get(idx - 1).Amend(idx, submitter);  // Amend the clause
        } else {
            System.out.println("Invalid Index");
        }
    }

    public void Strike(int idx, int subIdx, int subSubIdx, String submitter) {
        if (subSubIdx > 0 && subIdx > 0 && idx > 0) {
            System.out.println("The Delegate of " + submitter + " strikes clause " + idx);
            System.out.println("The Delegate of " + submitter + " strikes sub-clause " + subIdx);
            System.out.println("The Delegate of " + submitter + " strikes sub-sub-clause " + subSubIdx);
            Clause clause = Clauses.get(idx - 1);  // Get the clause
            Subclause subclause = clause.getSubClauses().get(subIdx - 1);  // Get the sub-clause
            subclause.Strike(subSubIdx, submitter);  // Strike the sub-sub-clause
        } else if (subIdx > 0 && idx > 0) {
            System.out.println("The Delegate of " + submitter + " strikes clause " + idx);
            System.out.println("The Delegate of " + submitter + " strikes sub-clause " + subIdx);
            Clause clause = Clauses.get(idx - 1);  // Get the clause
            clause.getSubClauses().get(subIdx - 1).Strike(subIdx, submitter);  // Strike the sub-clause
        } else if (idx > 0) {
            System.out.println("The Delegate of " + submitter + " strikes clause " + idx);
            Clauses.remove(idx - 1);  // Remove the clause
        } else {
            System.out.println("Invalid Index");
        }
    }

    //Getter and Setter Methods
    public int getNumClauses() {
        return Clauses.size();
    }

    public Delegate getMainSubmitter() {
        return mainSubmitter;
    }

    public ArrayList<Delegate> getCoSubmitters() {
        return coSubmitters;
    }

    public ArrayList<Delegate> getTotalMembers() {
        return totalMembers;
    }

    public ArrayList<Delegate> getSponsorsAndSignatories() {
        return sponsorsAndSignatories;
    }

    public int getTopic() {
        return topic;
    }

    public void setMainSubmitter(Delegate mainSubmitter) {
        totalMembers.remove(mainSubmitter);
        this.mainSubmitter = mainSubmitter;
        totalMembers.add(mainSubmitter);
    }

    public void setCoSubmitters(ArrayList<Delegate> coSubmitters) {
        totalMembers.removeAll(coSubmitters);
        this.coSubmitters = coSubmitters;
        totalMembers.addAll(coSubmitters);
    }

    public void setSponsorsAndSignatories(ArrayList<Delegate> sponsorsAndSignatories) {
        this.sponsorsAndSignatories = sponsorsAndSignatories;
    }

    public void setTopic(int topic) {
        this.topic = topic;
    }

    public void addCoSubmitter(Delegate coSubmitter){
        coSubmitters.add(coSubmitter);
    }

    //toString
    public String toString(){
        String top = "Resolution\nTopic: " + topic + "\nMain-Submitter: " + mainSubmitter + "\nCo-Submitters: " + coSubmitters
                + "\nSponsors And Signatories: " + sponsorsAndSignatories;
        StringBuilder content = new StringBuilder();
        for (Clause clause : this.Clauses) {
            content.append("\t").append(clause.toString()).append("\n");
        }
        return top + "\n" + content;
    }
}
