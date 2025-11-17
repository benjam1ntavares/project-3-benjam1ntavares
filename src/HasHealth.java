public interface HasHealth {
    int getHealth();
    void setHealth(int health);
    default void decrementHealth() {
        setHealth(getHealth() - 1);
    }
    default void incrementHealth() {
        setHealth(getHealth() + 1);
    }
}
