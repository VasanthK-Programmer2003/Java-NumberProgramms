class Sunny
{
	public static String check(int n)
	{
		int n1=n+1;
		for (int i=1;i<=n/2 ;i++ ) 
		{
			if(i*i==n1)
			{
				return "Given Number is Sunny Number ";
			}
		}
		return "Given Number is not Sunny Number";
	}
	public static void main(String[] args) {
		int n=8;
		System.out.println(check(n));
}
}