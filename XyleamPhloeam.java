class XyleamPhloeam
{
	public static boolean test(int n)
	{
		int os=n%10; //outer sum
		n=n/10;
		int is=0;    //inner sum
		while(n>9)
		{
			int last=n%10;
			is=is+last;
			n/=10;
		}
		os=os+n;
		return os==is;
	}
	public static void main(String[] args) {
		int n=1234;
		if(test(n))
			System.out.println("Given Number is Xyleam");
		else
			System.out.println("Given Number is Phloeam");
	}
}