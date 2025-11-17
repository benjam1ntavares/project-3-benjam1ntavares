import processing.core.PImage;

import java.util.List;

public abstract class Plant extends AbstractEntity implements HasHealth{

    private final double animationPeriod;
    private int health;


    public Plant(String id, Point position, List<PImage> images, double animationPeriod, int health) {
        super(id, position, animationPeriod, images);
        this.animationPeriod = animationPeriod;
        this.health = health;

    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public void setHealth(int health) {
        this.health = health;
    }

    // Java
    public boolean transformPlant(WorldModel world, EventScheduler scheduler, ImageStore imageStore) {
        if (this instanceof Tree t) {
            return t.transformTree(world, scheduler, imageStore);
        } else if (this instanceof Sapling s) {
            return s.transformSapling(world, scheduler, imageStore);
        } else {
            throw new UnsupportedOperationException(String.format("transformPlant not supported for %s", this));
        }
    }
}
