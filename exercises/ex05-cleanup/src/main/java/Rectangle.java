/** Represents a rectangle defined by width and height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the given width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of this rectangle.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the dimensions of this rectangle by the given factor.
   *
   * @param factor the scale multiplier
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle has a strictly larger area than another rectangle.
   *
   * @param other the rectangle to compare against
   * @return {@code true} if this rectangle's area is greater than {@code other}'s area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}