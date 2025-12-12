package testngpkg;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
public class Parametrizationpgrm 
{
	@Parameters("s")

@Test
public void test1(String s) 
{
System.out.println("Test1 method"); 
System.out.println(s);

}

} 