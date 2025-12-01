Full Name: DAVID JOHN
Student ID: 101064210
Email: ZMAC606@live.rhul.ac.uk
Repository URL: https://gitlab.cim.rhul.ac.uk/zmac606/CS2800


Contents:

Section 1. Technical Description

Section 2. Technical Challenges

Section 3. Retrospective














Technical Description

My project is a student grade management project designed to allow students to register for modules and receive grades for their performance. This was built using a Spring Boot backend with a PostgreSQL h2 architecture database for storing student, module, registration and grade data. The front end interacts with the backend via the REST API and uses a CRUD repository to interact with the database. The project also contains testing code to ensure different test cases always work. Key entities in the system include Student, Module, Grade, and Registration, each of which has specific relationships to model the real-world data. Students can register for modules, and each module has a grading system where grades are assigned and stored.
My project is split into the main, resources and the test folders, with packages in each folder corresponding to their uses. I have the configuration package, controller package, exception package, model package and repository package in the main folder. The configuration package contains files SecurityConfig and RestConfig. The SecurityConfig class handles the security aspects of the application, such as disabling CSRF protection and enabling CORS, which allows the backend to accept requests. This makes the application more flexible in terms of communication between the client and server. The RestConfiguration class configures the exposure of object IDs in the REST API, allowing the ID of the Student, Module, and Grade entities to be included in the response when data is fetched.
The controller package includes the GradeController class, which is responsible for handling requests related to grades between the front-end and back-end services. It allows for new grades to be added for students in specific modules, by using the GradeRepository, StudentRepository and ModuleRepository to interact with the data. It defines a single POST endpoint that accepts student_id, module_code and score. The controller first retrieves the corresponding Student and Module objects based on the provided IDs, then creates a new Grade object, associates it with the student and module, and saves it to the database.
The exception package contains the NoGradeAvailableException, which handles the error message when an attempt is made to access a grade for a student, but there are no grades available. The NoRegistrationException class handles when there is an attempt to add a grade for a module that the student is not registered for.
The model package contains all the code that was written in CW1, which includes the Student, Grade, Module and Registration classes. I have changed these classes to better reflect their relationships by using @ManyToOne or @OneToOne, for example. The Student and Grade have a one-to-many relationship, as each student can have multiple grades. The Grade and Module have a many-to-one relationship, as many grades can be associated with a single module. The Student and Registration have a one-to-many relationship, as each student can have multiple registrations. The Registration and Module have a many-to-one relationship, as many registrations can reference the same module.
The repository package includes the GradeRepository, ModuleRepository, RegistrationRepository and StudentRepository, which all provide CRUD functionality and database queries for each entity.
The resources folder contains the schema.sql and application.properties. The application.properties contains configuration settings, like the server port and configures the H2 in-memory database, amongst other things. The schema.sql defines the database schema and the structure of my database tables.

Technical Challenges
Some challenges I encountered while coding this project include handling complex relationships between the entities. The project required complex relationships between Student, Grade, Module and Registration entities in the database. These relationships reflected real-world scenarios like a student registering for multiple modules. My task was to implement the relationships using appropriate annotations like @OneToMany in the classes and ensure that the database schema aligned with these relationships. To achieve this, I reviewed the UML diagram regarding the relationships between the different entities and their classes. Then, I updated the Student, Grade, Module and Registration classes with the necessary annotations. However, my implementation of the relationship between the Module and Student entities was wrong as they do not have an actual relationship with each other but are rather linked via the Grade entity. Therefore, I had to remove the list of modules initialized in the Student class and instead initialize a list of registrations and therefore had to change some of the methods in the Student class to reflect this. I also used schema.sql to further inform my decision on the relationships with the foreign key constraints. After testing all of this, the relationships were successfully implemented, allowing entities to interact with ease.
Another challenge that I faced was testing and correcting the GradeController logic. The GradeController was a critical part of my project that handled a lot of the backend response and logic. The task was to create a POST endpoint in the GradeController that retrieved the correct Student and Module, checked whether the student was registered for the module, created and saved a Grade object and returned the correct response to the user. To achieve this, I had to create multiple repository classes for each of the entities to fetch entity IDs, and I had to incorporate exception handling to prevent the application from crashing. I also had to ensure that a grade could only be added if the student was registered for the module, which meant using the Registration table to cross-reference the student registrations. All of this was made easier due to the GradeControllerTest class, which helped me test all use cases. The result after all of this meant that my GradeContoller successfully handled all requests while providing the right response.

Retrospective
In my opinion, the writing of tests went well as it ensured that the code I was writing worked and worked in all scenarios. It helped me identify edge cases, and mocking tools like MockMvc provided insight into how the endpoints behaved. I think that throughout the project, I problem-solved well, especially with the entity relationships, and my use of git ensured that everything was up to date, and I did everything according to the procedure. The use of issues I found was very helpful to make sure that everything I did was according to plan.
Some issues that I encountered were the logic of different relationships and the GradeController class, especially writing tests for that class. Also, the little errors were difficult to debug, and I found that thinking through everything beforehand made sure that these were minimised. For the future, I think that better planning beforehand would help, and especially, understanding the complex relationships between entities before starting would be very beneficial.  I also think that I should try and use better logic principles when coding to try and make my code more efficient.


