# Short Questions (Theory)

**1) @Component vs @Service vs @Repository**  
- `@Component`: generic Spring-managed bean.  
- `@Service`: specialization of `@Component` for service/business logic; makes intent clearer.  
- `@Repository`: specialization for persistence layer; also translates persistence exceptions to Spring's DataAccessException hierarchy.

**2) Spring Boot auto-configuration**  
Boot scans the classpath and your config and automatically configures beans (e.g., DataSource, MVC, Jackson) with sensible defaults. You can override by defining your own beans/properties.

**3) MyBatis vs Hibernate**  
- MyBatis: SQL-mapper—*you* write SQL and map results to objects (fine-grained control).  
- Hibernate (JPA): ORM—framework generates SQL from entities; faster to start, less SQL control.

**4) Dependency Injection in Spring Boot**  
Spring creates beans and injects required dependencies via constructor/field/setter injection (`@Component`, `@Service`, `@Repository`, `@Controller` and `@Autowired` / constructor injection).

**5) What is CORS and how to enable in Spring Boot?**  
CORS controls which origins can call your API from a browser. Enable with `@CrossOrigin` on controllers or via a global `WebMvcConfigurer`.

**6) How would you secure a REST API?**  
Use Spring Security: stateless JWT auth, HTTPS, validate/limit inputs, set CORS, rate-limit, handle errors, and least-privilege authorization.
