class PerfectSquare
{
	public static String check(int n)
	{
		for (int i=1;i<=n/2 ;i++ ) 
		{
			if(i*i==n)
			{
				return "Perfect Square for given Number is "+i;
			}
		}
		return "There is no Perfect Square for given Number";
	}
	public static void main(String[] args) {
		int n=4;
		System.out.println(check(n));
	}
}