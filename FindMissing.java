 1. @SpringBootApplication

 Purpose: Combines three annotations (@EnableAutoConfiguration, @ComponentScan, @Configuration) for setting up Spring Boot applications.
   @EnableAutoConfiguration: Enables Spring Boot's autoconfiguration mechanism based on classpath and environment.
   @ComponentScan: Scans for Spring components (@Component, @Service, @Repository, etc.) in specified packages.
   @Configuration: Indicates that the class provides Spring configuration.

 2. @RestController

 Purpose: Combines @Controller and @ResponseBody; used for creating RESTful web services.
   @Controller: Handles HTTP requests and defines requesthandling methods.
   @ResponseBody: Serializes the return value directly to the HTTP response body.

 3. @RequestMapping, @GetMapping, @PostMapping, @PutMapping, @PatchMapping, @DeleteMapping

 Purpose: Maps HTTP requests to handler methods based on HTTP method (GET, POST, PUT, PATCH, DELETE) and URI path.
   @RequestMapping: Defines request mappings at class or method level.
   Others are shortcuts for specific HTTP methods (GET, POST, PUT, PATCH, DELETE).

 4. @RequestBody

 Purpose: Binds the HTTP request body to a method parameter.

 5. @ResponseBody

 Purpose: Directly returns the method's return value in the HTTP response body.

 6. @PathVariable

 Purpose: Extracts values from the URI path and binds them to method parameters.

 7. @RequestParam
 Purpose: Binds HTTP request parameters to method parameters.

 8. @Service, @Component, @Repository
 Purpose: Annotations for different types of Spring beans.
   @Service: Marks a class as a service bean in the business layer.
   @Component: Marks a class as a Springmanaged component or bean.
   @Repository: Marks a class as a repository bean for database operations.

 9. @Async
 Purpose: Indicates that a method should be executed asynchronously.

