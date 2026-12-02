class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int arr[]=new int[n];
        
        Stack<Integer> s=new Stack<>();
        for(int i=2*n-1;i>=0;i--)
        {
            int curr=nums[i%n];

            while(s.size()>0 && curr>=s.peek())
            {
                s.pop();
            }

            if(i<n)
            {
                arr[i]=s.isEmpty() ? -1 : s.peek();
            }
            s.push(curr);
        }
        return arr;
    }
}