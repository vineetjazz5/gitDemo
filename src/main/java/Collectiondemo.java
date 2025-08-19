package main.java;

import java.util.Arrays;

public class Collectiondemo {

	public static void main(String[] args) {
        int[] input={1,3,4,5,7,6,9,8};
        int k=3;
        
        for(int i=0;i<input.length;i+=k){
        
        int start=i;
        
        int end= Math.min(i+k-1,input.length-1);
        
        while(start<end){
            int temp=input[start];
            input[start]=input[end];
            input[end]=temp;
            start++;
            end--;
        }
        
        
        
    } System.out.print(Arrays.toString(input));
    
}

}
