class Palindrome
{
	public static String test(int n)
	{
		int temp=n;
		int last=0;
		while(n>0)
		{
			int rem=n%10;
			last=last*10+rem;
			n=n/10;
		}
		if(temp==last)
			return "Given Number is Palindrome number";
		else
			return "Given Number is not a Palindrome number";
	}
	public static void main(String[] args) 
	{
        int n=121;
        String result=test(n);
		System.out.println("Result:"+result);
	}
}