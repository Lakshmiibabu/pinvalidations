package selfstudy;

public class AvoidRepeating {
	public static void main(String[] args) {
		int[] arr= {6,7,5,6,7};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					System.out.println(arr[i]);
				}
				
			}
		}
	}

}
