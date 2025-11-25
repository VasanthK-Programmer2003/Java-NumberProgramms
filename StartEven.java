class StartEven
{
	public static void test(int n)
	{
		while(n>10)
		{
			n=n/10;
		}
		if(n%2==0)
			System.out.println("Its even number");
		else
			System.out.println("Its not even number");
	}
	public static void main(String[] args) {
		int n=483;
		test(n);
	}
}