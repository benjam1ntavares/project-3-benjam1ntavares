import processing.core.PImage;

import java.util.List;

public class Obstacle extends AbstractEntity implements Animated {

    public static final String OBSTACLE_KEY = "obstacle";
    public static final int OBSTACLE_ANIMATION_PERIOD_IDX = 0;
    public static final int OBSTACLE_NUM_PROPERTIES = 1;

    private final double animationPeriod;


    // Standardized order: id, position, images
    public Obstacle(String id, Point position,double animationPeriod, List<PImage> images) {
        super(id, position, animationPeriod, images);
        this.animationPeriod = animationPeriod;
    }

    @Override
    public double getAnimationPeriod() {
        return animationPeriod;
    }
        /**
         * Creates a new Obstacle.
         *
         * @param id              The new Obstacle's id.
         * @param position        The Obstacle's x,y position in the World.
         * @param animationPeriod The time (seconds) taken for each animation.
         * @param images          Images to use for the Obstacle.
     * @return a new Obstacle instance.
     */
    public static Obstacle createObstacle (String id, Point position, double animationPeriod, List<PImage> images) {
        return new Obstacle(id, position, animationPeriod, images);
    }
}