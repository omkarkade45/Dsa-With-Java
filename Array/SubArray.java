import java.util.*;
class SubArray{
	public static void main(String[] args){
		int count=0;
		int max=0;
		Scanner sc=new Scanner(System.in);
	int[] arr={2,4,6,8,10};
	int min=arr[0];
	for(int i=0;i<arr.length;i++){
		for(int j=i;j<arr.length;j++){
			System.out.print("The SubArray is :");
			int sum=0;
			for(int k=i;k<=j;k++){
				System.out.print(" "+arr[k]);
				sum=sum+arr[k];
			}
			System.out.println();
			count++;
			if(sum>=max){
				max=sum;
			}
			if(min>=sum){
				min=sum;
			}
			
		}
	}
	System.out.println("Total Subarray : "+count);
	System.out.println("Maximum sum in array is : "+max);
	System.out.println("Minimum sum in array is : "+min);
	}
}