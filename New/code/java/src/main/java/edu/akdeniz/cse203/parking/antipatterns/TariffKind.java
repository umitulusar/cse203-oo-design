package edu.akdeniz.cse203.parking.antipatterns;

/** Which tariff to apply. A tag, carried as data. */
public enum TariffKind {

    /** Charge for every started hour. */
    HOURLY,

    /** Charge hourly, capped per day. */
    DAILY_CAP,

    /** Charge nothing. */
    STAFF
}
