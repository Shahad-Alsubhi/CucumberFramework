package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.time.Duration;
import java.time.LocalDateTime;

public class Hooks {

    LocalDateTime startTime;

  @Before
  public void setUp(Scenario scenario){
      System.out.print("Test Started at: ");
      startTime=LocalDateTime.now();
      System.out.println(startTime);
      System.out.println("login with"+scenario.getName());
  }

  @After
    public void tearDown(Scenario scenario){
      System.out.println("Test Finished at: "+LocalDateTime.now());
      System.out.println("Duration: " + Duration.between(startTime, LocalDateTime.now()).toSeconds()+ " seconds");
      System.out.println("Status: "+scenario.getStatus());


  }
}
