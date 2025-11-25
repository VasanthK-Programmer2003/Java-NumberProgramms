class Happy
{
	public static String test(int n)
	{
		while(true)
		{
			int sum=0;
			while(n>0)
			{
				int rem=n%10;
				int square=rem*rem;
				sum=sum+square;
				n=n/10;
			}
			n=sum;
			if(sum==1)
				return "Given Number is Happy Number ";
			else if(sum==4)
				return "Given Number is not Happy Number";
		}
	}
	public static void main(String[] args) {
		int n=13;
		System.out.println(test(n));
	}
}