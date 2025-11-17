import processing.core.PImage;

public interface Animated {
    double getAnimationPeriod();

    PImage getCurrentImage();

    void nextImage();
}
