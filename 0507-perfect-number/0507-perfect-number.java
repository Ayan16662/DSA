class Solution {
    public boolean checkPerfectNumber(int num) {
        if(num <= 1) return false;
        int i = 1;
        int sum = 0;

        while(i < num){
            if(num % i == 0) sum += i;
            i++;
        }
        return sum == num;
    }
}