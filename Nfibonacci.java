class Nfibonacci
{
	public static int test(int n)
	{   
		int a=0,b=1,c=0;           
		for (int i=1;i<=n;i++)    
		{                       		
			c=a+b;
			a=b;
			b=c;
		}
		return c; 
	}
	public static void main(String[] args)
	 {
		int n=5;
		System.out.println(test(n));
		
    }
}