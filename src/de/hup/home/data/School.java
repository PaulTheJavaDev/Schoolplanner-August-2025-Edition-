package de.hup.home.data;

//Schools will be used later on to determine who has which rights (Later Role implementation)
public enum School {
    WHS("Westbrook High School"),
    LA("Lincoln Academy"),
    CPS("Crestview Preparatory School"),
    SAGS("St. Alden’s Grammar School"),
    WCE("Willow Creek Elementary"),
    MSS("Maplewood Secondary School"),
    RCS("Ridgeview Charter School"),
    OHSE("Oak Hill School of Excellence"),
    SLA("Silver Lake Academy"),
    GVHS("Green Valley High School"),
    HMS("Hawthorne Middle School"),
    BTI("Brighton Technical Institute"),
    NC("Northgate College"),
    SRH("Summit Ridge High"),
    ECS("Evergreen Community School");

    private final String name;

    School(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}