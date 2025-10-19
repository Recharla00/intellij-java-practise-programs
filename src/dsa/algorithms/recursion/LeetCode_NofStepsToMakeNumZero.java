package dsa.algorithms.recursion;

public class LeetCode_NofStepsToMakeNumZero {
    public static void main(String[] args) {
        int n=41;int m=21;
        int ans=numberOfSteps(n);
        System.out.println("Number of Steps for "+n+" is "+ans);
        ans = numberOfStepsUsingHelper(m); 
        System.out.println("Number of Steps using Helper for "+m+" is "+ans);
    }

    // Using base condition outside method (stepCount)
    static int stepCount=0;
    static int numberOfSteps(int n){
        if(n==0) return stepCount;
        if(n%2 == 0){
            stepCount = stepCount+1;
            return numberOfSteps(n/2);
        }else{
            stepCount = stepCount+1;
            return numberOfSteps(n-1);
        }
    }

    // Using helper method (stepCount)
    static int numberOfStepsUsingHelper(int n){
        return helper(n, 0);
    }

    static int helper(int n, int stepCount){
        if(n==0) return stepCount;
        if(n%2 == 0){
            stepCount = stepCount+1;
            return helper(n/2, stepCount);
        }else{
            stepCount = stepCount+1;
            return helper(n-1, stepCount);
        }
    }
}
