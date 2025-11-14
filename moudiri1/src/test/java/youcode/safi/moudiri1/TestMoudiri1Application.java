package youcode.safi.moudiri1;

import org.springframework.boot.SpringApplication;

public class TestMoudiri1Application {

	public static void main(String[] args) {
		SpringApplication.from(Moudiri1Application::main).with(TestcontainersConfiguration.class).run(args);
	}

}
