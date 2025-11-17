import processing.core.PImage;

import java.util.List;

public class Stump extends Plant implements Animated {

    public static final String STUMP_KEY = "stump";
    public static final int STUMP_NUM_PROPERTIES = 0;


    public Stump(String id, Point position, List<PImage> images, double animationPeriod, int health) {
        //TODO: Remove Kind parameter
        super(id, position, images, animationPeriod, health);
    }

}
