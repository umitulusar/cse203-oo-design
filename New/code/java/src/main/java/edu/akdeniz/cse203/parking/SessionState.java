package edu.akdeniz.cse203.parking;

/**
 * One stage of a parking session's life.
 *
 * <p>Week 9, the State pattern. Each state answers the same two questions, and
 * each answers them differently. A state that cannot do something does not test
 * a flag - it simply does not offer that transition, and says so.
 *
 * <p>Sealed, because there are exactly three stages and nobody outside this file
 * should invent a fourth.
 */
public sealed interface SessionState {

    /**
     * Returns the name shown on the terminal and in logs.
     *
     * @return the state's name
     */
    String name();

    /**
     * Takes payment and returns the state that follows.
     *
     * @param amount what was paid
     * @return the next state
     * @throws IllegalStateException if payment is not possible now
     */
    SessionState pay(Money amount);

    /**
     * Opens the barrier and returns the state that follows.
     *
     * @return the next state
     * @throws IllegalStateException if exit is not possible now
     */
    SessionState exit();

    /** The vehicle is parked and nothing has been paid. */
    record Parked() implements SessionState {
        @Override
        public String name() {
            return "Parked";
        }

        @Override
        public SessionState pay(Money amount) {
            return new Paid(amount);
        }

        @Override
        public SessionState exit() {
            throw new IllegalStateException("Cannot exit from Parked: the stay has not been paid.");
        }
    }

    /**
     * Payment has been taken; the barrier has not opened yet.
     *
     * @param amount what the driver paid
     */
    record Paid(Money amount) implements SessionState {
        @Override
        public String name() {
            return "Paid";
        }

        @Override
        public SessionState pay(Money more) {
            throw new IllegalStateException("Cannot pay twice.");
        }

        @Override
        public SessionState exit() {
            return new Exited(amount);
        }
    }

    /**
     * The vehicle has left. Nothing further can happen.
     *
     * @param amountPaid what was paid before leaving
     */
    record Exited(Money amountPaid) implements SessionState {
        @Override
        public String name() {
            return "Exited";
        }

        @Override
        public SessionState pay(Money amount) {
            throw new IllegalStateException("Cannot pay: the vehicle has already left.");
        }

        @Override
        public SessionState exit() {
            throw new IllegalStateException("Cannot exit twice.");
        }
    }
}
