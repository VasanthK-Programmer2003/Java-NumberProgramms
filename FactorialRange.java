class FactorialRange
{
	public static void check()
	{
		for (int i=3;i<=7;i++ ) {
			int fact=1;
			for (int j=1;j<=i ;j++ ) {
				fact=fact*j;
			}
				System.out.println(i+" Factorial is "+fact);

		}
	}
	public static void main(String[] args) {
		check();
	}
}