public class ActivityAction implements BaseAction {

    private final BaseEntity entity;
    private final WorldModel world;
    private final ImageStore imageStore;

    public ActivityAction(BaseEntity entity, WorldModel world, ImageStore imageStore) {
        this.entity = entity;
        this.world = world;
        this.imageStore = imageStore;
    }

    @Override
    public void executeAction(EventScheduler scheduler) {
        if (entity instanceof Active a) {
            a.executeActivity(world, imageStore, scheduler);
        } else {
            throw new UnsupportedOperationException("Entity is not active: " + entity.getClass().getSimpleName());
        }
    }
}