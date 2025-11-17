import processing.core.PImage;
import java.util.List;

public abstract class Dude extends AbstractEntity implements Animated, Active {

    public static final String DUDE_KEY = "dude";
    public static final int DUDE_ACTION_PERIOD_IDX = 0;
    public static final int DUDE_ANIMATION_PERIOD_IDX = 1;
    public static final int DUDE_RESOURCE_LIMIT_IDX = 2;
    public static final int DUDE_NUM_PROPERTIES = 3;

    private final double actionPeriod;
    private final double animationPeriod;
    private final int resourceLimit;
    private int resourceCount;

    // Standardized order: id, position, images, actionPeriod, animationPeriod, resourceLimit, resourceCount
    protected Dude(String id, Point position, List<PImage> images, double actionPeriod, double animationPeriod, int resourceLimit, int resourceCount) {
        super(id, position, animationPeriod, images);
        this.actionPeriod = actionPeriod;
        this.animationPeriod = animationPeriod;
        this.resourceLimit = resourceLimit;
        this.resourceCount = resourceCount;
    }

    // ... existing code ...
    // Provide Animated + Active requirements as needed in your design

    @Override
    public double getAnimationPeriod() {
        return this.animationPeriod;
    }

    @Override
    public double getActionPeriod() {
        return this.actionPeriod;
    }

    public int getResourceLimit() {
        return this.resourceLimit;
    }
    public int getResourceCount() {
        return this.resourceCount;
    }

    public void setResourceCount(int resourceCount) {
        this.resourceCount = resourceCount;
    }

    public void incrementResourceCount() {
        this.resourceCount++;
    }

    public Point nextPositionDude(WorldModel world, Point destPos) {
        int horiz = Integer.signum(destPos.x - this.getPosition().x);
        Point newPos = new Point(this.getPosition().x + horiz, this.getPosition().y);

        if (horiz == 0 || (world.isOccupied(newPos) && !(world.getOccupancyCell(newPos) instanceof Stump))) {
            int vert = Integer.signum(destPos.y - this.getPosition().y);
            newPos = new Point(this.getPosition().x, this.getPosition().y + vert);

            if (vert == 0 || (world.isOccupied(newPos) && !(world.getOccupancyCell(newPos) instanceof Stump))) {
                newPos = this.getPosition();
            }
        }

        return newPos;
    }
    public boolean moveToFull(WorldModel world, BaseEntity target, EventScheduler scheduler) {
        if (this.getPosition().adjacent(target.getPosition())) {
            return true;
        } else {
            Point nextPos = this.nextPositionDude(world, target.getPosition());

            if (!this.getPosition().equals(nextPos)) {
                world.moveEntity(scheduler, this, nextPos);
            }
            return false;
        }
    }

    public boolean moveToNotFull(WorldModel world, BaseEntity target, EventScheduler scheduler) {
        if (this.getPosition().adjacent(target.getPosition())) {
            this.incrementResourceCount();
            if (target instanceof HasHealth)            // check if health can be decemented
                ((HasHealth) target).decrementHealth(); // if the target has health, decrement it
            return true;
        } else {
            Point nextPos = this.nextPositionDude(world, target.getPosition());

            if (!this.getPosition().equals(nextPos)) {
                world.moveEntity(scheduler, this, nextPos);
            }
            return false;
        }
    }





}