package running;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features= {"/src/test/java/cucu_firstproject/orangehrm.feature"},
		dryRun=!true,
		glue= {"cucucodecovertion"},
		snippets=SnippetType.CAMELCASE,
		monochrome=true
		
		)


public class Runningcucu1 extends AbstractTestNGCucumberTests
{
	
	

}
