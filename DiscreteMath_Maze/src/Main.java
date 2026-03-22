import java.io.IOException;

class Main 
{
   public static void main(String[] args) throws IOException
   {
      //the two arguments in the constructions are int maze size
      //there is no limit except for your imagination, and how long you are willing to wait
      //odd numbers for best results
      Maze myMaze = new Maze(20,20);
      myMaze.runMaze();
   }
}