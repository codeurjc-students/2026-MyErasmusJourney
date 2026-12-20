# MyErasmusJourney: A web application for sharing Erasmus experiences

![image](/logo.png)

## What is **MyErasmusJourney**?

**MyErasmusJourney** is a web application where students can share their Erasmus experiences, describing problems they faced, useful documentation, and memorable social events during their stay abroad.

It also serves as a discovery platform for future Erasmus students, allowing them to explore destinations, read real experiences, compare cities, and make informed decisions about their future mobility program.

In **Version 1.0.0**, the application brings together the basic functionality introduced in Version 0.1 and the improvements introduced in Version 0.2.0, while incorporating advanced features to enhance destination discovery and geographical exploration. Users can filter experiences by city, category, rating range and date, attach multimedia content to their experiences, update their profile pictures, and share experiences through external social networks such as WhatsApp and X. The application also provides dedicated city information pages, trending cities, interactive maps of Europe and individual cities, and geographical location features through city geocoding and experience address autocomplete. Furthermore, a destination ranking algorithm evaluates cities globally and by category, considering experience ratings, publication counts, category coverage and data reliability to help users compare and discover the most relevant destinations.

Authenticated users can manage their accounts, publish experiences, upload multimedia content and interact with posts through comments, while administrators can manage users, experiences, comments and cities, including previewing geographical locations before adding new destinations. The application is also containerized and distributed using Docker and Docker Compose, with automated testing and continuous integration and delivery workflows supporting the development and release process.

---

## 📸 Version 1.0.0

The following screenshots showcase some of the main functionalities available in Version 1.0.0, including the improvements introduced in previous versions and the new geographical features.

![image](/docs/images/advanced_functionalities/cities_map.png)

![image](/docs/images/advanced_functionalities/city_map.png)

![image](/docs/images/advanced_functionalities/city_ranking.png)

![image](/docs/images/advanced_functionalities/experience_address_autofill.png)

![image](/docs/images/advanced_functionalities/preview_city.png)

Version 1.0.0 marks the completion of the initial development of **MyErasmusJourney**, bringing together the core platform functionality and the additional features implemented throughout the project.

---

## 🎥 Version 1.0.0 Demo

The following video presents the main functionalities implemented in **MyErasmusJourney 1.0.0**, the first stable release of the application. It demonstrates the platform's features for the different types of users, with a voice-over explaining the functionality shown.

![video](./docs/videos/functionalities3.mp4)

Since its initial development, **MyErasmusJourney** has evolved through several iterations. Version 0.1.0 introduced the core functionality of the platform, including user registration and authentication, experience publication, comments and basic administration features. Version 0.2.0 built upon this foundation, incorporating further improvements and expanding the application's functionality.

Version 1.0.0 represents the first stable and complete release of the application. Among its main additions are several geographical features that enhance destination discovery. Administrators can preview a city's location on a map before adding it to the database. Users can explore all registered destinations through an interactive map of Europe, where each city marker displays its name and average rating and provides access to its detailed page.

Furthermore, experiences can be associated with precise geographical locations through an address autocomplete service. This information makes it possible to display the experiences published in a specific city on its interactive map. Finally, the application introduces a city ranking system that evaluates destinations globally and by category. The algorithm considers the number of published experiences, their average ratings and a reliability factor to calculate each city's score and determine its position in the ranking.

Although Version 1.0.0 marks the completion of the initial development stage, potential future improvements include email verification and the ability to reply to existing comments, alongside further enhancements to the platform's social interaction and destination discovery features.

---

## 🚧 Current Status

The application is currently in **Version 1.0.0 — First Stable Release**.

Building upon the basic functionality introduced in Version 0.1 and the improvements introduced in Version 0.2, the application now includes advanced features to improve experience discovery and destination exploration. These include interactive maps of European cities and their associated experiences, city location previews, address autocomplete, and a city ranking algorithm based on experience ratings, publication counts and reliability.

The application also includes automated tests and is packaged using Docker and Docker Compose, with a continuous delivery process for building and publishing application versions.

Development of **MyErasmusJourney** has been completed. The next development phase will focus on writing the final TFG report, documenting the system, analysing the tests, and presenting the results.

The current progress and task tracking of the project can be consulted in the following GitHub Projects board:

