class BinaryToDecimal
{
	public static int convertDecimal(int binary)
	{
		int decimal=0;
		int power=1;
		while(binary>0)
		{
			decimal=decimal+(binary%10)*power;
			binary=binary/10;
			power=power*2;

		}
		return decimal;

	}
	public static void main(String[] args) {
		int n=1010;
		System.out.println(convertDecimal(n));
	}

}