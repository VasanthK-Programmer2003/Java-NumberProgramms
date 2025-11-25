class Reverse
{
	public static int test(int n)
	{
		int result=0;
		while(n>0)
		{
			int rem=n%10;
			result=result*10+rem;
			n=n/10;
		}
		return result;
	}
	public static void main(String[] args) {
		int n=143;
		System.out.println(test(n));
	}
}