package Com.QA.run;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"src/test/resources/FeatureFile/login.feature","src/test/resources/FeatureFile/swag.feature"},
		glue = {"Com.QA.StepDefintion"},
		dryRun = false,
		monochrome = true,
		plugin  = {"pretty","html:Reports//index.html"}
		)
public class Runner {

}
