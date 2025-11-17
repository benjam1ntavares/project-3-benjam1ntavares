import java.util.*;

import processing.core.PImage;

/**
 * An entity that exists in the world. See EntityKind for the
 * different kinds of entities that exist.
 */
public class Entity {
    /*
        Static variables: These do not need to made private. But you should move them to new classes if appropriate.

        Variables whose names end in "IDX" are indices, i.e., positions. For example, DUDE_NUM_PROPERTIES indicates
        that Dudes have 3 properties (in addition to their id, x position, y position). The DUDE_ACTION_PERIOD_IDX (0)
        indicates that the Dude's action period is its first property, DUDE_ANIMATION_PERIOD_IDX (1) indicates that
        the Dude's animation period is its second property, and so on.
     */

    // The Sapling's action and animation periods have to be in sync since it grows and gains health at same time.
    ;;

}
//    // Instance variables
//    private final EntityKind kind;
//    private final String id;
//    private Point position;
//    private final List<PImage> images;
//    private int imageIndex;
//    private final int resourceLimit;
//    private int resourceCount;
//    private final double actionPeriod;
//    private final double animationPeriod;
//    private int health;
//    private final int healthLimit;

    /**
     * Creates a new Entity.
     *
     * @param kind            The kind of entity being created.
     * @param id              The id of the new entity.
     * @param position        The position (x,y coordinate) of this new entity.
     * @param images          The image list associated with this entity.
     * @param resourceLimit   The resourceLimit for this entity. Not all entities need this.
     * @param resourceCount   The resourceCount for this entity. Not all entities need this.
     * @param actionPeriod    The actionPeriod for this entity (i.e., how long it takes to perform each activity action).
     *                        Not all entities need this.
     * @param animationPeriod The animationPeriod (i.e., how long it takes to perform one animation).
     *                        Not all entities need this.
     * @param health          The entity's starting health. Not all entities need this.
     * @param healthLimit     The entity's upper health limit. Not all entities need this.
     */
//    public Entity(EntityKind kind, String id, Point position, List<PImage> images, int resourceLimit,
//                  int resourceCount, double actionPeriod, double animationPeriod, int health, int healthLimit) {
//        this.kind = kind;
//        this.id = id;
//        this.position = position;
//        this.images = images;
//        this.imageIndex = 0;
//        this.resourceLimit = resourceLimit;
//        this.resourceCount = resourceCount;
//        this.actionPeriod = actionPeriod;
//        this.animationPeriod = animationPeriod;
//        this.health = health;
//        this.healthLimit = healthLimit;
//    }
//
//
//    public EntityKind getKind() {
//        return this.kind;
//    }
//
//    public String getId() {
//        return id;
//    }
//
//    public Point getPosition() {
//        return position;
//    }
//
//    public void setPosition(Point position) {
//        this.position = position;
//    }
//
//    public int getHealth() {
//        return health;
//    }
//
//    public PImage getCurrentImage() {
//        return this.images.get(this.imageIndex % this.images.size());
//    }
//
//
//    public void nextImage() {
//        this.imageIndex = this.imageIndex + 1;
//    }
//
//
//    public void scheduleActions(EventScheduler scheduler, WorldModel world, ImageStore imageStore) {
//        // Delegate by capability instead of kind-switch.
//        if (this instanceof Animated a) {
//            scheduler.scheduleEvent(this, Action.createAnimationAction(this, 0), a.getAnimationPeriod());
//        }
//        if (this instanceof Active act) {
//            scheduler.scheduleEvent(this, Action.createActivityAction(this, world, imageStore), act.getActionPeriod());
//        }
//        // If neither, no scheduled actions.
//    }
//
//
//
//    /**
//     * Helper method for testing. Preserve this functionality while refactoring.
//     */
//    public String log() {
//        return this.id.isEmpty() ? null :
//                String.format("%s %d %d %d", this.id, this.position.x, this.position.y, this.imageIndex);
//    }
//}
//









//Attic

