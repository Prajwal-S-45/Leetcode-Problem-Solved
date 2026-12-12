class Solution {
    public boolean areNumbersAscending(String s) {
        int prev = -1;
        String[] tokens = s.split(" ");

        for(String token : tokens){
            if(Character.isDigit(token.charAt(0))){
                int curr = Integer.parseInt(token);
                if(curr <= prev){
                    return false;
                }
                prev = curr;
            }
        }
        return true;
    }
}