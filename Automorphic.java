class Automorphic
{
	public static void test(int n)
	{
		int square=n*n;
		boolean result=true;
		while(n>0)
		{
			if(n%10!=square%10){
				result=false;
				break;
			}
			n/=10;
			square/=10;

		}
		if(result)
			System.out.println("Given Number is Automorphic");
		else
			System.out.println("Given Number is not Automorphic");

	}
	public static void main(String[] args) {
		int n=5;
		test(n);
	}

}