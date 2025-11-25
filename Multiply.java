class Multiply
{
	public static void test(int n)
	{
		for (int i=1;i<=10;i++)
	    {
	    	System.out.println(i+"*"+n+"="+n*i);
			
		}
	}
	public static void main(String[] args) {
		int n=2;
		test(n);
	}
}