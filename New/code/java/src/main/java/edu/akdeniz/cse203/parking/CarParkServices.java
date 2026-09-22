package edu.akdeniz.cse203.parking;

/**
 * The wired-up parts of a running car park.
 *
 * @param sessions tracks who is parked
 * @param tariffs  what the car park charges today
 * @param terminal the machine drivers pay at
 */
public record CarParkServices(SessionRegistry sessions, TariffBook tariffs, ExitTerminal terminal) {
}
