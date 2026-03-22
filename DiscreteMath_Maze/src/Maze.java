import java.io.IOException;
import java.util.Random;
import java.util.ArrayList;

//used for checking keypresses
import javax.swing.JFrame;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

//Enum is at the bottom

public class Maze
{
   //values that are set up to have the maze work
   //size of the maze
   private int mazeSizeX, mazeSizeY;
   //actually not needed but if someone asks how many times it work its here
   private Integer currentStepsTaken = 0;
   //checks if the maze is acutally made
   public boolean isNotFilledIn;
   //checks if the game is running
   public boolean isPlaying;
   //the actuall 2d maze array, the guts of the program
   private Node[][] mazeArray;
   //both these two are for the game
   public Node storedExitNode;
   public Node storedPlayerNode;
   //used for button imputs because java apparently doesnt know about keydown
   JFrame myJFrame;
   
   public Maze (int sizeX, int sizeY)
   {
      //initializes the goods
      mazeSizeX = sizeX;
      mazeSizeY = sizeY;
      myJFrame = new JFrame();
      myJFrame.setVisible(true);
      isNotFilledIn = true;
      isPlaying = false;
   }
   
   //used to create and empty maze, the thing the sets everything is empty
   private void makeMaze()
   {
      mazeArray = new Node[mazeSizeX][mazeSizeY];
      
      //creates the classes in the corrodiants
      for (int i = 0; i < mazeArray.length; i++)
      {
         for (int j = 0; j < mazeArray[i].length; j++)
         {
            mazeArray[i][j] = new Node(i,j);
         }
       }
   }
   
   //displays the maze
   private void printMaze()
   { 
      for (int i = 0; i < mazeArray.length; i++)
      {
         for (int j = 0; j < mazeArray[i].length; j++)
         {
            if (mazeArray[i][j].state == State.EMPTY || mazeArray[i][j].state == State.WALL)
            {
              System.out.print("# ");
            }
            else if (mazeArray[i][j].state == State.PLAYER)
            {
               System.out.print("P ");
            }
            else if (mazeArray[i][j].state == State.EXIT)
            {
               System.out.print("X ");
            }
            else if (mazeArray[i][j].state == State.OPEN)
            {
               if (!isPlaying)
               {
                  System.out.print("O ");
               }
               else
               {
                  System.out.print("  ");
               }
            }
            else if (mazeArray[i][j].state == State.CLOSED)
            {
               if (!isPlaying)
               {
                  System.out.print(". ");
               }
               else
               {
                  System.out.print("  ");
               }
            }
            else 
            {
              System.out.print("  ");
            }
         }
         System.out.println(); // New line after each row
       }
       System.out.println(); // New line after each row
       System.out.println(); // New line after each row
   }
   
   //fills in the walls of the maze
   private void makeWalls()
   {
            //set up the walls of the maze as #
      for (int leftWall = 0; leftWall < mazeSizeY; leftWall++)
      {
         mazeArray[leftWall][0].state = State.WALL;
      }
      for (int rightWall = 0; rightWall < mazeSizeY; rightWall++)
      {
         mazeArray[rightWall][mazeSizeY-1].state = State.WALL;
      }
      for (int topWall = 0; topWall < mazeSizeX; topWall++)
      {
         mazeArray[0][topWall].state = State.WALL;
      }
      for (int bottomWall = 0; bottomWall < mazeSizeX; bottomWall++)
      {
         mazeArray[mazeSizeX-1][bottomWall].state = State.WALL;
      }
   }
   
   //chooses a random starting point
   private void randomStart()
   {
      Random rand = new Random();
      storedPlayerNode = mazeArray[rand.nextInt(mazeSizeX-4)+2][rand.nextInt(mazeSizeY-4)+2];
      storedPlayerNode.state = State.OPEN;
   }
   
