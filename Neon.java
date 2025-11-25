class Neon
{
	public static String test(int n)
	{
		int temp=n;
		int power=n*n;
		int sum=0;

		while(power>0)
		{
			int rem=power%10;
			sum=sum+rem;
			power=power/10;
		}
		if(temp==sum)
			return "Its Neon Number";
		else
			return "Its not a Neon Number";
	}
	public static void main(String[] args) {
		int n=9;
		System.out.println(test(n));
	}
}