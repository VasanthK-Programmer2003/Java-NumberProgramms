class DecimalToBinary
{
	public static int convertBinary(int decimal)
	{
		int binary=0;
		int power=1;
		while(decimal>0)
		{
			binary=binary+(decimal%2)*power;
			decimal=decimal/2;
			power=power*10;

		}
		return binary;

	}
	public static void main(String[] args) {
		int n=10;
		System.out.println(convertBinary(n));
	}

}