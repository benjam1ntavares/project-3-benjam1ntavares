public class AnimationAction implements BaseAction {

    private final BaseEntity entity;
    private final int repeatCount;

    public AnimationAction(BaseEntity entity, int repeatCount) {
        this.entity = entity;
        this.repeatCount = repeatCount;
    }

    @Override
    public void executeAction(EventScheduler scheduler) {
        if (!(this.entity instanceof Animated a)) {
            throw new UnsupportedOperationException("Entity is not animated: " + entity.getClass().getSimpleName());
        }

        a.nextImage();

        if (this.repeatCount != 1) {
            scheduler.scheduleEvent(
                this.entity,
                new AnimationAction(this.entity, Math.max(this.repeatCount - 1, 0)),
                a.getAnimationPeriod()
            );
        }
    }
}
