package selfstudy;

public class DuplicateElements {

	public static void main(String[] args) {
		int[] arr= {2,3,2,4,5,4,5,7};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {//comparing
				System.out.println(arr[i]);
			}
		}

	}

	}
}
