import java.util.*;
public class Clause {
    //Each Clause has a number of sub-clauses
    //For security council, each clause has a main-submitter
    private final ArrayList<Subclause> SubClauses;
    private String mainSubmitter;

    //Overload: with main-submitter
        //Overload: from ArrayList
    public Clause (ArrayList<Subclause> subClauses, String mainSubmitter) {
        SubClauses = subClauses;
        this.mainSubmitter = mainSubmitter;
    }

        //Overload: from Array
    public Clause (Subclause[] subClauses, String mainSubmitter) {
        SubClauses = new ArrayList<>();
        SubClauses.addAll(Arrays.asList(subClauses));
        this.mainSubmitter = mainSubmitter;
    }

        //Overload: from only number of Sub-Clauses
    public Clause(int numSubClauses, String mainSubmitter) {
        SubClauses = new ArrayList<>();
        if (numSubClauses >= 2) {
            for (int i = 1; i <= numSubClauses; i++) {
                SubClauses.add(new Subclause());
            }
        } else {
            SubClauses.add(new Subclause());
            SubClauses.add(new Subclause());
        }
        this.mainSubmitter = mainSubmitter;
    }

        //Overload: empty
    public Clause(String mainSubmitter) {
        SubClauses = new ArrayList<>();
        this.mainSubmitter = mainSubmitter;
    }

    //Overload: without main Submitter (Non-Security Council)
        //Overload: from ArrayList
    public Clause (ArrayList<Subclause> subClauses) {
        SubClauses = subClauses;
        mainSubmitter = null;
    }

        //Overload: from Array
    public Clause (Subclause[] subClauses) {
        SubClauses = new ArrayList<>();
        SubClauses.addAll(Arrays.asList(subClauses));
        mainSubmitter = null;
    }

        //Overload: from only number of Sub-Clauses
    public Clause(int numSubClauses) {
        SubClauses = new ArrayList<>();
        if (numSubClauses >= 2) {
            for (int i = 1; i <= numSubClauses; i++) {
                SubClauses.add(new Subclause());
            }
        } else {
            SubClauses.add(new Subclause());
            SubClauses.add(new Subclause());
        }
        mainSubmitter = null;
    }

        //Overload: empty
    public Clause() {
        SubClauses = new ArrayList<>();
        mainSubmitter = null;
    }

    //---------Methods---------

    //Add, Amend, and Strike methods
    public void Add(int idx, String submitter) {
        SubClauses.add(new Subclause());
        System.out.println("The Delegate of " + submitter + " adds sub-clause " + idx);
    }

    public void Amend(int idx, String submitter) {
        //'Amend' has no impact on the structure of the sub-sub-clauses
        System.out.println("The Delegate of " + submitter + " amends sub-clause " + idx);
    }

    public void Strike(int idx, String submitter) {
        SubClauses.remove(idx - 1);
        System.out.println("The Delegate of " + submitter + " strikes sub-clause " + idx);
    }

    //Getter and Setter method
    public int getNumSubClauses() {
        return SubClauses.size();
    }

    public String getMainSubmitter() {
        return mainSubmitter;
    }

    public Subclause getSubclause(int idx) {
        return SubClauses.get(idx - 1);
    }

    public void setMainSubmitter(String mainSubmitter) {
        this.mainSubmitter = mainSubmitter;
    }

    public ArrayList<Subclause> getSubClauses() {
        return SubClauses;
    }
}
