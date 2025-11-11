interface WithoutLambda{
	void hello();
}
class Main implements WithoutLambda
{
	public void hello()
	{
		System.out.println("Hello papa jee");
	}
}
class Test{
	public static void main(String[] args)
	{
	Main m=new Main();
	m.hello();
	}
}
