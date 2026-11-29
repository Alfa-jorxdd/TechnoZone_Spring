package com.proyecto.ventas_online;

import javax.swing.SwingUtilities;

import com.proyecto.ventas_online.infrastructure.ui.session.SessionRouter;
import com.proyecto.ventas_online.infrastructure.ui.theme.AppTheme;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@ConfigurationPropertiesScan
public class VentasOnlineApplication {
	public static void main(String[] args) {
		// Inicia los estilos por defecto papu:vv
		AppTheme.setup();

		ConfigurableApplicationContext ctx = new SpringApplicationBuilder(VentasOnlineApplication.class)
				.headless(false)
				.run(args);

		SwingUtilities.invokeLater(() -> {
			ctx.getBean(SessionRouter.class).startAppSession();
		});
	}
}
