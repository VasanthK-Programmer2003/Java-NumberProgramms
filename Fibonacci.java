class Fibonacci
{
	public static void test(int n)
	{
		int a=0,b=1,c=0;           
		for (int i=1;i<=n;i++)    
		{       
		System.out.println(a);                 		
			c=a+b;
			a=b;
			b=c;
		}
	}
	public static void main(String[] args) {
		int n=8;
		test(n);
	}
}