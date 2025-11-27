package core;

public class Student {
    private String name;
    private int energy = 100;
    private int knowledge = 0;

    public Student(String name) {   // Constructor
        this.name = name;
    }

    // TODO: add method decreaseEnergy(int amount)
    // TODO: add method increaseEnergy(int amount)
    // TODO: add method increaseKnowledge(int amount)
    // TODO: add method getKnowledge(int amount)

    public String getName() {   // accesses the private variables 
        return name;
    }

    public int getEnergy() {
        return energy;
    }

    public void setName(String newName) {   // Setter
        name = newName;
    }

    public void decreaseEnergy(int amount){

        if(energy - amount <= 0){
             energy = 0;
            System.out.println("DEATH!");                                                                                                                                 
        }
        else{
            energy = energy - amount;
            System.out.println("Energy is:" + energy);
        }
    }

    public void increaseEnergy(int amount){

        if(energy + amount > 100){
            System.out.println("Energy cannot be greater than 100. That screams god-level! Lol.");
            energy = 100;
        } else{
            energy = energy + amount;
            System.out.println("Energy is: " + energy);
        }
    }

    public void increaseKnowledge(int amount){

        knowledge = knowledge + amount;
        System.out.println("Now your knowledge is: " + knowledge);


    }

    public int getKnowledge(){
        return knowledge;
    }
}
