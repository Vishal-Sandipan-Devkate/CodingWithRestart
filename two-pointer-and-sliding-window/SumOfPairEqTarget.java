class NaiveApproch{
	boolean twoSum(int[] arr, int target){
		int n = arr.length;

		for(int i=0; i<n; i++){
			for(int j=i+1; j<n; j++){
				if(arr[i] + arr[j] == target){
					return true;
				}
			}
		}

		return false;
	}
}

class TwoPointerApproch{
	boolean twoSum(int[] arr, int target){
		int left = 0, right = arr.length - 1;
		while(left < right){
			int sum = arr[left] + arr[right];

			if(sum == target)
				return true;
			else if(sum < target)
				left++;
			else
				right --;
		}

		return false;
	}
}	

class SumOfPairEqTarget{
	public static void main(String[] args){
		int[] arr = {-3, -2, -1, 0, 1, 2};
		int target = -2;
		
		//NaiveApproch nv = new NaiveApproch();
		
		TwoPointerApproch tp = new TwoPointerApproch();

		if(tp.twoSum(arr, target))
			System.out.println("True");
		else
			System.out.println("False");
	}
}
