class BinarySearch{
	public static void main(String args[]){
		int [] arr={10,20,30,40,50,55};
		int ele=50;
		int pos=search(arr,ele);
		if(pos==-1){
			System.out.println("Doesnt get element");
		}
		else{
			System.out.println("Element fount at :" +pos + " Location");
		}
	}
	public static int search(int [] arr, int ele){
		int start=0;
		int end=arr.length-1;
		while(start<=end){
			int mid =(start+end)/2;
			if(ele==arr[mid]){
				return mid;
			}
			else if(ele<arr[mid]){
				end=mid-1;
			}
			else{
				start=mid+1;
			}
		}
		return -1;
	}
}