class Lcm
{
	public static String test(int a,int b)
	{
		int lcm=a>b?a:b;
		while(true)
		{
			if(lcm%a==0&&lcm%b==0)
			{
				return "lcm of "+a+" and "+b+" is "+lcm;
			}
         lcm++;
		}
	}
	public static void main(String[] args) {
		int a=10;
		int b=8;
		System.out.println(test(a,b));
	}
}