   //the evil part of the program its what carves out the empty maze
   private void makePaths()
   {
      ArrayList<Node> potentialNodes = new ArrayList<Node>();
      
      //fills in list of nodes from the 2d array
      for (int i = 0; i < mazeArray.length; i++)
      {
         for (int j = 0; j < mazeArray[i].length; j++)
         {
            if (mazeArray[i][j].state == State.OPEN)
            {
               potentialNodes.add(mazeArray[i][j]);
            }
         }
      }
      
      if (potentialNodes.size() > 0)
      {
         //gets a random node
         Random rand = new Random();
         Node chosenNode = potentialNodes.get(rand.nextInt(potentialNodes.size()));
         storedExitNode = chosenNode;
         
         //adds directions that a new node can be created in 
         ArrayList<String> directionList = new ArrayList<String>();
         if (chosenNode.y >= 2)
         {
            if (mazeArray[chosenNode.x][chosenNode.y-2].state == State.EMPTY)
            {
               directionList.add("North");
            }
         }
         if (chosenNode.y <= mazeSizeY-3)
         {
            if (mazeArray[chosenNode.x][chosenNode.y+2].state == State.EMPTY)
            {
               directionList.add("South");
            }
         }
         if (chosenNode.x <= mazeSizeX-3)
         {
            if (mazeArray[chosenNode.x+2][chosenNode.y].state == State.EMPTY)
            {
               directionList.add("East");
            }
         }
         if (chosenNode.x >= 2)
         {
            if (mazeArray[chosenNode.x-2][chosenNode.y].state == State.EMPTY)
            {
               directionList.add("West");
            }
         }
      
      //sets the node to close if theres no where to expand to
         if (directionList.size() <= 0)
         {
            chosenNode.state = State.CLOSED;
            directionList = null;
         }
         //carves out the maze in the direction
         else
         {
            String chosenDirection = directionList.get(rand.nextInt(directionList.size()));
            directionList = null;
            if (chosenDirection == "North")
            {
               mazeArray[chosenNode.x][chosenNode.y-2].state = State.OPEN;
               mazeArray[chosenNode.x][chosenNode.y-1].state = State.PASSAGE;
            }
            else if (chosenDirection == "South")
            {
               mazeArray[chosenNode.x][chosenNode.y+2].state = State.OPEN;
               mazeArray[chosenNode.x][chosenNode.y+1].state = State.PASSAGE;
            }
            else if (chosenDirection == "East")
            {
               mazeArray[chosenNode.x+2][chosenNode.y].state = State.OPEN;
               mazeArray[chosenNode.x+1][chosenNode.y].state = State.PASSAGE;
            }
            else if (chosenDirection == "West")
            {
               mazeArray[chosenNode.x-2][chosenNode.y].state = State.OPEN;
               mazeArray[chosenNode.x-1][chosenNode.y].state = State.PASSAGE;
            }
            else {}
            
            //closes current node selected
            //chosenNode.state = State.CLOSED;
            
         }

      }
      else
      {
         isNotFilledIn = false;
         storedExitNode.state = State.EXIT;
         storedPlayerNode.state = State.PLAYER;
         isPlaying = true;
         //System.out.print("Its done");
      }
      
   }//end of func
   
   
   //used for the game part of the program
   //moves player with the arrowkeys
   private void playerMove()
   {
      myJFrame.addKeyListener(new KeyAdapter()
      {
         public void keyPressed(KeyEvent e)
         {
           int keyCode = e.getKeyCode();
           if (keyCode == KeyEvent.VK_UP) {
              if (mazeArray[storedPlayerNode.x-1][storedPlayerNode.y].state != State.EMPTY && mazeArray[storedPlayerNode.x-1][storedPlayerNode.y].state != State.WALL)
              {
                  storedPlayerNode.state = State.CLOSED;
                  storedPlayerNode = mazeArray[storedPlayerNode.x-1][storedPlayerNode.y];
                  storedPlayerNode.state = State.PLAYER;
                  clearScreen();
                  printMaze();
              }
           }
           else if (keyCode == KeyEvent.VK_DOWN) {
             if (mazeArray[storedPlayerNode.x+1][storedPlayerNode.y].state != State.EMPTY && mazeArray[storedPlayerNode.x+1][storedPlayerNode.y].state != State.WALL)
              {
                  storedPlayerNode.state = State.CLOSED;
                  storedPlayerNode = mazeArray[storedPlayerNode.x+1][storedPlayerNode.y];
                  storedPlayerNode.state = State.PLAYER;
                  clearScreen();
                  printMaze();
              }
           }
           else if (keyCode == KeyEvent.VK_RIGHT) {
             if (mazeArray[storedPlayerNode.x][storedPlayerNode.y+1].state != State.EMPTY && mazeArray[storedPlayerNode.x+1][storedPlayerNode.y+1].state != State.WALL)
              {
                  storedPlayerNode.state = State.CLOSED;
                  storedPlayerNode = mazeArray[storedPlayerNode.x][storedPlayerNode.y+1];
                  storedPlayerNode.state = State.PLAYER;
                  clearScreen();
                  printMaze();
              }
           }
           else if (keyCode == KeyEvent.VK_LEFT) {
              if (mazeArray[storedPlayerNode.x][storedPlayerNode.y-1].state != State.EMPTY && mazeArray[storedPlayerNode.x][storedPlayerNode.y-1].state != State.WALL)
              {
                  storedPlayerNode.state = State.CLOSED;
                  storedPlayerNode = mazeArray[storedPlayerNode.x][storedPlayerNode.y-1];
                  storedPlayerNode.state = State.PLAYER;
                  clearScreen();
                  printMaze();
              }
           }
           
         }
      });
   }
   
   //doesnt actually work because Jgrasp doesnt like to do the fancy string codes
   public void clearScreen()
   {    
      System.out.flush();  
   }  
   
   //is the thing that runs the maze
   public void runMaze()
   {
      isNotFilledIn = true;
      makeMaze();
      makeWalls();
      randomStart();
      while (isNotFilledIn)
      {
         makePaths();
         printMaze();
         currentStepsTaken++;
      }
      
      System.out.println(currentStepsTaken); 
      System.out.println(); // New line after each row
      System.out.println();
      
      printMaze();
      playerMove();
   }
 }
 
 //used for the nodes set properties (which is how the whole thing works)
 enum State
  {
  //unaccessed node
   EMPTY,
   WALL,
   //inbetween of traveled nodes
   PASSAGE,
   //accessable node
   OPEN,
   //unaccessable node
   CLOSED,
   //both are used for the game
   PLAYER,
   EXIT
  }