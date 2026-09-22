package edu.akdeniz.cse203.parking.antipatterns;

/** A display that only exists so ChattyLevel can hard-code a call to it. */
public final class ConcreteDisplay {

    private String lastShown;

    /** Returns the last thing shown, so a test can see it. */
    public String lastShown() {
        return lastShown;
    }

    /**
     * Shows a message on the sign.
     *
     * @param message what to display
     */
    public void show(String message) {
        lastShown = message;
    }
}
