class Armstrong
{
	public static void test(int n)
	{
		int t1=n;
		int t2=n;
		int sum=0;
		int count=0;
		while(n>0)
		{
			n=n/10;
			count++;
		}
		while(t1>0)
		{
			int rem=t1%10;
			int pow=1;
			for (int i=1;i<=count ;i++ )
		    {
		    	pow=pow*rem;
			}
			sum=sum+pow;
			t1=t1/10;
		}
		if(t2==sum)
			System.out.println("Given Number is Armstrong Number");
		else
			System.out.println("Given Number is not Armstrong Number");
	}
	public static void main(String[] args) {
		int n=153;
		test(n);
	}
}