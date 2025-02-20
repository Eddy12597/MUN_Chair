import java.util.*;

public class Committee {
    private String committeeName;
    private ArrayList<Delegate> delegates;

    // Constructors
    public Committee(String committeeName) {
        this.committeeName = committeeName;
        this.delegates = new ArrayList<>(); // Initialize delegates
    }

    public Committee(String committeeName, ArrayList<Delegate> delegates) {
        this.committeeName = committeeName;
        this.delegates = delegates != null ? delegates : new ArrayList<>();
    }

    // Methods
    public void addDelegate(Delegate delegate) {
        delegates.add(delegate);
        // Optionally sort after all additions, or sort manually later
        Collections.sort(delegates);
    }

    public void removeDelegate(String countryName) {
        delegates.removeIf(delegate -> delegate.getCountryName().equals(countryName));
    }

    public boolean hasDelegate(String countryName) {
        return delegates.stream().anyMatch(delegate -> delegate.getCountryName().equals(countryName));
    }

    public Delegate getDelegate(String countryName) {
        return delegates.stream()
                .filter(delegate -> delegate.getCountryName().equals(countryName))
                .findFirst()
                .orElse(null);
    }

    // Getter and Setter methods
    public ArrayList<Delegate> getDelegates() {
        return delegates;
    }

    public void setDelegates(ArrayList<Delegate> delegates) {
        this.delegates = delegates;
    }

    public String getCommitteeName() {
        return committeeName;
    }

    public void setCommitteeName(String committeeName) {
        this.committeeName = committeeName;
    }

    // Sort delegates manually when needed
    public void sortDelegates() {
        Collections.sort(delegates);
    }

    // toString method for a readable representation
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Committee: " + committeeName + "\nDelegates:\n");
        for (Delegate delegate : delegates) {
            sb.append(delegate.getCountryName()).append("\n");
        }
        return sb.toString();
    }
}
