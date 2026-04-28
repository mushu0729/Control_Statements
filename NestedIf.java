class NestedIf
{
	public static void main (String[] args)
	{
		int a= 23;
		int b= 15;
		int c= 30;
		if(a>b)
		{
			if(a>c)
			{
				System.out.println("A is largest");
			}
			else
			{
				System.out.println("C is largest");
			}
		}
		else
		{
			if(b>c)
			{
				System.out.println("B is largest");
			}
			else
			{
				System.out.println("C is largest");
			}
		}
	}
}