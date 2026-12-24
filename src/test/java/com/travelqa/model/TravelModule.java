package com.travelqa.model;

public enum TravelModule {
    FLIGHTS("Flights", true, true),
    HOTELS("Hotels", false, true),
    VILLAS("Villas & Homestays", false, true),
    TRAINS("Trains", true, false),
    BUSES("Buses", true, false),
    CABS("Cabs", true, false),
    HOLIDAYS("Holiday Packages", false, true),
    ACTIVITIES("Tours & Attractions", false, false),
    VISA("Visa", false, false),
    FOREX("Forex", false, false),
    INSURANCE("Travel Insurance", false, true);

    private final String label;
    private final boolean route;
    private final boolean returnDate;

    TravelModule(String label, boolean route, boolean returnDate) {
        this.label = label;
        this.route = route;
        this.returnDate = returnDate;
    }

    public String label() { return label; }
    public boolean route() { return route; }
    public boolean returnDate() { return returnDate; }
}
