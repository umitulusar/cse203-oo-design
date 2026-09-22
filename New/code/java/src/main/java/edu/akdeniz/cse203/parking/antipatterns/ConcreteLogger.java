package edu.akdeniz.cse203.parking.antipatterns;

import java.util.ArrayList;
import java.util.List;

/** A logger that only exists so ChattyLevel can hard-code a call to it. */
public final class ConcreteLogger {

    private final List<String> lines = new ArrayList<>();

    /** Returns everything written so far. */
    public List<String> lines() {
        return List.copyOf(lines);
    }

    /**
     * Writes a line.
     *
     * @param line the line to record
     */
    public void write(String line) {
        lines.add(line);
    }
}
