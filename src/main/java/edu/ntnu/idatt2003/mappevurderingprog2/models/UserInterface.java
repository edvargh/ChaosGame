package edu.ntnu.idatt2003.mappevurderingprog2.models;

import edu.ntnu.idatt2003.mappevurderingprog2.models.chaos.ChaosGame;
import edu.ntnu.idatt2003.mappevurderingprog2.models.chaos.ChaosGameDescription;
import edu.ntnu.idatt2003.mappevurderingprog2.models.chaos.ChaosGameFileHandler;
import java.util.Scanner;

public class UserInterface {
  private ChaosGameDescription description;
  private ChaosGame game;
  private final ChaosGameFileHandler fileHandler = new ChaosGameFileHandler();
  private final Scanner scanner = new Scanner(System.in);
  public void start() {
    System.out.println("CLI Application for Chaos Game");
    while (true) {
      System.out.println("\n1. Read description from file");
      System.out.println("2. Write description to file");
      System.out.println("3. Run a number of iterations");
      System.out.println("4. Print ASCII fractal to console");
      System.out.println("5. Exit");
      System.out.print("Enter choice: ");
      int choice = scanner.nextInt();
      scanner.nextLine();

      switch (choice) {
        case 1:
          readDescriptionFromFile();
          break;
        case 2:
          writeDescriptionToFile();
          break;
        case 3:
          runIterations();
          break;
        case 4:
          printFractal();
          break;
        case 5:
          System.out.println("Exiting...");
          return;
        default:
          System.out.println("Invalid choice. Please try again.");
      }
    }
  }

  private void readDescriptionFromFile() {
    System.out.print("Enter the name of the text file (e.g., JuliaTransformation.txt): ");
    String fileName = scanner.nextLine();
    String filePath = "src/main/resources/transformations/" + fileName;

    try {
      description = fileHandler.readTransformationsFromFile(filePath);
      System.out.println("Description read successfully from: " + filePath);
    } catch (Exception e) {
      System.out.println("Error reading file: " + e.getMessage());
    }
  }

  private void writeDescriptionToFile() {
    if (description == null) {
      System.out.println("No description to write. Please read a description first.");
      return;
    }
    System.out.print("Enter the name of the text file to write to (e.g., JuliaTransformation.txt): ");
    String fileName = scanner.nextLine();
    String filePath = "src/main/resources/transformations/" + fileName;

    try {
      fileHandler.writeTransformationsToFile(description, filePath);
      System.out.println("Description written successfully to: " + filePath);
    } catch (Exception e) {
      System.out.println("Error writing to file: " + e.getMessage());
    }
  }

  private void runIterations() {
    if (description == null) {
      System.out.println("No description loaded. Please read a description first.");
      return;
    }
    System.out.print("Enter the number of iterations to run: ");
    int iterations = scanner.nextInt();
    game = new ChaosGame(description, 50, 50);
    game.runSteps(iterations);
    System.out.println("Iterations completed.");
  }

  private void printFractal() {
    if (game == null || game.getCanvas() == null) {
      System.out.println("No game to print. Please run iterations first.");
      return;
    }
    game.getCanvas().printCanvas();
  }
}