class Prime
{
	public static boolean check(int n)
	{                                   //int count=0; another logic
		for (int i=2;i<=n/2 ;i++ )      //for (int i=1;i<=n ;i++ ){
		{                               //if(n%i==0){
			if(n%i==0)                  //count++;}
				return false;           //return count==2;
		}
		return true;
	}
	public static void main(String[] args) {
		int n=2;
		if(check(n))
		{
			System.out.println("Its prime number");
		}
		else 
		{
			System.out.println("Its not Prime number");
		}
	}

}