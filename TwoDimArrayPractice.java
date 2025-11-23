package skhair_lab4;

/* TwoDimArrayPractice
*  Students Work with this Java file
*  On Multi-dimensional Arrays
*/

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class TwoDimArrayPractice extends JFrame {
    // GUI components
    private JButton fillValuesBtn;
    private JButton printArrayBtn;
    private JButton setValuesBtn;
    private JButton findMinimumBtn;
    private JButton countFrequencyBtn;

    private ButtonHandler buttonHandler;

    private static int[][] intArray;
    private final int ROWS = 4;
    private final int COLUMNS = 20;
    private static int currentRow = -1;
    private static int currentCol = -1;
    private int valueToSet;
    private int rowSelected = -1;
    private int columnSelected = -1;
    private BarChart barChart;
    private static int actionCounter = 0;

    private static TwoDimArrayPractice appInstance;
    private boolean isFirstTime = true;

    private Image offscreen;

    public TwoDimArrayPractice() {
        super("Choose your activity");
        Container container = getContentPane();
        container.setLayout(new FlowLayout());

        // Initialize buttons
        fillValuesBtn = new JButton("Fill Values");
        printArrayBtn = new JButton("Print Array");
        setValuesBtn = new JButton("Set Values");
        findMinimumBtn = new JButton("Find Minimum");
        countFrequencyBtn = new JButton("Count Frequency");

        // Add buttons to the container
        container.add(fillValuesBtn);
        container.add(printArrayBtn);
        container.add(setValuesBtn);
        container.add(findMinimumBtn);
        container.add(countFrequencyBtn);

        buttonHandler = new ButtonHandler();
        fillValuesBtn.addActionListener(buttonHandler);
        printArrayBtn.addActionListener(buttonHandler);
        setValuesBtn.addActionListener(buttonHandler);
        findMinimumBtn.addActionListener(buttonHandler);
        countFrequencyBtn.addActionListener(buttonHandler);

        setSize(500, 550);

        intArray = new int[ROWS][COLUMNS];

        // Initialize array with random values between 50 and 80
        Random rand = new Random();
        for (int i = 0; i < intArray.length; i++) {
            for (int j = 0; j < intArray[0].length; j++) {
                intArray[i][j] = rand.nextInt(31) + 50;
            }
        }

        barChart = new BarChart(intArray);

        // Print array values
        System.out.println("Row\tValue");
        for (int i = 0; i < intArray.length; i++) {
            System.out.print(i + "\t");
            for (int j = 0; j < intArray[i].length; j++) {
                System.out.print(intArray[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();

        setVisible(true);
        offscreen = this.createImage(getSize().width, getSize().height);
    }

    // Button handler for handling button click actions
    private class ButtonHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Object source = e.getSource();

            if (source == fillValuesBtn) {
                startActivity(0);  // Fill Values
            } else if (source == printArrayBtn) {
                startActivity(1);  // Print Array
            } else if (source == setValuesBtn) {
                startActivity(2);  // Set Values
            } else if (source == findMinimumBtn) {
                startActivity(3);  // Find Minimum
            } else if (source == countFrequencyBtn) {
                startActivity(4);  // Count Frequency
            }
        }
    }

    // Fills the array with random values between 50 and 80
    public void fillValues() {
        Random rand = new Random();
        for (int row = 0; row < intArray.length; row++) {
            System.out.print(row + "\t");
            for (int column = 0; column < intArray[row].length; column++) {
                intArray[row][column] = rand.nextInt(31) + 50;
                animate(row, column);  // Create visual feedback
            }
            System.out.println();
        }
    }

    // Prints array values to the console with space separation
    public void printArray() {
        for (int row = 0; row < intArray.length; row++) {
            System.out.print(row + "\t");
            for (int column = 0; column < intArray[row].length; column++) {
                animate(row, column);  // Create visual feedback
                System.out.print(intArray[row][column] + " ");
            }
            System.out.println();
        }
    }

    // Sets all elements in the specified row to the given value
    public void setValues(int value, int row) {
        for (int i = 0; i < intArray[row].length; i++) {
            intArray[row][i] = value;
            animate(row, i);  // Visual feedback while setting values
        }
    }

    // Finds the minimum value in the specified column
    public int findMinimum(int column) {
        int[] columnValues = new int[ROWS];
        int rowFound = 0;
        int minValue = Integer.MAX_VALUE;

        // Store column values
        for (int row = 0; row < ROWS; row++) {
            columnValues[row] = intArray[row][column];
        }

        // Find minimum value in the column
        for (int i = 0; i < columnValues.length; i++) {
            if (columnValues[i] < minValue) {
                minValue = columnValues[i];
                rowFound = i;
            }
        }

        animate(rowFound, column, minValue);  // Visual feedback for minimum value
        return minValue;
    }

    // Counts the occurrences of a given value in the array
    public int countFound(int value) {
        int foundCount = 0;

        for (int row = 0; row < intArray.length; row++) {
            for (int column = 0; column < intArray[row].length; column++) {
                if (intArray[row][column] == value) {
                    foundCount++;
                    animate(row, column, intArray[row][column]);  // Visual feedback
                }
            }
        }

        return foundCount;
    }

    // Starts the selected activity
    public void startActivity(int activity) {
        barChart.setActivity(activity);
        boolean validInput = false;
        String input = "";

        switch (activity) {
            case 0: // Fill Values
                fillValues();
                JOptionPane.showMessageDialog(null, "Array filled with new values");
                break;

            case 1: // Print Array
                printArray();
                JOptionPane.showMessageDialog(null, "Array printed");
                break;

            case 2: // Set Values
                while (!validInput || valueToSet < 50 || valueToSet > 80) {
                    try {
                        input = JOptionPane.showInputDialog(null, "Enter a value between 50 and 80");
                        if (input != null) {
                            valueToSet = Integer.parseInt(input);
                            validInput = true;
                        } else {
                            validInput = false;
                            break;
                        }
                    } catch (Exception e) {
                        // Handle invalid input
                    }
                }

                if (validInput) {
                    validInput = false;
                    while (!validInput || rowSelected < 0 || rowSelected > 3) {
                        try {
                            input = JOptionPane.showInputDialog(null, "Enter a row number between 0 and 3");
                            if (input != null) {
                                rowSelected = Integer.parseInt(input);
                                validInput = true;
                            } else {
                                validInput = false;
                                break;
                            }
                        } catch (Exception e) {
                            // Handle invalid input
                        }
                    }

                    if (validInput) {
                        barChart.setKey(valueToSet);
                        setValues(valueToSet, rowSelected);
                        String message = barChart.getCheckNewValues() ? " correctly" : " incorrectly";
                        JOptionPane.showMessageDialog(null, "Values in row " + rowSelected + " set to " + valueToSet + message);
                    }
                }
                break;

            case 3: // Find Minimum
                while (!validInput || columnSelected < 0 || columnSelected > 19) {
                    try {
                        input = JOptionPane.showInputDialog(null, "Enter a column number between 0 and 19");
                        if (input != null) {
                            columnSelected = Integer.parseInt(input);
                            validInput = true;
                        } else {
                            validInput = false;
                            break;
                        }
                    } catch (Exception e) {
                        // Handle invalid input
                    }
                }

                if (validInput) {
                    int minValue = findMinimum(columnSelected);
                    String feedback = (minValue == barChart.getExactMinimum()) ? "\nThis is correct" : "\nThis is incorrect";
                    String message = "In column " + columnSelected + ", you found a minimum value of " + minValue + feedback;
                    JOptionPane.showMessageDialog(null, message);
                }
                break;

            case 4: // Count Frequency
                while (!validInput || valueToSet < 50 || valueToSet > 80) {
                    try {
                        input = JOptionPane.showInputDialog(null, "Enter a value between 50 and 80");
                        if (input != null) {
                            valueToSet = Integer.parseInt(input);
                            validInput = true;
                        } else {
                            validInput = false;
                            break;
                        }
                    } catch (Exception e) {
                        // Handle invalid input
                    }
                }

                if (validInput) {
                    int frequency = countFound(valueToSet);
                    String feedback = (frequency == barChart.getExactFrequencyCount()) ? "\nThis is correct" : "\nThis is incorrect";
                    String plural = (frequency != 1) ? "s" : "";
                    String message = "You found " + valueToSet + " " + frequency + " time" + plural + feedback;
                    JOptionPane.showMessageDialog(null, message);
                }
                break;
        }
    }

    // Visual feedback methods
    private void animate(int row, int column) {
        if (barChart.getActivity() >= 0 && barChart.getActivity() <= 2) {
            try {
                currentRow = row;
                currentCol = column;
                barChart.setArray(intArray);

                Graphics g = offscreen.getGraphics();
                paint(g);

                g = this.getGraphics();
                g.drawImage(offscreen, 0, 0, this);

                // Delay to show the animation effect
                if (barChart.getActivity() == 0) {
                    Thread.sleep(200);
                } else {
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid number of arguments in animate method");
            System.exit(1);
        }
    }

    private void animate(int row, int column, int intermediateResult) {
        if (barChart.getActivity() == 3 || barChart.getActivity() == 4) {
            try {
                currentRow = row;
                currentCol = column;
                barChart.setStudentResult(intermediateResult);
                barChart.setArray(intArray);

                Graphics g = offscreen.getGraphics();
                paint(g);

                g = this.getGraphics();
                g.drawImage(offscreen, 0, 0, this);

                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(null, "Invalid number of arguments in animate method");
            System.exit(1);
        }
    }

    @Override
    public void paint(Graphics g) {
        if ((currentRow != -1 && currentCol != -1) || isFirstTime) {
            super.paint(g);
            barChart.draw(g);
            barChart.updateBarChart(valueToSet, currentRow, currentCol, g);
            isFirstTime = false;
        }
    }

    public static void main(String[] args) {
        appInstance = new TwoDimArrayPractice();
        appInstance.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
