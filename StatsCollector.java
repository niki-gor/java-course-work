public abstract class StatsCollector {
    public abstract void printStats();

    private final String text;
    
    public StatsCollector(String text) {
        this.text = text;
    }
    
    protected String getText() {
        return text;
    }
}
