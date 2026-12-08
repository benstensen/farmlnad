package dev.bsten.farmlnad.block;

public record GrowthSpeed(int minTicksPerGrow, int maxTicksPerGrow) {
    public GrowthSpeed {
        if (minTicksPerGrow < 1 || minTicksPerGrow > maxTicksPerGrow) {
            throw new IllegalArgumentException("Invalid growth speed: [" + minTicksPerGrow + ", " + maxTicksPerGrow + "]");
        }
    }

    public static final GrowthSpeed FARMLNAD         = new GrowthSpeed(200, 400); //  10-20 seconds
    public static final GrowthSpeed RICH_FARMLNAD    = new GrowthSpeed(120, 240); //  6-12  seconds
    public static final GrowthSpeed RICHER_FARMLNAD  = new GrowthSpeed(80, 160);  //  4-8   seconds
    public static final GrowthSpeed RICHEST_FARMLNAD = new GrowthSpeed(40, 80);   //  2-4   seconds
}
