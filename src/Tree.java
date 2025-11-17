import processing.core.PImage;

import java.util.List;

public class Tree extends Plant implements Active {


    public static final String TREE_KEY = "tree";
    public static final int TREE_ANIMATION_PERIOD_IDX = 0;
    public static final int TREE_ACTION_PERIOD_IDX = 1;
    public static final int TREE_HEALTH_IDX = 2;
    public static final int TREE_NUM_PROPERTIES = 3;
    public static final double TREE_ANIMATION_MAX = 0.600;
    public static final double TREE_ANIMATION_MIN = 0.050;
    public static final double TREE_ACTION_MAX = 1.400;
    public static final double TREE_ACTION_MIN = 1.000;
    public static final int TREE_HEALTH_MAX = 3;
    public static final int TREE_HEALTH_MIN = 1;


    private final double actionPeriod;



    // Standardized order: id, position, images, actionPeriod, animationPeriod, health
    public Tree(String id, Point position, List<PImage> images, double actionPeriod, double animationPeriod, int health) {
        super(id, position, images, animationPeriod, health);
        this.actionPeriod = actionPeriod;

    }


    @Override
    public double getActionPeriod() {
        return actionPeriod;
    }



    /**
     * Creates a new Tree.
     * @param id The new Tree's id.
     * @param position The Tree's x,y position in the World.
     * @param actionPeriod The time (seconds) taken for each activity (checking its health).
     * @param animationPeriod The time (seconds) taken for each animation.
     * @param health The Tree's starting health.
     * @param images Images to use for the Tree.
     * @return a new Tree instance.
     */
    public static Tree createTree(String id, Point position, double actionPeriod, double animationPeriod, int health, List<PImage> images) {
        return new Tree(id, position, images, actionPeriod, animationPeriod, health);
    }

    public boolean transformTree(WorldModel world, EventScheduler scheduler, ImageStore imageStore) {
        if (this.getHealth() <= 0) {
            Stump stump = new Stump(
                Stump.STUMP_KEY + "_" + this.getId(),
                this.getPosition(),
                imageStore.getImageList(Stump.STUMP_KEY),
                this.getAnimationPeriod(),
                this.getHealth()
            );

            world.removeEntity(scheduler, this);
            world.addEntity(stump);

            return true;
        }

        return false;
    }



    public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {
        if (!this.transformPlant(world, scheduler, imageStore)) {
            scheduler.scheduleEvent(this, new ActivityAction(this, world, imageStore), this.actionPeriod);
        }
    }




}

