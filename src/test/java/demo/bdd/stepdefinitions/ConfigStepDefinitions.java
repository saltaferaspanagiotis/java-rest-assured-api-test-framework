package demo.bdd.stepdefinitions;

import demo.bdd.actions.VideoGameAPIActions;
import demo.bdd.configuration.SpringConfig;
import demo.bdd.configuration.TestConfig;
import demo.bdd.questions.VideoGameAPIQuestions;
import demo.bdd.utils.ScenarioContext;
import net.thucydides.core.steps.ScenarioSteps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;

@SpringBootTest
@ContextConfiguration(classes = SpringConfig.class)
public class ConfigStepDefinitions extends ScenarioSteps {

    @Autowired
    ScenarioContext scenarioContext;

    @Autowired
    TestConfig videoGameConfig;

    @Autowired
    VideoGameAPIActions videoGameAPIActions;

    @Autowired
    VideoGameAPIQuestions videoGameAPIQuestions;
}
