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



class SumOfPairEqTarget{
	public static void main(String[] args){
		int[] arr = {0, -1, 2, -3, 1};
		int target = -2;
		
		NaiveApproch nv = new NaiveApproch();
		if(nv.twoSum(arr, target))
			System.out.println("True");
		else
			System.out.println("False");
	}
}
