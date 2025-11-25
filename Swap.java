class Swap //without variables
{
	public static String test(int a,int b)
	{
		a=a+b; //a=a^b;using bitwise
		b=a-b; //b=a^b; 
		a=a-b; //a=a^b; 
		
		return "a = "+a+" b = "+b;
	}
	public static void main(String[] args) {
		int a=10;
		int b=20;
		System.out.println(test(a,b));
	}
}