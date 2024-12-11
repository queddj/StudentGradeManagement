package uk.ac.rhul.cs2800.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import uk.ac.rhul.cs2800.model.Grade;
import uk.ac.rhul.cs2800.model.Module;
import uk.ac.rhul.cs2800.model.Student;

/**
 * Configuration class to include the id of objects. since Spring does not reveal the identifier of
 * each object over REST.
 */
@Configuration
public class RestConfiguration implements RepositoryRestConfigurer {

  /**
   * Configures the repository.
   *
   * @param config RepositoryRestConfiguration to configure REST end points
   * @param cors CorsRegistry to configure CORS mappings
   */
  @Override
  public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config,
      CorsRegistry cors) {
    config.exposeIdsFor(Student.class);
    config.exposeIdsFor(Module.class);
    config.exposeIdsFor(Grade.class);
  }

}
