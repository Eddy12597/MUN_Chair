public class Delegate implements Comparable<Delegate> {
    private String countryName;
    private int numPOIs;
    private int numAmendments;

    // Constructor: only country name
    public Delegate(String countryName) {
        this.countryName = countryName;
        this.numPOIs = 0;
        this.numAmendments = 0;
    }

    // Constructor: country name, number of POIs, and number of amendments
    public Delegate(String countryName, int numPOIs, int numAmendments) {
        this.countryName = countryName;
        this.numPOIs = numPOIs;
        this.numAmendments = numAmendments;
    }

    // Raise POIs and amendments
    public void raisePOI() {
        numPOIs++;
    }

    public void raiseAmendment() {
        numAmendments++;
    }

    // Getter and Setter methods
    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public int getNumPOIs() {
        return numPOIs;
    }

    public void setNumPOIs(int numPOIs) {
        if (numPOIs >= 0) {
            this.numPOIs = numPOIs;
        }
    }

    public int getNumAmendments() {
        return numAmendments;
    }

    public void setNumAmendments(int numAmendments) {
        if (numAmendments >= 0) {
            this.numAmendments = numAmendments;
        }
    }

    // Compare based on number of amendments (and country name for tie-breaking)
    @Override
    public int compareTo(Delegate o) {
        // First compare by number of amendments
        int amendmentComparison = Integer.compare(this.numAmendments, o.numAmendments);
        if (amendmentComparison != 0) {
            return amendmentComparison;
        }
        // Tie-breaking: compare by country name if amendments are equal
        return this.countryName.compareTo(o.getCountryName());
    }

    // toString method for readable output
    @Override
    public String toString() {
        return "Delegate of " + countryName + " has raised " + numPOIs + " points of information, " +
                numAmendments + " amendments";
    }
}