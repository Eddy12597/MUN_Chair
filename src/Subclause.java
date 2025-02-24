import java.util.*;

public class Subclause {
    //Each Sub-clause has a number of sub-sub-clauses
    private ArrayList<Integer> SubSubClauses;

    public Subclause (int numSubSubClauses){
         SubSubClauses = new ArrayList<>();
        if (numSubSubClauses >= 2) {
            for (int i = 1; i <= numSubSubClauses; i++) {
                SubSubClauses.add(i);
            }
        } else { //Handles Invalid number of Sub Sub clauses
            SubSubClauses.add(1);
            SubSubClauses.add(2);
        }
    }

    public Subclause () {
        SubSubClauses = new ArrayList<>();
    }

    //---------Methods---------

    //Add, Amend, and Strike methods
    public void Add(int idx, String submitter) {
        SubSubClauses.add(idx);
        System.out.println("The Delegate of " + submitter + " adds sub-sub-clause " + idx);
    }

    public void Amend(int idx, String submitter) {
        //'Amend' has no impact on the structure of the sub-sub-clauses
        System.out.println("The Delegate of " + submitter + " amends sub-sub-clause " + idx);
    }

    public void Strike(int idx, String submitter) {
        SubSubClauses.remove(idx);
        System.out.println("The Delegate of " + submitter + " strikes sub-sub-clause " + idx);
    }

    //Getter method
    public int getNumSubSubClauses() {
        return SubSubClauses.size();
    }

    public String toString() {
        StringBuilder content = new StringBuilder();
        for (int i = 0; i < SubSubClauses.size(); i++) {
            content.append("\t\t\t").append(Main.intToRoman(i)).append("\n");
        }
        return content.toString();
    }
}
