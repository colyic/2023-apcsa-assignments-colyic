public class Driver {
    public static void main(String[] args) {
        ClimbingClub hikerClub = new ClimbingClub();

        hikerClub.addClimb("Monadnock", 274);
        hikerClub.addClimb("Whiteface", 301);
        hikerClub.addClimb("Algonquin", 225);
        hikerClub.addClimb("Algonquin", 243);
        hikerClub.addClimb("Monadnock", 274);
        hikerClub.addClimb("Aoifjoiaf", 342);

        System.out.println(hikerClub);

        System.out.println(hikerClub.distinctPeakNames());
    }
}
