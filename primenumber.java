package selfstudy;

public class primenumber {

	public static void main(String[] args) {
		int n = 8;
		boolean isPrime = true;

		for(int i = 2; i <= n/2; i++){
		    if(n % i == 0){
		        isPrime = false;
		        break;
		    }
		}
		System.out.println(isPrime ? "Prime" : "Not Prime");

	}

}
int n=8;
boolean isPrime=true;
 for(int i=2;i<=n/2;i++) {
	 if(n%i==0) {
		 isPrime=false;
		 break;
	 }
 }
 sysout(isPrime)
