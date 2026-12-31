package ca.vetClinic.infra.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

@Configuration
public class GeneralConfig {
	@Bean
	Clock clock() {
		return Clock.system(ZoneId.of("America/Toronto"));
	}
}
