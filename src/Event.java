/**
 * An event is made up of an BaseEntity that is taking an
 * action at a specified time.
 */
public final class Event {
    private final BaseAction action;
    private final double time;
    private final BaseEntity entity;

    public Event(BaseAction action, double time, BaseEntity entity) {
        this.action = action;
        this.time = time;
        this.entity = entity;
    }

    public BaseAction getAction() {
        return action;
    }

    public double getTime() {
        return time;
    }

    public BaseEntity getEntity() {
        return entity;
    }
}
