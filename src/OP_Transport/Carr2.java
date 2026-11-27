package OP_Transport;

public class Carr2 extends Vechile{

    public int noOfDoors;

    public String transmissionType;

    Carr2(String name, String model, int noOfTyres,int noOfDoors,String transmissionType){
          super(name,model,noOfTyres);
          this.noOfDoors =noOfTyres;
          this.transmissionType =transmissionType;

    }

    public  void startAc(){
        System.out.println("AC started of " + name);
    }



}
