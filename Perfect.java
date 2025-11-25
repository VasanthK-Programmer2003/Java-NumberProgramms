class Perfect
{
	public static boolean test(int n)
	{
		int sum=0;

		if(n<=1)
			return false;
		else
		{ 
			for (int i=1;i<n/2 ;i++ )
		    {
		    	if(n%i==0)
		    	{
		    		sum=sum+i;
		    	}
		    }
		    	return sum==n;
		}
	}
	public static void main(String[] args) {
		int n=6;
		if(test(n)){
		    System.out.println("Given Number is Perfect");
		}
	    else{
	    	System.out.println("Given Number is not Perfect");
	    }
	}
}