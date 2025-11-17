public interface BaseEntity {
    String getId();
    Point getPosition();
    void setPosition(Point position);

    void scheduleActions(EventScheduler scheduler, WorldModel world, ImageStore imageStore);

    String log();
}
