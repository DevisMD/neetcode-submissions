

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Arrays.sort(nums);

        int n = nums.length;
        int[] value = new int[n];
        int[] freq = new int[n];
        int count = 0;

        for (int i = 0; i < n; ) {

            int c = 1;

            for (; i < n - 1 && nums[i] == nums[i + 1]; i++) {
                c++;
            }

            value[count] = nums[i];
            freq[count] = c;
            count++;

            i++;
        }

        int[] ans = new int[k];

        for (int x = 0; x < k; x++) {

            int max = 0;

            for (int j = 1; j < count; j++) {
                if (freq[j] > freq[max]) {
                    max = j;
                }
            }

            ans[x] = value[max];
            freq[max] = -1; // Mark as already selected
        }

        return ans;
    }
}