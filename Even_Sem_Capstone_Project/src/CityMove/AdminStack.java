package CityMove;

import java.util.Stack;

/*
AdminStack
DSA: Stack
*/

public class AdminStack {

Stack<String> history;

public AdminStack(){
    history = new Stack<>();
}

public void recordAction(String action){

    history.push(action);

    System.out.println("Admin action recorded: "+action);
}

public void showHistory(){

    if(history.isEmpty()){
        System.out.println("No admin operations.");
        return;
    }

    System.out.println("\nAdmin History:");

    for(int i=history.size()-1;i>=0;i--){
        System.out.println(history.get(i));
    }
}

public void undo(){

    if(history.isEmpty()){
        System.out.println("Nothing to undo.");
        return;
    }

    System.out.println("Undo: "+history.pop());
}

}