👉 [MyErasmusJourney Project Board](https://github.com/orgs/codeurjc-students/projects/42)

This board is used to manage tasks, track development progress, and monitor the current state of each feature (e.g., To Do, In Progress, Done).

---

## 🛠️ Version 1.0.0 Functionalities

Version 1.0.0 builds upon the functionality introduced in previous versions, adding new features to improve the discovery, exploration and sharing of Erasmus experiences and destinations.

### 👤 Unauthenticated Users

- **Create an account:** Users can create an account using their email, nickname and password.
- **Log in:** Users can authenticate using their email and password. Authentication is managed through a token stored in cookies.
- **Explore experiences:** Users can browse published experiences and filter them by city, category, minimum and maximum rating, and date.
- **Explore trending cities:** Users can discover popular destinations identified by the application's trending cities algorithm.
- **View city information:** Users can access information about a specific city, including related experiences and their average rating.
- **Explore the cities map:** Users can view an interactive map of Europe displaying all cities registered in the application. Each city marker provides access to its name, average rating and detailed city page.
- **Explore a city map:** Users can view an interactive map of a specific city, displaying the locations associated with experiences published there.
- **Explore the city ranking:** Users can compare destinations through a ranking calculated globally or by category. The algorithm considers the number of published experiences, their average ratings and a reliability factor to calculate each city's score.
- **Share experiences:** Users can share experiences through external social networks and applications, such as WhatsApp and X.
- **Filter experiences:** Users can filter experiences by city, category, minimum and maximum rating, and date.

### 🧑‍💻 Authenticated Users

Authenticated users have access to the features available to unauthenticated users, as well as the following account and content management capabilities:

- **Update user:** Users can update their own account information.
- **Update profile picture:** Users can upload or update their profile picture.
- **Delete user:** Users can delete their own account.
- **Post experience:** Users can create and publish experiences containing the information provided through the experience form.
- **Upload multimedia:** Users can attach multimedia files to their experiences.
- **Autofill experience address:** Users can use an address autocomplete service when entering the location of an experience.
- **Delete experience:** Users can delete experiences they have created.
- **Comment post:** Users can comment on any experience.
- **Delete comment:** Users can delete comments they have created.
- **Show user's posts:** Users can see their own published experiences from their account page.
- **Show user's comments:** Users can see their own comments from their account page.

### 👑 Administrators

Administrators have the additional permissions required to manage application content and users:

- **Update user:** Administrators can update user account information.
- **Delete user:** Administrators can delete users.
- **Delete experience:** Administrators can delete experiences.
- **Delete comment:** Administrators can delete comments.
- **Add city:** Administrators can add new cities to the application.
- **Preview city location:** Administrators can geolocate a city and preview its location on a map before adding it to the application.
- **Show user's posts:** Administrators can access users' published experiences.
- **Show user's comments:** Administrators can access users' comments.

For the complete and detailed list of functionalities, including their implementation status, see the [Functionalities](./docs/detailed_functionalities.md) documentation.

---

## ⚙️ Technologies

The application is implemented using the following main technologies:

- **Frontend:** React
- **Backend:** Spring Boot
- **Database:** MySQL
- **Authentication:** JWT-based authentication through cookies
- **API:** REST API
- **Containerization:** Docker and Docker Compose
- **Continuous Integration and Delivery:** GitHub Actions

### 🗺️ Complementary Technology

- **Interactive Maps and Geographical Visualization:** [MapLibre GL JS](https://maplibre.org/projects/gl-js/) is used to display interactive maps and geographical information. The maps use [OpenStreetMap](https://www.openstreetmap.org) data as their underlying geographic data source.

### 🔌 Additional Integrations

- **[Geoapify](https://www.geoapify.com/):** External API used for city geolocation and address autocomplete, allowing administrators to preview city locations before adding them to the application and authenticated users to select addresses when publishing experiences.

---

## 📚 Documentation

1. [Objectives](./docs/objectives.md)
2. [Methodology](./docs/methodology.md)
3. [Detailed Functionalities](./docs/detailed_functionalities.md)
4. [Functionalities](./docs/functionalities.md)
5. [Advanced Algorithms](./docs/advanced-algorithms.md)
6. [Entities](./docs/entities.md)
7. [User permits](./docs/user-permits.md)
8. [Web interface](./docs/website-prototype.md)
9. [Analysis](./docs/analysis.md)
10. [Changelog](./docs/changelog.md)
11. [AI Usage](./docs/ai_usage.md)
12. [Development Guide](./docs/development_guide.md)

---

## 🤖 Use of AI Tools

Artificial Intelligence tools have been used throughout the development of *MyErasmusJourney* as a support for software development and problem solving.

During **Phase 1**, AI tools were used mainly to support the definition and analysis of the application's functionality, user roles, entities, algorithms, navigation and interface design.

During **Phase 2**, AI tools were used to support the implementation of the project infrastructure, automated tests, frontend and backend architecture, REST API integration, code quality and Continuous Integration.

During **Phase 3**, AI tools were used to support the implementation and testing of the basic functionality, frontend and backend development, authentication, Docker and Docker Compose configuration, and Continuous Delivery and publication workflows.

During **Phase 4**, AI tools were used to support the implementation of intermediate and advanced functionality, including experience filtering, multimedia uploads, profile picture management, city information pages, interactive maps, geographical features, address autocomplete and the city ranking algorithm. They also supported the implementation and refinement of automated tests and the improvement of the application's architecture and code quality.

During **Phase 5**, AI tools were used to support the final improvements, testing and preparation of the first stable release, **Version 1.0.0**.

All AI-generated suggestions and code have been reviewed and validated by the developer, who remains responsible for the final implementation.

Detailed information about the use of AI tools, including the date, objective, tool, configuration and context of each use, is available in [AI_USAGE.md](./AI_USAGE.md).

---

## 👨‍💻 Author

This project is being developed as part of a Final Degree Project (TFG) in the Degree in Computer Engineering at ETSII - URJC.

- **Student:** Jaime Ochoa de Alda Cerdán
- **Supervisor:** Michel Maes Bermejo