1) PHASE 0- Systeminfo controller( udnerstanding swggaer+openAPi docs using @Operational, @ApiResponse, @ApiResponses, @Parameter, @Schema, @Content, @ExampleObject, @Tag, @Tags annotations)
 and wy constructor injection, using ENvironment to get the properties from application.yml file and using @Value annotation to get the properties from application.yml file.
 and using @ConfigurationProperties to get the properties from application.yml file.
 and using record after java 17 for dto
 till here we are able to get systeminfo controller with swagger docs and able to get the properties from application.yml file using Environment, @Value and @ConfigurationProperties annotations.
   Class annotations: @RestController, @RequestMapping, @Tag
   Property injection in constructor params: @Value("${key:default}")
   Arrays.asList(...) converts String[] to List<String>
  next Docker -> works om my machine, instead o fmanually installing postgres, kafka, redies etc directly on windows socker solves this by puttting each service along with its each runtime, libraries, config inside and sioalted ocntainer
   docker compose stop - stop all the containers
   docker compose down - stop and remove all the containers (network)
   docker compose down -v - stop and remove all the containers and their volumes (db data)
   Mental model: The container is the computer CPU/RAM; the volume is the external hard drive. Swapping the computer keeps your files—down -v formats the hard drive!
 next 2. Spring Boot Property Precedence (Why Env Vars Beat YAML!)

Spring Boot merges config from multiple places. Higher beats lower:

Command-line flags (--server.port=9090)
Environment variables (SERVER_PORT=9090) ← Docker & K8s inject secrets here!
application-{profile}.yml (e.g., application-prod.yml)
application.yml (shared defaults)
That's why the exact same .jar works on your laptop (dev), in CI (test), and on AWS/Kubernetes (prod) with zero code changes!
What Happens When You Run SpringApplication.run(...)?

When you start your app, 5 things happen in order:

Creates the IoC Container (ApplicationContext) — Spring's "object factory".
Component Scans com.incidentplatform and sub-packages (@RestController, @Service, @Repository, @Component).
Trap to remember: If you ever put a controller outside com.incidentplatform, Spring won't see it!
Runs Auto-Configuration — checks your classpath (e.g., "Oh, spring-boot-starter-web is here → configure Tomcat + Jackson + DispatcherServlet automatically!").
Wires dependencies via constructors (Dependency Injection).
Starts embedded Tomcat listening on port 8080.
next @WebMvcTest + MockMvc 

phase 1-