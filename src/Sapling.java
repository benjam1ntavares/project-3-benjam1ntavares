import processing.core.PImage;

import java.util.List;

public class Sapling extends Plant implements Active {

    public static final double SAPLING_ACTION_ANIMATION_PERIOD = 1.000;
    public static final int SAPLING_HEALTH_LIMIT = 5;
    public static final String SAPLING_KEY = "sapling";
    public static final int SAPLING_HEALTH_IDX = 0;
    public static final int SAPLING_NUM_PROPERTIES = 1;
    private final double actionPeriod;

    public Sapling(String id, Point position, List<PImage> images, double actionPeriod, double animationPeriod, int health) {
        super(id, position, images, animationPeriod, health);
        this.actionPeriod = actionPeriod;
    }

    @Override
    public double getActionPeriod() {
        return SAPLING_ACTION_ANIMATION_PERIOD;
    }
    public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {
        this.incrementHealth(); // increase health by 1
        if (!this.transformPlant(world, scheduler, imageStore)) {
            scheduler.scheduleEvent(this, new ActivityAction(this, world, imageStore), this.actionPeriod);
        }
    }

    public boolean transformSapling(WorldModel world, EventScheduler scheduler, ImageStore imageStore) {
        if (this.getHealth() <= 0) {
            Stump stump = new Stump(
                Stump.STUMP_KEY + "_" + this.getId(),
                this.getPosition(),
                this.getImages(),
                this.getAnimationPeriod(),
                this.getHealth()
            );

            world.removeEntity(scheduler, this);
            world.addEntity(stump);

            return true;
        } else if (this.getHealth()>= Sapling.SAPLING_HEALTH_LIMIT) {
            Tree tree = new Tree(
                Tree.TREE_KEY + "_" + this.getId(),
                this.getPosition(),
                imageStore.getImageList(Tree.TREE_KEY),
                Functions.getNumFromRange(Tree.TREE_ACTION_MAX, Tree.TREE_ACTION_MIN),
                Functions.getNumFromRange(Tree.TREE_ANIMATION_MAX, Tree.TREE_ANIMATION_MIN),
                Functions.getIntFromRange(Tree.TREE_HEALTH_MAX, Tree.TREE_HEALTH_MIN)
            );

            world.removeEntity(scheduler, this);
            world.addEntity(tree);
            tree.scheduleActions(scheduler, world, imageStore);

            return true;
        }

        return false;
    }


}
