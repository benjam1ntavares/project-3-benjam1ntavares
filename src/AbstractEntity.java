import processing.core.PImage;

import java.util.List;

public class AbstractEntity implements BaseEntity, Animated {
    private final String id;
    private Point position;
    private final List<PImage> images;
    private int imageIndex;
    private final double animationPeriod;

    public AbstractEntity(String id, Point position, double animationPeriod, List<PImage> images) {
        this.id = id;
        this.position = position;

        this.images = images;
        this.animationPeriod = animationPeriod;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public Point getPosition() {
        return position;
    }

    @Override
    public void setPosition(Point position) {
        this.position = position;
    }



    public List<PImage> getImages() {
        return images;
    }

    @Override
    public void nextImage() {
        // Accumulate total animation steps for testing; wrap only when fetching the frame
        imageIndex = imageIndex + 1;
    }

    @Override
    public PImage getCurrentImage() {
        return getImages().get(imageIndex % getImages().size());
    }

    @Override
    public double getAnimationPeriod() {
        return animationPeriod;
    }

    @Override
    public String log() {
        return this.getId().isEmpty() ? null
            : String.format("%s %d %d %d",
                this.getId(),
                this.getPosition().x,
                this.getPosition().y,
                this.imageIndex);
    }

    @Override
    public void scheduleActions(EventScheduler scheduler, WorldModel world, ImageStore imageStore) {
        if (this instanceof Animated a && a.getAnimationPeriod() > 0) {
            scheduler.scheduleEvent(this, new AnimationAction(this,0), a.getAnimationPeriod());
        }
        if (this instanceof Active act) {
            scheduler.scheduleEvent(this, new ActivityAction(this, world, imageStore), act.getActionPeriod());
        }
    }


}
