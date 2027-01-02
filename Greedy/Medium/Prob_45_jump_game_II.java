package Greedy.Medium;

public class Prob_45_jump_game_II {
    public int jump(int[] nums) {
        int max = 0;
        int count = 0;
        int end = 0;

        for(int i=0; i<nums.length-1; i++){
            max = Math.max(max, i+nums[i]);

            if(i == end){
                count++;
                end = max;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Prob_45_jump_game_II obj = new Prob_45_jump_game_II();
        int[] nums = {2,3,1,1,4};
        System.out.println(obj.jump(nums));
    }
}
