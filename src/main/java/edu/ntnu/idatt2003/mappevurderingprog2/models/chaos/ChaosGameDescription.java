package edu.ntnu.idatt2003.mappevurderingprog2.models.chaos;

import edu.ntnu.idatt2003.mappevurderingprog2.models.Transform2D;
import edu.ntnu.idatt2003.mappevurderingprog2.models.Vector2D;
import java.util.List;

/**
 * The ChaosGameDescription class represents a description of a chaos game.
 * It contains a list of transforms, and the minimum and maximum coordinates of the game area.
 */
public class ChaosGameDescription {

  // The minimum of the x and y coordinates of the game area
  private Vector2D minCoords;

  // The maximum of the x and y coordinates of the game area
  private Vector2D maxCoords;

  // The list of transforms
  private List<Transform2D> transforms;

  /**
   * Constructs a ChaosGameDescription object with the given list of transforms
   * and the minimum and maximum coordinates.
   *
   * @param transforms the list of transforms
   * @param minCoords  the minimum of the x and y coordinates of the game area
   * @param maxCoords  the maximum of the x and y coordinates of the game area
   */
  public ChaosGameDescription(List<Transform2D> transforms, Vector2D minCoords, Vector2D maxCoords){
    this.minCoords = minCoords;
    this.maxCoords = maxCoords;
    this.transforms = transforms;
  }

  /**
   * Gets the list of transformations associated with the chaos game.
   *
   * @return the list of transforms
   */
  public List<Transform2D> getTransforms() {
    return transforms;
  }

  /**
   * Gets the minimum of the x and y coordinates of the game area.
   *
   * @return the minimum of the x and y coordinates
   */
  public Vector2D getMinCoords() {
    return minCoords;
  }

  /**
   * Gets the maximum of the x and y coordinates of the game area.
   *
   * @return the maximum of the x and y coordinates
   */
  public Vector2D getMaxCoords() {
    return maxCoords;
  }
}