class Spy
{
	public static void test(int n)
	{
		int sum=0;
		int product=1;
		while(n>0)
		{
			int rem=n%10;
			sum=sum+rem;
			product=product*rem;
			n=n/10;
		}
		if(sum==product)
		{
			System.out.println("Given Number is Spy Number");
		}
		else
		{
			System.out.println("Given Number is not Spy Number");
		}
	}
	public static void main(String[] args) {
		int n=123;
		test(n);
	}
}