//
//            public void scheduleActions(EventScheduler scheduler, WorldModel world, ImageStore imageStore) {
//                switch (this.kind) {
//            case DUDE_FULL:
//                scheduler.scheduleEvent(this, Action.createActivityAction(this, world, imageStore), this.actionPeriod);
//                scheduler.scheduleEvent(this, Action.createAnimationAction(this, 0), getAnimationPeriod());
//                break;
//
//            case DUDE_NOT_FULL:
//                scheduler.scheduleEvent(this, Action.createActivityAction(this, world, imageStore), this.actionPeriod);
//                scheduler.scheduleEvent(this, Action.createAnimationAction(this, 0), getAnimationPeriod());
//                break;
//
//            case OBSTACLE:
//                scheduler.scheduleEvent(this, Action.createAnimationAction(this, 0), getAnimationPeriod());
//                break;
//
//            case FAIRY:
//                scheduler.scheduleEvent(this, Action.createActivityAction(this, world, imageStore), this.actionPeriod);
//                scheduler.scheduleEvent(this, Action.createAnimationAction(this, 0), getAnimationPeriod());
//                break;
//
//            case SAPLING:
//                scheduler.scheduleEvent(this, Action.createActivityAction(this, world, imageStore), this.actionPeriod);
//                scheduler.scheduleEvent(this, Action.createAnimationAction(this, 0), getAnimationPeriod());
//                break;
//
//            case TREE:
//                scheduler.scheduleEvent(this, Action.createActivityAction(this, world, imageStore), this.actionPeriod);
//                scheduler.scheduleEvent(this, Action.createAnimationAction(this, 0), getAnimationPeriod());
//                break;
//
//            default:
//        }
//    }



//
//    /**
//     * Creates a new Stump.
//     *
//     * @param id       The new Stump's id.
//     * @param position The Stump's x,y position in the world.
//     * @param images   Images to use for the Stump.
//     * @return a new Entity whose type is Stump.
//     */
//    public static Entity createStump(String id, Point position, List<PImage> images) {
//        return new Entity(EntityKind.STUMP, id, position, images, 0, 0, 0, 0, 0, 0);
//    }
//
//    /**
//     * Creates a new Sapling.
//     *
//     * @param id       The new Sapling's id.
//     * @param position The Sapling's x,y position in the World.
//     * @param images   Images to use for the Sapling.
//     * @param health   The Sapling's starting health.
//     *                 Note that the Sapling also has an upper health limit, after which it will turn into a tree.
//     *                 Like the Tree, the Sapling also has an action and animation period, but those are not parameters
//     *                 since they need to be kept in sync with each other. The Sapling's activity is to grow.
//     * @return a new Entity whose type is Sapling.
//     */
//    public static Entity createSapling(String id, Point position, List<PImage> images, int health) {
//        return new Entity(EntityKind.SAPLING, id, position, images, 0, 0, Sapling.SAPLING_ACTION_ANIMATION_PERIOD, Sapling.SAPLING_ACTION_ANIMATION_PERIOD, 0, Sapling.SAPLING_HEALTH_LIMIT);
//    }
//
//    /**
//     * Creates a new Fairy.
//     *
//     * @param id              The Fairy's id
//     * @param position        The Fairy's x,y location in the World.
//     * @param actionPeriod    The time (seconds) taken for each activity (turning a Stump into a Sapling).
//     * @param animationPeriod The time (seconds) taken for each animation.
//     * @param images          Images to use for the Fairy.
//     * @return a new Entity whose type is Fairy.
//     */
//    public static Entity createFairy(String id, Point position, double actionPeriod, double animationPeriod, List<PImage> images) {
//        return new Entity(EntityKind.FAIRY, id, position, images, 0, 0, actionPeriod, animationPeriod, 0, 0);
//    }
//
//    /**
//     * Creates a new DudeNotFull.
//     *
//     * @param id              The Dude's id.
//     * @param position        The Dude's x,y position in the World.
//     * @param actionPeriod    The time (seconds) taken for each activity (finding and chopping down a tree or sapling.)
//     * @param animationPeriod The time (seconds) taken for each animation.
//     * @param resourceLimit   The amount of wood this Dude can carry before becoming a DudeFull.
//     * @param images          Images to use for the Dude.
//     * @return a new Entity whose type is DudeNotFull.
//     */
//    public static Entity createDudeNotFull(String id, Point position, double actionPeriod, double animationPeriod, int resourceLimit, List<PImage> images) {
//        return new Entity(EntityKind.DUDE_NOT_FULL, id, position, images, resourceLimit, 0, actionPeriod, animationPeriod, 0, 0);
//    }
//
//    /**
//     * Creates a new DudeFUll
//     *
//     * @param id              The Dude's id.
//     *                        If a DudeNotFull turns into a DudeFull, it will still have the same id.
//     * @param position        The Dude's x,y position in the World.
//     * @param actionPeriod    The time (seconds) taken for each activity (going to the House and turning into a DudeNotFull).
//     * @param animationPeriod The time (seconds) taken for each animation.
//     * @param resourceLimit   The amount of wood this Dude can carry.
//     * @param images          Images to use for the Dude.
//     * @return a new Entity whose type is DudeFull.
//     */
//    public static Entity createDudeFull(String id, Point position, double actionPeriod, double animationPeriod, int resourceLimit, List<PImage> images) {
//        return new Entity(EntityKind.DUDE_FULL, id, position, images, resourceLimit, 0, actionPeriod, animationPeriod, 0, 0);
//    }
//}
//
