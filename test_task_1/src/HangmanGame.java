import java.util.Stack;

public class HangmanGame {
    private Stack<String> stateGame;

    public HangmanGame() {
        initialize();
    }

    private void initialize(){
        stateGame = new Stack<>();
        stateGame.push("_____\n|   |\n|   o\n|  /|\\ \n|  / \\ \n|");
        stateGame.push("_____\n|   |\n|   o\n|  /|\\ \n|  /   \n|");
        stateGame.push("_____\n|   |\n|   o\n|  /|\\ \n|      \n|");
        stateGame.push("_____\n|   |\n|   o\n|  /|  \n|      \n|");
        stateGame.push("_____\n|   |\n|   o\n|   |  \n|      \n|");
        stateGame.push("_____\n|   |\n|   o\n|      \n|      \n|");
        stateGame.push("_____\n|   |\n|    \n|      \n|      \n|");
    }

    public Stack<String> getStateGame() {
        return stateGame;
    }

    public void printNext(){
        System.out.println(stateGame.pop());
    }
}
