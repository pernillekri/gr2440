# Challenges.md

---

## Introduction

The PlantTracker project aimed to create a functional application to track plant care routines. We encountered two significant challenges during this project: implementing the REST API for server-client communication and seperating the persistence module. These tasks were particularly difficult due to a lack of examples as well as uncertainty around the project's required file structure.

---

## Challenge 1: Seperating the Persistence Module
One of our biggest challenges was realising midway through our project that we needed to implement the app's persistence as a separate module. We initially misunderstood the task requirements and decided against combination the persistence and core layers of the application as we previously had some difficulties with the refactoring process. This led to us building much of the app around the integrated module design, which made it difficult to adjust when we realised it resulted in some some circular dependencies and critical errors.

### Solutions Attempted
- **Research and inquiring:** We carefully reviewed the task requirements again and inquired with our teaching assistant to clarify the expectations for our modular design. We also asked for some advice when it came the the actual refactoring process.

- **Trial and error:** The process of separating the modules, was then largely based off of trial and error. Adjustments were made to how the core module accessed persistence features through method calls and the pom.xml files to establish a clearer interface.

### Lessons Learned
- **Importance of Modular Design:** This experience highlighted the importance of modularity, especially when handling layers with different responsibilities.
- **Understanding requirements upfront:** We were reminded of the importances of thoroughly understanding requirements before starting development. This can help minimize the potentially costly adjustments that could occur later on.
- **Adaptability:** Encountering this challenge midway taught us the importance of being adaptable and prepared to make structural changes when needed.
- **Dependency Management Awareness:** We gained more insight into handling dependencies and ensuring that modules communicate through better-defined interfaces.

---

## Challenge 2: Implementing the REST API (Server-Client Connection)

The second of our biggest challenges was setting up the REST API to allow communication between the client (frontend) and server (backend). We lacked understandable examples or templates, making it difficult to understand what the concepts were. This led to significant delays and confusion early on. Testing the server was especially challenging, as we struggled to find relevant sources for help.

### Solutions Attempted

- **Research:** We conducted research on REST API principles and standard client-server architecture by watching videos and looking at the examples provided in GitLab by the cource.
- **Trial and Error:** We tested multiple configurations of endpoints and HTTP request methods (GET,POST,DELETE,PUT etc.) to find a suitable setup.

### Lessons Learned

- **Understanding REST Principles:** Working through this challenge improved our understanding of REST concepts and HTTP methods.
- **Client-Server Structure Insight:** We gained insights into structuring projects for client-server interaction, including how to organize code for API calls and responses.
- **Problem-Solving under Uncertainty:** This challenge gave us insight into the importance of resourcefulness and independent problem-solving when clear examples or guidance aren’t available.
