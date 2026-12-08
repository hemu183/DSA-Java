package com.StackQueuesImpl;

public class DynamicQueue extends CustomQueue{
    public DynamicQueue(){
        super();
    }

    public DynamicQueue(int size){
        super(size);
    }

    @Override
    public boolean insert(int element){
        if(this.isFull()){
            int [] temp = new int[arr.length*2];

            for (int i = 0; i < arr.length; i++) {
                temp[i] = arr[i];
                end++;
            }
            arr = temp;
        }
        return  true;
    }


}
