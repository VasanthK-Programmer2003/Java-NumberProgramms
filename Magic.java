class Magic
{
	public static String test(int n)
	{
		while(true)
		{
			int sum=0;
			while(n>0)
			{
				int rem=n%10;
				sum=sum+rem;
				n=n/10;
			}
			n=sum;
			if(sum==1)
				return "Given Number is Magic Number ";
			else if(sum<10)
				return "Given Number is not Magic Number";
		}
	}
	public static void main(String[] args) {
		int n=199;
		System.out.println(test(n));
	}
}