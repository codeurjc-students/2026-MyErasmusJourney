# AI Usage

This document records the use of Artificial Intelligence throughout the development of this project.

All AI-generated outputs have been reviewed, understood and adapted before being incorporated into the project.

---

# Tool Information

| Property | Value |
|----------|-------|
| Primary Tool | ChatGPT / GitHub Copilot |
| Provider | OpenAI / GitHub |
| Models Used | GPT-5.5, Claude Haiku 4.5 |
| Usage mode | Conversational Chat / IDE Integration |
| Reasoning level | Standard |
| Agent mode | Enabled (IDE-integrated subagents) |
| IDE integration | VS Code GitHub Copilot |
| Plugins / Skills | create-agent, agent-customization |89-detailed-experience-page
| Subagents | Explore (codebase search & analysis) |
| MCP Servers | None |
| Context files | Repository structure, source code, build logs |

---

## 2026-12-17

### Phase
Phase 5 — Version 1.0: Advanced Features and Final Release

### Objective
Update and refine the project documentation to accurately reflect the functionalities implemented in MyErasmusJourney 1.0.0, including the destination ranking algorithm and the role-based access control system.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
ChatGPT was used to support the preparation and refinement of the technical documentation for the final release of MyErasmusJourney.

The assistance focused on the following tasks:

- Reviewing and updating the documentation of the destination ranking algorithm, describing its category rating adjustments, global rating calculation, standard deviation penalty, reliability coefficients, category coverage and final ranking score.
- Correcting the mathematical notation and formatting of the ranking algorithm's formulas to ensure proper rendering in Markdown.
- Updating the user permissions documentation to reflect the application's three roles: Anonymous User, Authenticated User and Administrator.
- Revising the access control summary and the basic, intermediate and advanced functionality tables to include the functionalities available in Version 1.0.0.

### Complements
None.

### Context Files
None. The existing documentation content and project implementation details were provided directly in the conversation.

### AI-assisted Development Files
None.

### Files Affected
Project documentation:
- Destination ranking algorithm documentation.
- User permissions and access control documentation.
- Basic, intermediate and advanced functionality summaries.

### Human Review
All documentation changes and AI-generated suggestions were reviewed by the developer to ensure consistency with the actual application functionality, implemented permissions and ranking algorithm. The developer remains responsible for the final documentation.

## 2026-10-16

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Improve the initialisation of example data, handle user profile images correctly, and improve multimedia resource handling and URL generation.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** 
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

**How it was used:**
- Reviewed the `DataInitializer` implementation, which uses application services to validate uploaded files, create entities, establish relationships and persist example data.
- Explored loading profile images from `resources/public` during initialisation by converting them into `MultipartFile` instances.
- Initially considered using `MockMultipartFile`, then explored a custom `ResourceMultipartFile` implementation after encountering a dependency-scope issue.
- Discussed cache invalidation when profile information or profile images change.
- Evaluated separating multimedia endpoints for user profile images and experience attachments to make resource retrieval clearer.
- Helped update the multimedia upload controller's `Location` response header so that it points to the corresponding experience multimedia endpoint: `/api/v1/multimedia/experiences/{id}`.
- Used `ServletUriComponentsBuilder` to construct the resource URL from the current request context and the generated multimedia identifier.

**Complements:**
None.

**Context Files:**
None.

**AI-assisted Development Files:**
None.

**Files Affected:**
- `DataInitializer`.
- Multimedia upload controller.
- Multimedia resource handling and URL generation.
- User profile image initialisation and caching considerations.

**Human Review:** The developer reviewed the proposed implementation approaches and adapted the solutions to the existing services, dependencies and REST API structure.


## 2026-12-14

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Update and modernise the project's backend and frontend dependencies, review backend test compatibility and ensure that the application continues to build and run correctly with the updated technology stack.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** 
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

**How it was used:**

- Helped review and update the backend `pom.xml`, including the Spring Boot version, Java compatibility and testing dependencies.
- Reviewed the backend dependency configuration, including Spring Boot 4.2.0, Testcontainers 2.0.5, REST Assured 7.0.0, Selenium 4.55.0, Maven Surefire 3.6.1 and JaCoCo 0.8.16.
- Assisted with reviewing the backend automated tests and their compatibility with the updated dependencies and framework versions.
- Analysed Java version compatibility issues. The backend remained on Java 21 because Java 27 and IntelliJ were not correctly recognising Java records in the development environment.
- Reviewed the frontend monorepo dependency configuration, covering both the `web` and `shared` packages.
- Helped update the frontend dependencies to compatible versions, including React 19.2.6, React DOM 19.2.6, Vite 8, TypeScript 6 and Vitest 4.
- Assisted with updating pnpm to version 11.29.1 and Vitest to version 4.1.12.
- Investigated the security audit results and identified a remaining moderate vulnerability in Terser 5.48.0, introduced transitively through Vite 8.4.2.
- Proposed using pnpm overrides to update the transitive Terser dependency without directly modifying the dependency declarations of the affected packages.
- Reviewed the database schema management strategy. Discussed introducing Flyway migrations alongside Hibernate's `validate` mode as a future production-oriented approach, while retaining the existing local development configuration.
- Helped assess the risks of introducing database migrations into an application with an existing production database, including the need to verify the existing schema before enabling Flyway.

**Complements:**
None.

**Context Files:**
- Backend `pom.xml`.
- Frontend root `package.json`.
- `frontend/web/package.json`.
- `frontend/shared/package.json`.
- pnpm workspace configuration.
- Existing backend database configuration.

**AI-assisted Development Files:**
None.

**Files Affected:**
- Backend `pom.xml`.
- Backend automated test configuration and related test files.
- Frontend root `package.json`.
- `frontend/web/package.json`.
- `frontend/shared/package.json`.
- pnpm lockfile.
- Frontend dependency configuration and overrides.

**Human Review:** The developer reviewed and applied the dependency updates. The frontend tests, production build and application execution were successfully verified after the updates. The pnpm version was updated to 11.29.1 and Vitest to 4.1.12.

The frontend security audit was reduced to one remaining moderate vulnerability associated with the transitive Terser 5.48.0 dependency.

The backend remained on Java 21 due to compatibility issues encountered with Java 27. The database migration strategy was discussed, but Flyway was not activated and the existing database configuration was not changed as part of this work.

## 2026-12-06

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Define the final approach for representing experience addresses using Geoapify's geolocation data.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- **DTO design:** Assistance was provided to evaluate the location information required by the application. The final DTO structure was defined with five fields:
  - `address`
  - `city`
  - `country`
  - `latitude`
  - `longitude`
- **Address generation strategy:** Different approaches to using Geoapify's `formatted` field versus constructing an address from individual structured fields were analysed. The decision was to generate a custom address using the structured location information instead of relying directly on `formatted`.
- **Fallback strategy:** Geoapify's `formatted` field will only be used as a fallback when the custom address cannot provide a sufficiently useful result. If the fallback is also unavailable, the location will be discarded. The `formatted` value will not be mixed with the structured fields to complete a partially generated custom address.
- **Backend responsibility:** It was decided that address construction should take place in the backend rather than the frontend. This ensures that the same location representation can be used by both the web and mobile applications.
- **Structured data preservation:** The city and country will remain separate fields so that experiences can be associated with the corresponding `City` entity. The original latitude and longitude values will also be preserved for geographical operations.

**Complements:**
- The decision establishes a consistent location representation independent of the frontend client.
- It separates the human-readable address from the structured information required by the application's domain model.

**Context Files:**
- Geoapify autocomplete integration.
- Experience location DTO and data model.

**AI-assisted Development Files:**
- Location DTO design.
- Backend address construction and fallback strategy.

**Files Affected:**
- Backend location DTOs and address processing logic, as applicable.

**Human Review:** The developer evaluated the alternatives and made the final architectural decision regarding the DTO structure, address generation, fallback behaviour and responsibility of the backend.

## 2026-12-05

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Define the required location information returned by Geoapify autocomplete to support accurate experience geolocation.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- **Geoapify autocomplete requirements:** Assistance was provided to define and review the information that must be obtained from Geoapify when a user selects a location through the autocomplete functionality.
- **Location data completeness:** The required fields were established to ensure that the selected location contains all the information needed by the application:
  - Municipality.
  - Province.
  - Country.
  - Street.
  - Latitude and longitude.
  - Neighbourhood.
- **Data validation criteria:** The autocomplete result must provide all the required information. The developer specified that the data completeness requirement is 100%, rather than allowing partially populated location results.

**Complements:**
- The requirements were defined in the context of the updated experience geolocation model.
- The selected location data will support the association between experiences and cities, as well as the geographical representation of experiences.

**Context Files:**
- Geoapify autocomplete integration.
- Experience location and geolocation data model.

**AI-assisted Development Files:**
- Geoapify location data requirements and validation criteria.

**Files Affected:**
- Location autocomplete and validation logic, as applicable.

**Human Review:** The developer established the mandatory location fields and the requirement that all of them must be available before accepting an autocomplete result.

## 2026-12-04

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Adapt experience location data to the new geolocation model, update existing test data and review the security implications of automatic city creation.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- **Experience location data:** Assistance was provided to adapt the existing `ExperienceFormDTO` to the new geolocation requirements.
- **Dummy data adaptation:** The 36 existing experience dummy-data entries were rewritten to use realistic street addresses in their corresponding cities. The `location` field was populated, while `latitude` and `longitude` were left as `null`, preserving the original experience content and categories.
- **Automatic city creation security:** Potential security risks associated with automatically creating cities during experience publication were discussed. Different protective measures were analysed, including signed location tokens, request limits, validation, duplicate detection and moderation.
- **Security scope decisions:** Advanced security mechanisms, such as HMAC signatures, replay protection, advanced rate limiting and abuse monitoring, were postponed to versions 1.1/1.2. The current implementation will continue with basic validation measures.

**Complements:**
- The dummy data was adapted to match the updated experience location model.
- The security discussion helped define the scope of the current TFG version and separate essential validations from future improvements.

**Context Files:**
- `ExperienceFormDTO` and the experience location model.
- Existing experience dummy data.

**AI-assisted Development Files:**
- Adapted experience dummy-data entries.
- Location-related DTO changes and validation design discussions.

**Files Affected:**
- Backend experience DTOs and related dummy data, as applicable.

**Human Review:** The developer reviewed the proposed changes and determined which security measures would be included in the current version and which would be postponed.

## 2026-12-02

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Improve the experience filtering interface and create a visual empty state for searches that return no results.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- **Filter management:** Assistance was provided to improve the editing and clearing behaviour of experience filters. This included using controlled form inputs to allow users to modify filter values before applying them, handling numeric values correctly in TypeScript, and ensuring that the selected city and other filter values behaved as expected.
- **Filter interface improvements:** Suggestions were provided to arrange the filter action buttons on a single row, replace the Clean Filters text with a trash icon, and improve the responsive layout of the pagination controls.
- **Empty-state illustration:** An illustration was generated for the experience search page when no experiences match the selected filters. The design follows the application's visual identity, using its blue colour palette, yellow accents and Erasmus/travel-inspired elements.
- **Empty-state message:** The illustration incorporates the selected message: *"Some journeys are yet to be told... Maybe yours will be the first!"*

**Complements:**
- The filter changes were based on the existing shared Filter component and the `ExperienceFilters` type.
- The empty-state illustration was designed to encourage users to share their own Erasmus experiences.

**Context Files:**
- Existing React frontend components and filtering logic.
- MyErasmusJourney visual identity and colour palette.

**AI-assisted Development Files:**
- Experience filtering interface.
- Empty-state illustration for filtered experiences.

**Files Affected:**
- Frontend filter components and related styling.
- Experience search page assets.

**Human Review:** The developer reviewed the proposed changes and generated illustration, adapting and integrating them into the application as appropriate.

## 2026-11-30

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Implement the React component for the city ranking feature and develop its corresponding unit tests.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Assisted with the implementation of the **City Ranking React component**, responsible for displaying the city ranking functionality in the frontend.
- Helped structure the component and integrate it into the existing React application.
- Provided guidance on the component's rendering logic and presentation of ranking information.
- Assisted with the development of unit tests using **Vitest** to verify the component's behaviour.
- Helped define test scenarios to validate the component's rendering and functionality.
- Reviewed the testing approach to ensure the component was adequately covered by automated unit tests.

**Complements:** AI assistance was used as a programming assistant for React component development, test design and debugging. The developer reviewed, adapted and integrated the proposed implementation and tests into the project.

**Context Files:**
- Existing React frontend architecture.
- City ranking algorithm and ranking data.
- Existing frontend unit testing setup using Vitest.

**AI-assisted Development Files:**
- City Ranking React component.
- City Ranking component unit tests.

**Files Affected:**
- Frontend city ranking component.
- Frontend Vitest unit tests.

**Human Review:** The developer reviewed the component implementation, adapted it to the project's frontend architecture and implemented and validated the corresponding unit tests.

## 2026-11-29

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Prepare test cases for the city ranking algorithm using representative example data and expected results.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Assisted with preparing representative example data to test the city ranking algorithm.
- Generated hypothetical scenarios involving cities with different numbers of experiences and average ratings.
- Provided example input data covering different ranking situations and combinations of algorithm parameters.
- Calculated the expected ranking results for the proposed test scenarios according to the algorithm's criteria.
- Helped identify cases that could be used to verify the algorithm's behaviour, including comparisons between cities with different publication counts and ratings.
- Provided expected outputs that the developer could use as a reference when implementing the automated tests.

**Complements:** AI assistance was used to generate test fixtures, hypothetical input data and expected results for the city ranking algorithm. The developer subsequently implemented the tests and used the proposed expected results as a reference for validation.

**Context Files:**
- City ranking algorithm implementation and requirements.
- Ranking criteria defined for MyErasmusJourney.

**AI-assisted Development Files:**
- City ranking algorithm unit tests.
- Example test data and expected results.

**Files Affected:**
- Backend city ranking algorithm tests.
- Test fixtures and example datasets.

**Human Review:** The developer reviewed the example datasets and expected ranking results and implemented the corresponding automated tests.

## 2026-11-26

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Update the frontend testing workflow in GitHub Actions to support automated tests involving MapLibre maps and WebGL.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Assisted with updating the GitHub Actions workflow responsible for running frontend tests.
- Investigated the requirements for running MapLibre map tests in the GitHub Actions environment, particularly those requiring WebGL support.
- Helped configure the test environment to support WebGL rendering in the browser used by the automated frontend tests.
- Discussed the configuration required to enable WebGL-related browser capabilities in GitHub Actions so that MapLibre maps could be tested without replacing the real map implementation with a mock.
- Provided guidance on configuring the browser and CI environment to ensure that map-related tests could run in the automated workflow.

**Complements:** AI assistance focused on CI configuration, browser capabilities and troubleshooting WebGL support for MapLibre frontend tests. The workflow modifications and final configuration were reviewed and applied by the developer.

**Context Files:**
- GitHub Actions frontend testing workflow.
- Frontend integration and system test configuration.
- MapLibre integration.

**AI-assisted Development Files:**
- GitHub Actions frontend testing workflow.
- Frontend test configuration.

**Files Affected:**
- GitHub Actions workflow files.
- Frontend testing configuration.

**Human Review:** The developer reviewed the proposed CI configuration and validated the changes through the GitHub Actions workflow.

## 2026-11-24

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release


**Objective:** Investigate CI integration test failures related to MapLibre and WebGL2, and improve the MyErasmusJourney application logo.

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Update the frontend testing workflow in GitHub Actions to support automated tests involving MapLibre maps and WebGL.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped investigate failures in the frontend integration tests executed by GitHub Actions, focusing on the incompatibility between Firefox and MapLibre's WebGL2 requirements in the CI environment.
- Analysed the CI test results, identifying 5 failing integration tests out of 219, while the remaining 214 tests passed.
- Identified the affected test files: `CitiesForm.test.tsx`, `Cities.test.tsx` and `DetailedCity.test.tsx`.
- Proposed using Chromium with SwiftShader to provide WebGL2 support in the CI environment, while keeping the real MapLibre maps enabled in integration tests instead of replacing them with mocks.
- Suggested the required browser, graphics dependencies, environment configuration and workflow adjustments to improve compatibility with the CI environment.
- Reviewed the local integration test results, which were successfully passing, and confirmed that the unit tests had no reported failures.
- Edited the MyErasmusJourney logo by removing the slogan "Share your experience. Inspire others.", enlarging the application name to better use the available space and preserving the transparent background and existing decorative elements.
- Generated the revised logo while keeping the requested visual elements unchanged apart from the specified text modifications.

### Complements
None.

### Context Files
- Existing MyErasmusJourney logo image provided for editing.
- GitHub Actions CI test results.
- Frontend integration test configuration and MapLibre-related test context.

### AI-assisted Development Files
None.

### Files Affected
- GitHub Actions CI workflow and frontend integration test configuration (investigated; proposed changes).
- `CitiesForm.test.tsx`.
- `Cities.test.tsx`.
- `DetailedCity.test.tsx`.
- MyErasmusJourney logo image.

### Human Review
The developer reviewed the CI test results and confirmed that the local integration tests passed. The proposed CI changes were intended to preserve the real MapLibre implementation and were subject to developer review and validation. The revised logo was reviewed by the developer and approved.

## 2026-11-06

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Improve the integration of MapLibre into the React frontend and implement the map component required by MyErasmusJourney.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Assisted with the implementation and correction of the React `MapComponent` responsible for displaying interactive maps using MapLibre.
- Provided guidance on configuring the MapLibre worker to ensure the map library works correctly in the Vite environment.
- Adapted the component to load the customized map style from the local public directory using the `/map-styles/my-erasmus-map-mixed.json` path.
- Reviewed the use of React effects to manage map initialization and updates throughout the component lifecycle.
- Improved marker management and cleanup to avoid leaving duplicated markers when the map or its data changes.
- Discussed the implementation of different marker types through the `markerType` property, including popup, circle and pin markers.
- Assisted with the integration of popup interactions and marker behaviour.
- Adjusted the component's responsive Tailwind CSS sizing to ensure that the map adapts correctly to its container and different screen sizes.

**Complements:** The AI was used as a programming assistant to improve the React and MapLibre integration, review component lifecycle management and resolve implementation issues.

**Context Files:**
- Existing React frontend implementation.
- Customized MapLibre style JSON files.
- MyErasmusJourney map design requirements.

**AI-assisted Development Files:**
- `MapComponent`

**Files Affected:**
- React map component.
- Frontend map styling and configuration.

**Human Review:** The developer reviewed and integrated the proposed changes into the frontend, checking that the component followed the project's architecture and visual requirements.

## 2026-11-05

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Customize the MapLibre map style to match the visual identity of MyErasmusJourney and improve the readability of geographical elements.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Assisted with the customization of the map style JSON exported from Maputnik.
- Analysed the existing map style, which contained 111 layers, and the screenshots provided by the developer to identify visual improvements.
- Generated an adjusted map style, `mapStyles_MyErasmusJourney_ajustado.json`, modifying the appearance of geographical elements such as terrain, roads, highways, buildings, bridges, labels and points of interest.
- Created an alternative Figma-inspired style, `mapStyles_MyErasmusJourney_Figma.json`, removing country labels to reduce visual clutter and achieve a cleaner appearance.
- Compared the different style alternatives to maintain the original colour palette while improving the presentation of borders and labels.
- Discussed how to load the customized JSON style from the frontend's public directory and how to make the map adapt to different screen sizes.

**Complements:** The AI was used to analyse, modify and generate MapLibre style configurations based on the developer's visual requirements and reference screenshots.

**Context Files:**
- Original Maputnik-exported map style JSON.
- Screenshots of the map in different urban areas.
- MyErasmusJourney map design references.

**AI-assisted Development Files:**
- `mapStyles_MyErasmusJourney_ajustado.json`
- `mapStyles_MyErasmusJourney_Figma.json`

**Files Affected:**
- `frontend/web/public/map-styles/`

**Human Review:** The developer tested the generated JSON styles in the application and reviewed their appearance to determine whether they matched the intended design.

## 2026-11-02

**Phase:** Phase 5 — Version 1.0: Advanced Features and Final Release

**Objective:** Integrate Geoapify into the backend to provide geolocation and location autocomplete services, while ensuring the API key remains protected, and implement unit tests for the new functionality.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Assisted with the integration of **Geoapify** as the geolocation provider for MyErasmusJourney.
- Explored the use of Geoapify endpoints to support:
  - City geolocation, retrieving latitude and longitude from a city's name.
  - Location autocomplete for experience locations.
- Discussed how to protect the Geoapify API key by keeping external API requests on the backend rather than exposing the key in the frontend.
- Designed the backend `MapService` implementation and discussed different approaches to processing Geoapify responses, including using Jackson's `JsonNode` to extract the required coordinates.
- Defined the `LocationDTO` to represent geographical coordinates using `Double` fields for latitude and longitude.
- Assisted with the implementation of unit tests for the `geoLocateCity` method.
- Provided guidance on configuring `MockRestServiceServer` to mock HTTP requests performed through Spring's `RestClient`.
- Helped resolve testing and compilation issues involving `ReflectionTestUtils`, Jackson 3 imports, Spring Boot 4 compatibility and Mockito's `any()` matchers.

**Complements:** The AI was used as a technical assistant for API integration, backend design, response processing and automated testing. Implementation decisions and the resulting code were reviewed by the developer.

**Context Files:**
- Existing Spring Boot backend implementation.
- Geoapify API documentation.

**AI-assisted Development Files:**
- `MapService`
- `LocationDTO`
- Unit tests for `MapService`

**Files Affected:**
- Backend map service implementation.
- Backend DTOs.
- Backend unit tests.

**Human Review:** The developer reviewed the proposed implementation, adapted it to the project's architecture and worked through the resulting compilation and testing issues.

## 2026-10-31

**Phase:** Phase 4 — Version 0.2: Intermediate Functionality and Deployment

**Objective:** Update the project documentation to describe the implemented trending cities algorithm and provide access to the deployed application.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Expanded the documentation of the **Trending Cities** functionality, incorporating the algorithm's criteria:
  - Number of experiences published during a recent period (7–14 days).
  - Growth rate of new publications compared with previous periods.
  - Recent user activity associated with each destination.
- Clarified how these criteria are used to identify destinations experiencing increased activity and determine their position in the Trending Cities section.
- Updated the **Deployment** section of the README to include the public URL of the deployed application.
- Added a direct link to the running application and identified it as the live application, distinguishing it from the Docker Hub repository where the application artifacts are published.

**Complements:** The AI was used to improve the clarity, structure and wording of the existing Markdown documentation. No new application functionality was implemented.

**Context Files:**
- Existing project README documentation.
- User-provided deployment URL.

**AI-assisted Development Files:**
- `README.md`

**Files Affected:**
- `README.md`

**Human Review:** The proposed documentation was reviewed by the developer, who provided the algorithm criteria and deployment URL and validated the resulting descriptions.

## 2026-10-30

**Phase:** Phase 4 — Version 0.2: Intermediate Functionality and Deployment

**Objective:** Deploy the application infrastructure to Microsoft Azure and establish communication between the application container and the database.

**Tool:** ChatGPT

**Version:** GPT-6

**Configuration:** Conversational assistance.

**How it was used:**
- Assisted with the deployment of the MyErasmusJourney application infrastructure on **Microsoft Azure**.
- Provided guidance on provisioning and launching the MySQL database in Azure.
- Assisted with configuring the Docker application container to connect to the database deployed in Azure.
- Helped identify and configure the connection parameters required for communication between the application and the database, including the database host, name, credentials and connection settings.
- Provided troubleshooting assistance during the deployment process to resolve configuration and connectivity issues.

**Complements:** The AI was used as a technical assistant to guide the Azure deployment process, configure the database connection and troubleshoot infrastructure-related problems. The deployment configuration and final decisions were reviewed and carried out by the developer.

**Context Files:**
- Docker configuration files.
- Spring Boot application configuration.

**AI-assisted Development Files:**
- Docker Compose configuration.
- Backend application configuration.

**Files Affected:**
- Deployment configuration files.
- Azure deployment configuration.

**Human Review:** The developer performed the deployment and verified the connection between the application container and the database.

## 2026-10-21

### Phase
Phase 4 — Version 0.2: Intermediate Functionality and Deployment

### Objective
Review and correct experience date validation to prevent future dates while allowing experiences dated today.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Analysed the experience date validation logic, which rejected dates later than the current instant.
- Identified the distinction between comparing a selected calendar date with the current timestamp and comparing calendar dates.
- Recommended normalising both the selected experience date and today's date to midnight before comparing them.
- Helped clarify the intended validation rule: dates after today should be rejected, while today's date should remain valid.
- Reviewed the user-facing validation message: `"The experience cannot have a date after today"`.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- Experience date validation logic.
- Experience form validation and its associated feedback message.
- Related frontend tests, if updated as part of the implementation.

### Human Review
The developer reviewed the suggested date comparison approach against the intended application behaviour. The implementation and associated tests should be verified to ensure that today's date is accepted and future dates are rejected.

## 2026-10-20

### Phase
Phase 4 — Version 0.2: Intermediate Functionality and Deployment

### Objective
Improve the unit tests for frontend services and analyse the code coverage report generated by Vitest and V8.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped establish a testing strategy that centralises common HTTP request behaviour in `BasicService` tests while testing only service-specific logic and delegation in individual service tests.
- Reviewed test scenarios for GET, POST, PUT and DELETE requests, including response parsing, empty `204 No Content` responses and `ApiError` status codes and messages.
- Helped identify the need to test multipart form submissions in multimedia and user profile image services.
- Analysed the V8 coverage report, which showed 83.11% statement coverage overall.
- Identified uncovered delegation methods in `experience.service.ts` and `user.service.ts`.
- Discussed which service methods required additional tests, including experience retrieval, category retrieval, experience creation and deletion, comment operations, user registration, user retrieval, user updates and user deletion.
- Helped distinguish between testing common HTTP infrastructure once and testing the service-specific behaviour that each service adds.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `BasicService` unit tests.
- `experience.service.ts` and its unit tests.
- `user.service.ts` and its unit tests.
- Multimedia service unit tests.
- User profile image service unit tests.

### Human Review
The developer reviewed the proposed test strategy against the existing service architecture and V8 coverage results. The aim was to improve coverage without duplicating tests for behaviour already covered by `BasicService`.


## 2026-10-19

### Phase
Phase 4 — Version 0.2: Intermediate Functionality and Deployment

### Objective
Reduce duplicated HTTP request handling across frontend services by extracting reusable operations into a shared basic service.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Reviewed repeated GET, POST, PUT and DELETE request-handling code in the shared frontend services, particularly those related to users, experiences and cities.
- Proposed a `createBasicService` abstraction exposing reusable `getMethod`, `postMethod`, `putMethod` and `deleteMethod` operations.
- Examined how the shared methods could reuse the existing response-handling logic while preserving the API client's cookie handling, JSON serialization and `FormData` support.
- Identified an existing issue in which `deleteMethod` called `api.get` instead of the appropriate DELETE operation.
- Established that service-specific methods should remain responsible for additional behaviour, such as status checks, multipart requests, filtering, pagination, non-JSON responses or other custom logic.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- Shared frontend basic service.
- Shared API client and response-handling logic.
- User, experience and city services.

### Human Review
The proposed abstraction was reviewed in relation to the existing service architecture. The agreed design was to centralize common HTTP request and response handling while retaining service-specific logic wherever required. The final implementation status was not confirmed in this interaction.

## 2026-10-18

### Phase
Phase 4 — Version 0.2: Intermediate Functionality and Deployment

### Objective
Improve multimedia playback in experience details and refine frontend tests for rendering images and videos.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Investigated why videos retrieved successfully from the API could be opened directly in the browser but did not play correctly in the application's video element.
- Reviewed possible adjustments to the HTML `<video>` element, including enabling playback controls and using `preload="metadata"`.
- Identified the need to verify the response's `Content-Type` and consider authentication requirements when loading multimedia resources.
- Refined frontend test assertions for experience multimedia by counting images and videos according to their `contentType`.
- Proposed using the number of multimedia items in `experience.multimedia` to determine the expected number of rendered elements, with image queries based on their accessible role and video queries using a dedicated test identifier.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- Experience detail multimedia rendering.
- Frontend tests for experience images and videos.

### Human Review
The proposed changes and assertions were reviewed against the existing multimedia structure and testing approach. The suggested video adjustments were recommendations for further investigation; their implementation was not confirmed during this interaction.

## 2026-10-16

### Phase
Phase 4

### Objective
Improve the initialisation of example data, handle user profile images correctly, and improve multimedia resource handling and URL generation.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Reviewed the `DataInitializer` implementation, which uses application services to validate uploaded files, create entities, establish relationships and persist example data.
- Explored loading profile images from `resources/public` during initialisation by converting them into `MultipartFile` instances.
- Initially considered using `MockMultipartFile`, then explored a custom `ResourceMultipartFile` implementation after encountering a dependency-scope issue.
- Discussed cache invalidation when profile information or profile images change.
- Evaluated separating multimedia endpoints for user profile images and experience attachments to make resource retrieval clearer.
- Helped update the multimedia upload controller's `Location` response header so that it points to the corresponding experience multimedia endpoint: `/api/v1/multimedia/experiences/{id}`.
- Used `ServletUriComponentsBuilder` to construct the resource URL from the current request context and the generated multimedia identifier.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `DataInitializer`.
- Multimedia upload controller.
- Multimedia resource handling and URL generation.
- User profile image initialisation and caching considerations.

### Human Review
The developer reviewed the proposed implementation approaches and adapted the solutions to the existing services, dependencies and REST API structure.

## 2026-10-12

### Phase
Phase 4

### Objective
Develop and debug integration tests for `DetailedExperiencePage` using the real API services.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped review integration tests for `DetailedExperiencePage` using the real API services, an authenticated user and React Router's `MemoryRouter`.
- Assisted with test scenarios for loading and displaying an experience, handling missing experiences and errors, and navigating to the appropriate routes.
- Helped test the sharing functionality, including the generated URL, the encoded WhatsApp message, clipboard copying and closing the share dialog.
- Investigated difficulties mocking browser APIs such as `navigator.clipboard` and `window.open` in the Vitest environment.
- Suggested defining the clipboard mock explicitly, spying on `window.open` and centralising the logic for opening the share dialog to simplify testing.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `DetailedExperiencePage` integration tests.
- `DetailedExperiencePage.tsx`.
- `ShareDialog` component.
- Browser API mocks used in the frontend tests.

### Human Review
The developer reviewed the proposed test changes and debugging approaches. The available conversation does not confirm the final outcome of all integration tests.

## 2026-10-11

### Phase
Phase 4

### Objective
Implement the detailed experience page's sharing functionality and develop unit tests for the share dialog.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped review the implementation of `DetailedExperiencePage`, including experience information, category labels and colours, ratings, comments and the share dialog.
- Assisted with diagnosing TypeScript errors involving dialog components, labels, inputs and the `Label.htmlFor` property.
- Helped distinguish between incompatible component API patterns and correct component imports.
- Assisted with implementing social sharing functionality, including generating a share link and preparing a WhatsApp message with URL-encoded text and line breaks.
- Helped style the share dialog consistently with the application's existing `AlertDialog` components.
- Suggested approaches for adding social sharing options for WhatsApp, Instagram and X/Twitter.
- Helped prepare unit tests for `ShareDialog` using Vitest and React Testing Library, covering dialog visibility, closing, clipboard operations, social sharing, the Web Share API fallback and toast notifications.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `DetailedExperiencePage.tsx`.
- `ShareDialog` component.
- Share dialog unit tests.
- Related UI component imports and social sharing handlers.

### Human Review
The developer reviewed and integrated the suggested code changes. The available conversation does not establish that every proposed test passed or that all social sharing options were fully validated.

## 2026-10-09

### Phase
Phase 4

### Objective
Improve the city page layout and investigate a failure in the Selenium end-to-end test for publishing experiences with multimedia attachments.

### Tool
ChatGPT

### Version
GPT-6

### Configuration
- Model: GPT-6
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped adjust the responsive Tailwind CSS layout of `CityPage`, including the dimensions of the experiences panel and the empty-state container.
- Assisted with incorporating the city's average rating into the experiences panel, reusing the rating calculation logic from `DetailedExperiencePage`.
- Helped investigate the Selenium E2E test `testPostingExperienceWithMultimedia`, which failed while uploading multimedia files.
- Analyzed a MySQL error indicating that a packet of approximately 9.98 MB exceeded the configured 1 MB `max_allowed_packet` limit.
- Suggested checking the uploaded file size, the effective MySQL packet limit, the database connection and the actual database schema to identify the cause of the upload failure.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `CityPage`.
- Selenium E2E test `testPostingExperienceWithMultimedia`.
- Test multimedia resources under `src/test/resources/public`.
- MySQL and multimedia upload configuration under investigation.

### Human Review
The developer evaluated the proposed layout changes and debugging steps against the existing application. The available conversation does not confirm that the MySQL upload issue was fully resolved.

## 2026-10-04

### Phase
Phase 3 — Basic Functionality and Docker

### Objective
Fix and improve frontend tests for multimedia file uploads in the experience creation form.

### Tool
ChatGPT

### Version
GPT-5.6 Luna

### Configuration
- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped diagnose an issue in the `ExperienceFormPage` unit test where `FormData(form).getAll("multimedia")` returned an empty-name `File` instead of the files selected through the file input.
- Analyzed the difference between the browser behavior and the Vitest/jsdom test environment.
- Proposed reading the selected files directly from the `HTMLInputElement.files` property while continuing to use `FormData` for the remaining form fields.
- Helped validate the test scenarios for no multimedia files, valid image/video uploads and unsupported files.
- Assisted in distinguishing the frontend test-environment issue from the separate `415 Unsupported Media Type` response returned by the real API during integration testing.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `frontend/web/tests/unit/pages/ExperienceFormPage.test.tsx`.
- `ExperienceFormPage`.
- `frontend/web/tests/exampleMultimedia/experienceExampleImage.jpg`.
- `frontend/web/tests/exampleMultimedia/experienceExampleVideo.mp4`.
- `frontend/web/tests/exampleMultimedia/unsupportedFile.txt`.

### Human Review
The proposed unit-test fix was implemented and verified by the developer. The unit tests successfully handled the multimedia scenarios. The remaining `415` response from the real API was identified as a separate integration issue, since the same JPG and MP4 files work correctly through the production application.

## 2026-10-01

### Phase
Phase 3 — Basic Functionality and Docker

### Objective
Evaluate the design of the multimedia model and its relationships with users and experiences.

### Tool
ChatGPT

### Version
GPT-5.6 Luna

### Configuration
- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped analyze the design of the multimedia entity.
- Discussed the common attributes shared by multimedia resources, including an identifier, file data and content type.
- Evaluated the relationships between multimedia resources and experiences.
- Evaluated the relationship between multimedia resources and user profile images.
- Discussed the possibility of introducing an abstraction or inheritance mechanism to avoid duplicating common multimedia-related attributes and logic.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- Multimedia entity design.
- User profile image model.
- Experience multimedia model.

### Human Review
The design alternatives were reviewed by the developer and evaluated against the existing entity relationships and project requirements.

## 2026-09-29

### Phase
Phase 3 — Basic Functionality and Docker

### Objective
Fix frontend integration tests related to error handling and Sonner toast notifications.

### Tool
ChatGPT

### Version
GPT-5.6 Luna

### Configuration
- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped diagnose frontend test failures caused by Sonner and the missing `window.matchMedia` implementation in the test environment.
- Proposed the required `window.matchMedia` mock in `tests/vitest.setup.ts`.
- Helped configure the Vitest setup file through `vitest.config.ts`.
- Helped fix the city duplicate integration test by matching the test expectations to the application's actual error handling.
- Updated the test to spy on `toast.warning` and verify the `"City already exists"` message.
- Helped distinguish between `toast.warning` and `toast.error` according to the `ApiError` status handling implemented in `CityFormPage`.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `CityFormPage`.
- City form integration tests.
- `tests/vitest.setup.ts`.
- `vitest.config.ts`.

### Human Review
The proposed changes were tested by the developer against the frontend test suite and adjusted to match the actual behavior of the application.

## 2026-09-25

### Phase
Phase 3 — Basic Functionality and Docker

### Objective
Prepare representative example data for the application to support demonstration and testing of the implemented functionality.

### Tool
ChatGPT

### Version
GPT-5.6 Luna

### Configuration
- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped generate realistic example data for the application.
- Prepared example experiences distributed among the Copenhagen, Paris and Rome destinations.
- Generated experience titles, descriptions, ratings, categories and dates.
- Distributed the example experiences among the available example users.
- Helped prepare the data initializer code used to populate the application for demonstration and testing.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- Backend data initializer.
- Example/test data configuration.

### Human Review
The generated example data was reviewed by the developer and adapted to the application's existing entities, relationships and test requirements.

## 2026-09-23

### Phase
Phase 3 — Basic Functionality and Docker

### Objective
Improve and validate the backend test suite and investigate interactions between different test groups.

### Tool
ChatGPT

### Version
GPT-5.6 Luna

### Configuration
- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped analyze the results obtained when running the backend integration, E2E and system tests together.
- Assisted in identifying test contamination between different test groups.
- Helped narrow down the source of the problem to `UserServiceTest#testGetUnregisteredUserInfo`.
- Identified that the test was leaving a mocked authentication object in `SecurityContextHolder`, affecting subsequent tests.
- Assisted with the analysis of the generated JaCoCo coverage results and the different test execution configurations.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- Backend test suite.
- `UserServiceTest`.
- Backend documentation and development documentation.

### Human Review
The proposed diagnosis was verified by the developer through independent test executions and comparison of the results obtained when running the affected test groups separately and together.

## 2026-09-22

### Phase
Phase 3 — Basic Functionality and Docker

### Objective
Implement and test the experience filtering functionality in the backend.

### Tool
ChatGPT

### Version
GPT-5.6 Luna

### Configuration
- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped develop the backend functionality for filtering experiences.
- Assisted with the implementation of the controller and service layers.
- Helped design the JPQL query used by the repository to retrieve filtered experiences.
- Considered the available experience categories, including `Accommodation`, `Culture`, `Documentation`, `Gastronomy`, `Personal_Experience`, `Social_Events`, `Studies` and `Transportation`.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- Experience filtering controller.
- Experience filtering service.
- Experience repository.

### Human Review
The generated suggestions were reviewed and adapted by the developer to match the existing backend architecture and entity model.

## 2026-09-20

### Phase
Phase 3 — Basic Functionality and Docker

### Objective
Document the application's continuous deployment and deployment process, including the automated publication of Docker Compose artifacts and the packaging and distribution of the application through Docker Hub.

### Tool
ChatGPT

### Version
GPT-5.6 Luna

### Configuration
- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None
- MCP Servers: None

### How it was used
- Helped rewrite the Continuous Deployment section of the project documentation.
- Documented the three GitHub Actions deployment workflows:
  - Release deployment triggered by GitHub Releases, using the release version as the Docker tag.
  - Development deployment triggered by Pull Requests targeting `main`, using the `dev` tag.
  - Manual deployment triggered by the developer, using a tag based on the branch, latest commit and deployment date and time.
- Helped document the application's packaging and distribution through Docker and Docker Compose.
- Described the role of the Docker image, Docker Compose configuration and MySQL database in the deployment environment.
- Helped improve the wording and structure of the deployment documentation and select an appropriate section heading emoji.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
None.

### Files Affected
- `README.md` / deployment documentation.

### Human Review
The generated documentation was reviewed and adapted by the developer to ensure that the described deployment workflows, Docker tags and packaging process accurately reflect the implemented project configuration.

## 2026-09-16

### Phase

Phase 3 — Docker and Deployment

### Objective

Help validate the Docker Compose deployment for the backend, diagnose the keystore startup issue, and explain how to publish the compose setup as an OCI artifact while allowing users to provide their own environment variables.

### Tool

ChatGPT / GitHub Copilot

### Version

GPT-5.6 / GPT-5.1

### Configuration

- Model: GPT-5.6 / GPT-5.1
- Interaction mode: Conversational chat / IDE integration
- Reasoning: Standard
- Agentic mode: Enabled (IDE-integrated subagents)
- IDE integration: VS Code GitHub Copilot
- Plugins/Skills: create-agent, agent-customization

### How it was used

- Reviewed the backend Dockerfile and Compose configuration to identify the root cause of the build-context and deployment problems.
- Helped diagnose why the Spring Boot application failed to start when the keystore was expected from the classpath during HTTPS startup.
- Verified that the JKS file was present in the packaged jar and that the issue was resolved by building the image from the repository source rather than reusing a stale published image.
- Helped validate the final Compose configuration using the exact environment values provided by the user for the `0.1.0` release.
- Explained the difference between a local `docker compose up --build` workflow and a published OCI artifact.
- Clarified that `docker compose publish` does not require `--with-env` unless the goal is to freeze environment variables into the artifact.
- Recommended a reusable setup in which users provide their own `.env` file while the published Compose artifact remains generic and portable.

### Complements

None.

### Context Files

- Backend `Dockerfile`
- Backend `docker-compose.yml`
- Backend `.env` values
- Spring Boot `application.properties`
- Docker build logs and runtime logs
- Docker Compose publish help output

### AI-assisted Development Files

None.

### Files Affected

- `backend/docker/Dockerfile`
- `backend/docker/docker-compose.yml`
- `backend/.env`
- `docs/ai_usage.md`

### Human Review

The Docker build and Compose configuration fixes were reviewed by the user, validated through local container startup, and the final guidance was adapted to the project's requirement that users should be able to provide their own environment variables when running the published OCI artifact.

# Usage Log

## 2026-09-14

### Phase

Phase 3 — Docker and Deployment

### Objective

Debug the Docker Compose deployment, resolve the backend `CityMapper` initialization problem, and prepare a Java keystore for HTTPS configuration.

### Tool

ChatGPT

### Version

GPT-5.6 Luna

### Configuration

- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Helped investigate a Docker Compose startup failure where Spring Boot could not find the MapStruct-generated `CityMapper` bean.
- Inspected the `CityMapper` implementation and backend Dockerfile to determine whether the problem could be related to MapStruct annotation processing or a stale Docker image.
- Helped verify the generated `CityMapperImpl` and the relationship between the mapper configuration and the Docker build.
- Helped configure a self-signed HTTPS certificate for local/demo deployment.
- Converted the certificate generation approach from PKCS#12 to a Java KeyStore (JKS).
- Configured the JKS keystore with the `myerasmusjourney` alias, RSA 2048-bit key, `localhost` hostname, `password` password, and a 3650-day validity period.
- Helped review the Docker image tagging and Compose publication configuration using the `${TAG}` variable.

### Complements

None.

### Context Files

- `CityMapper`
- Backend `Dockerfile`
- Docker Compose configuration
- GitHub Actions workflow files
- HTTPS/keystore configuration

### AI-assisted Development Files

None.

### Files Affected

- `docker/Dockerfile`
- `docker-compose.yml`
- GitHub Actions workflow files
- HTTPS/keystore configuration

### Human Review

The proposed Docker, MapStruct and HTTPS configuration changes were reviewed by the user and tested against the local deployment setup.

## 2026-09-13

### Phase

Phase 3 — Docker and Deployment

### Objective

Containerize the MyErasmusJourney application and configure Docker Compose and the CI/CD workflows for building and publishing the application.

### Tool

ChatGPT

### Version

GPT-5.6 Luna

### Configuration

- Model: GPT-5.6 Luna
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Helped create and debug the multi-stage backend Dockerfile using Maven and Java 21.
- Helped identify and fix Docker build-context problems when copying the backend `pom.xml` and source code.### Phase

Phase 3 — Basic Functionality

### Objective

Continue the development of the application's basic functionality, focusing on the implementation and refinement of the current features.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
    
- Interaction mode: Conversational chat
    
- Reasoning: Standard
    
- Agentic mode: Disabled
    
- IDE integration: None
    
- Plugins/Skills: None
    

### How it was used

- Assisted with the implementation and refinement of the current application functionality.
    
- Reviewed existing code and helped identify potential implementation problems.
    
- Analysed errors encountered during development and proposed possible solutions.
    
- Reviewed the implementation to ensure consistency with the existing project architecture and development approach.
    

### Complements

None.

### Context Files

- Existing project source code.
    
- Existing backend and frontend implementation.
    
- Existing automated tests.
    

### AI-assisted Development Files

None.

### Files Affected

- Current backend and frontend implementation files.
    

### Human Review

All suggestions and proposed changes were reviewed by the user and manually validated before being incorporated into the project.
- Helped configure Docker Compose so the backend could communicate correctly with the MySQL container.
- Diagnosed the use of `localhost` instead of the Compose service name `db` for the database connection.
- Helped configure the database volume and recreate it so the `myerasmusjourney` database could be initialized correctly.
- Helped design GitHub Actions workflows for building the frontend, copying the generated `web/dist` files into the backend static resources, and building and publishing Docker images.
- Helped design a reusable workflow using `workflow_call` and a manually triggered workflow for generating Docker image tags based on the branch, last commit and execution time.

### Complements

None.

### Context Files

- `docker/Dockerfile`
- `docker-compose.yml`
- Backend Maven configuration
- GitHub Actions workflow files
- Frontend build configuration

### AI-assisted Development Files

None.

### Files Affected

- `docker/Dockerfile`
- `docker-compose.yml`
- GitHub Actions workflow files
- Backend/frontend Docker build configuration

### Human Review

The Docker configuration, Compose setup and workflow changes were reviewed by the user and validated through local builds and execution.

## 2026-09-08

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the implementation and testing of the application's basic functionality, resolving development issues and improving the existing frontend and backend components.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Assisted with debugging problems encountered during development.
- Reviewed existing frontend and backend code to identify the causes of errors.
- Helped improve and adapt automated tests to the current implementation.
- Assisted with the refinement of existing React components and their behaviour.
- Reviewed proposed solutions to ensure that they remained consistent with the project's existing architecture and implementation.

### Complements

None.

### Context Files

- Existing project source code.
- Existing React frontend components.
- Existing backend services and entities.
- Existing automated test files.

### AI-assisted Development Files

None.

### Files Affected

- Current React frontend components.
- Backend implementation files.
- Related automated test files.

### Human Review

All suggestions and proposed changes were reviewed by the user and manually validated before being incorporated into the project.

## 2026-09-07

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the development of the application's basic functionality, focusing on the implementation, testing and refinement of the current features.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Assisted with the implementation and refinement of the current application functionality.
- Reviewed existing code and helped identify implementation problems.
- Analysed errors encountered during development and proposed possible solutions.
- Assisted with automated tests related to the current functionality.
- Reviewed the implementation to ensure consistency with the existing project architecture and development approach.

### Complements

None.

### Context Files

- Existing project source code.
- Existing backend and frontend implementation.
- Existing automated tests.

### AI-assisted Development Files

None.

### Files Affected

- Current backend and frontend implementation files.
- Related automated test files.

### Human Review

All suggestions and proposed changes were reviewed by the user and manually validated before being incorporated into the project.

## 2026-09-06

### Phase

Phase 3 — Testing

### Objective

Add a server-error (500) unit test to `frontend/web/tests/unit/componentes/UserComments.test.tsx` and update `frontend/web/src/components/UserComments/UserComments.tsx` to navigate to `/error` on ApiError status >= 500.

### Tool

ChatGPT

### Version

GPT-5 mini

### Configuration

* Model: GPT-5 mini
* Interaction mode: Conversational chat integrated with IDE
* Reasoning: Standard
* Agentic mode: Enabled (IDE-integrated edits)
* IDE integration: VS Code (apply_patch edits)

### How it was used

* Edited the `UserComments` component to wrap `getComments` in a `try/catch` and call `navigate("/error")` when an `ApiError` with status >= 500 is thrown.
* Added a unit test that mocks `userService.getComments` to reject with `new ApiError(500, "Internal server error")` and asserts `useNavigate` is called with `/error`.
* Ran the updated test file with Vitest to verify the change; the tests passed locally.

### Files Affected

- frontend/web/src/components/UserComments/UserComments.tsx
- frontend/web/tests/unit/componentes/UserComments.test.tsx

### Human Review

Developer reviewed and accepted the changes; the updated unit tests for `UserComments` pass locally.

## 2026-09-01

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the development of the application's basic functionality, focusing on the implementation and refinement of the current features.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Assisted with the implementation and refinement of the current application functionality.
- Reviewed existing code and helped identify potential implementation problems.
- Analysed errors encountered during development and proposed possible solutions.
- Reviewed the implementation to ensure consistency with the existing project architecture and development approach.

### Complements

None.

### Context Files

- Existing project source code.
- Existing backend and frontend implementation.
- Existing automated tests.

### AI-assisted Development Files

None.

### Files Affected

- Current backend and frontend implementation files.

### Human Review

All suggestions and proposed changes were reviewed by the user and manually validated before being incorporated into the project.

## 2026-08-30

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the development of the React frontend, focusing on the implementation and refinement of the Experiences section and its presentation.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

* Model: GPT-5.5
* Interaction mode: Conversational chat
* Reasoning: Standard
* Agentic mode: Disabled
* IDE integration: None
* Plugins/Skills: None

### How it was used

* Helped review and improve the rendering of experiences in the React frontend.
* Assisted with the ordering and presentation of experience elements.
* Helped design responsive Tailwind CSS layouts for displaying experiences.
* Reviewed the use of relative and responsive sizing to maintain a consistent layout across screen sizes.
* Assisted with adjusting the visual hierarchy and formatting of experience information.

### Complements

None.

### Context Files

* Existing React Experiences components.
* Existing Tailwind CSS configuration and frontend structure.

### AI-assisted Development Files

None.

### Files Affected

* React Experiences-related components.

### Human Review

All proposed changes and styling suggestions were reviewed by the user and manually validated in the application before being incorporated into the project.

## 2026-08-28

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the development and testing of the application, focusing on the implementation and validation of the current functionality.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

* Model: GPT-5.5
* Interaction mode: Conversational chat
* Reasoning: Standard
* Agentic mode: Disabled
* IDE integration: None
* Plugins/Skills: None

### How it was used

* Assisted with the implementation and debugging of the current functionality.
* Reviewed existing code and test behaviour to identify potential problems.
* Helped analyse errors encountered during development and proposed possible solutions.
* Reviewed the implementation to ensure that the changes were consistent with the existing project architecture and testing strategy.

### Complements

None.

### Context Files

* Existing project source code.
* Existing backend and frontend test suite.

### AI-assisted Development Files

None.

### Files Affected

* Current backend and frontend implementation and test files.

### Human Review

All suggestions and proposed changes were reviewed by the user and manually validated before being incorporated into the project.


## 2026-08-26

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the implementation and testing of the application's user and experience functionality.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

* Model: GPT-5.5
* Interaction mode: Conversational chat
* Reasoning: Standard
* Agentic mode: Disabled
* IDE integration: None
* Plugins/Skills: None

### How it was used

* Helped diagnose and fix issues related to date handling in the Experience tests.
* Reviewed frontend and backend test behaviour after changes to the experience pagination and API responses.
* Assisted in identifying the cause of failing assertions when retrieving experiences from the API.
* Helped adapt the tests to the current implementation and expected API behaviour.

### Complements

None.

### Context Files

* Existing Experience service and API implementation.
* Existing Experience frontend components.
* Existing Vitest and backend integration tests.

### AI-assisted Development Files

None.

### Files Affected

* Experience-related frontend tests.
* Experience-related backend/integration tests.

### Human Review

The proposed solutions and test modifications were reviewed by the user and validated against the current project implementation before being incorporated.


## 2026-08-25

### Phase

Phase 3 — Final Polishing

### Objective

Make small visual and test reliability improvements: ensure experience descriptions span the full card width under the header, improve category chip wrapping and typography, rebalance the Experiences page grid slightly, and make unit/integration tests router-aware.

### Tool

ChatGPT (IDE-assisted)

### Version

GPT-5 mini

### Configuration

* Model: GPT-5 mini
* Interaction mode: Conversational chat integrated with IDE
* Reasoning: Standard
* Agentic mode: Enabled (IDE-integrated edits)
* IDE integration: VS Code (apply_patch edits)

### How it was used

* Adjusted `Experience` component markup and `Experience.css` to place descriptions in a full-width block and tune typography and wrapping.
* Rebalanced the `ExperiencesPage` grid to shift minimal width from the filter to the experiences area.
* Updated unit and integration tests to render inside `MemoryRouter` and corrected rating assertions to match displayed format.

### Files Affected

* frontend/web/src/components/Experience.tsx
* frontend/web/src/components/Experience.css
* frontend/web/src/pages/ExperiencesPage/ExperiencesPage.tsx
* frontend/web/tests/unit/componentes/Experience.test.tsx
* frontend/web/tests/unit/pages/ExperiencesPage.test.tsx
* frontend/web/tests/integration/Experiences.test.tsx

### Human Review

Developer reviewed and validated the edits locally where possible; test changes were limited to test files only.

## 2026-08-24

### Phase

Phase 3 — Basic Functionality

### Objective

Improve the frontend presentation of the Experience Form while maintaining its existing functionality.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

* Model: GPT-5.5
* Interaction mode: Conversational chat
* Reasoning: Standard
* Agentic mode: Disabled
* IDE integration: None
* Plugins/Skills: None

### How it was used

* Helped improve the visual styling of the Experience Form in React.
* Reviewed the existing component structure and suggested improvements to its layout and presentation.
* Adjusted the form's visual hierarchy, spacing and alignment.
* Focused the changes on the React component itself without modifying the associated CSS file.
* Preserved the existing functionality while improving the user interface.

### Complements

None.

### Context Files

* Existing React Experience Form component.
* Existing frontend project structure.

### AI-assisted Development Files

None.

### Files Affected

* React Experience Form component.

### Human Review

All proposed changes were reviewed by the user and manually validated in the application before being incorporated into the project.

## 2026-08-24

### Phase

Phase 3 — Basic Functionality

### Objective

Add pagination support to the Experiences API consumption in the frontend: update the DTOs to accept a Page-like response, adapt the `experience` service to accept pagination parameters and construct query strings, update the `ExperiencesPage` component to read the `content` field, and update unit tests accordingly.

### Tool

ChatGPT / GitHub Copilot

### Version

GPT-5.5

### Configuration

* Model: GPT-5.5
* Interaction mode: Conversational chat integrated with IDE
* Reasoning: Standard
* Agentic mode: Enabled (IDE-integrated edits)
* IDE integration: VS Code GitHub Copilot
* Plugins / Skills: agent-customization, create-agent

### How it was used

* Implemented a new `ExperiencePageDTO` to represent paged API responses.
* Changed `createExperienceService#getAll` to accept optional `page` and `size` parameters and to build a query string when provided.
* Updated `ExperiencesPage` to extract the `content` array from the page response.
* Modified unit tests for the shared service and the page to mock and assert a page-like response (`{ content: [...] }`) and to verify the paginated request URL when pagination args are provided.

### Files Affected

* frontend/shared/src/models/ExperienceSimpleDTO.ts
* frontend/shared/src/services/experience.service.ts
* frontend/shared/tests/unit/services/experience.service.test.tsx
* frontend/web/src/pages/ExperiencesPage/ExperiencesPage.tsx
* frontend/web/tests/unit/pages/ExperiencesPage.test.tsx

### Human Review

All changes were reviewed and validated by the developer. The modifications were intentionally limited to the frontend files listed above to avoid collateral changes.

## 2026-08-20

### Phase

Phase 3 — Basic Functionality

### Objective

Improve the visual design and usability of the Experience Form in the React frontend.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

* Model: GPT-5.5
* Interaction mode: Conversational chat
* Reasoning: Standard
* Agentic mode: Disabled
* IDE integration: None
* Plugins/Skills: None

### How it was used

* Helped improve the layout and visual structure of the Experience Form.
* Suggested and applied Tailwind CSS utility classes to improve spacing, alignment and responsive behaviour.
* Reviewed the organization of the form fields and their visual hierarchy.
* Adjusted the form layout to provide a clearer and more consistent user experience.
* Preserved the existing functionality while focusing on the presentation layer.

### Complements

None.

### Context Files

* Existing React Experience Form component.
* Existing Tailwind CSS configuration and frontend structure.

### AI-assisted Development Files

None.

### Files Affected

* React Experience Form component.

### Human Review

All styling suggestions were reviewed by the user and manually validated in the application before being incorporated into the project.

## 2026-08-18

### Phase

Phase 3 — Basic Functionality

### Objective

Implement and validate the backend functionality for creating new experiences, including the corresponding automated tests.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

* Model: GPT-5.5
* Interaction mode: Conversational chat
* Reasoning: Standard
* Agentic mode: Disabled
* IDE integration: None
* Plugins/Skills: None

### How it was used

* Helped design and implement the server-side tests for creating new experiences.
* Reviewed the existing experience creation flow between the controller, service, mapper and repository layers.
* Assisted in identifying the required test cases and assertions for the new experience functionality.
* Helped diagnose and correct problems encountered while running the tests.
* Reviewed the integration between the experience creation endpoint and the persistence layer.

### Complements

None.

### Context Files

* Existing backend Experience-related classes.
* Existing backend test suite.
* Experience DTOs, mapper, service, controller and repository.

### AI-assisted Development Files

None.

### Files Affected

* Backend Experience-related test files.
* Existing Experience service and API test infrastructure where required.

### Human Review

All testing guidance and proposed changes were reviewed by the user and validated against the existing implementation before being incorporated into the project.

## 2026-08-17

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the development of the frontend by implementing the HTML/JSX structure of a React component and ensuring its behaviour is correctly covered by automated tests.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Helped implement and refine the HTML/JSX structure of the React component.
- Reviewed the component structure and its interaction with the existing frontend logic.
- Helped implement unit tests using Vitest.
- Helped implement integration tests using Vitest and Testing Library.
- Reviewed test setup, assertions and service interactions to ensure that the implemented functionality was correctly covered.

### Complements

None.

### Context Files

- React component source files.
- Existing Vitest unit and integration test files.
- Frontend service implementations used by the component.

### AI-assisted Development Files

None.

### Files Affected

- React component files involved in the implemented functionality.
- Corresponding Vitest unit test files.
- Corresponding Vitest integration test files.

### Human Review

The proposed component implementation and test changes were reviewed by the user and adapted to the existing project architecture before being incorporated into the project.

## 2026-08-16

### Phase

Phase 3 — Basic Functionality

### Objective

Continue the development of the frontend functionality by implementing the HTML structure of the React component and ensuring its behaviour is correctly covered by automated tests.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Helped implement and refine the HTML/JSX structure of the React component.
- Reviewed the component structure and its interaction with the existing frontend logic.
- Helped create and adjust Vitest unit tests for the component.
- Helped create and adjust Vitest integration tests to verify the component's behaviour with the application services.
- Reviewed test assertions and test setup to ensure that the implemented functionality was correctly covered.

### Complements

None.

### Context Files

- React component source files.
- Existing Vitest unit and integration test files.
- Frontend service implementations used by the component.

### AI-assisted Development Files

None.

### Files Affected

- React component files involved in the implemented functionality.
- Corresponding Vitest unit test files.
- Corresponding Vitest integration test files.

### Human Review

The proposed component implementation and test changes were reviewed by the user and adapted to the existing project architecture before being incorporated into the project.

## 2026-08-15

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Complete and improve the automated test coverage of the user and city-related backend components, including services, entities, DTOs and mappers.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Investigated and fixed problems in `UserService` unit tests related to the Spring Security context.
- Reviewed how the authenticated user is obtained from the `SecurityContext` during unit testing.
- Assisted in configuring the security context correctly in the tests without requiring the complete Spring application context.
- Designed and implemented unit tests for the `CityService`.
- Designed and implemented integration tests for city-related functionality.
- Added and reviewed tests for the `City` entity.
- Added tests for the city DTOs to verify their behaviour and data handling.
- Added and reviewed tests for the `CityMapper` to ensure the correct transformation between DTOs and domain entities.
- Reviewed the test structure to maintain isolation between unit tests and integration tests.

### Complements

None.

### Context Files

- `backend/src/main/java/.../service/UserService.java`
- `backend/src/test/java/.../service/UserServiceTest.java`
- `backend/src/main/java/.../service/CityService.java`
- `backend/src/main/java/.../domain/City.java`
- City DTO classes.
- `CityMapper` implementation.
- Existing backend unit and integration test suites.

### AI-assisted Development Files

None.

### Files Affected

- `backend/src/test/java/.../service/UserServiceTest.java`
- `backend/src/test/java/.../service/CityServiceTest.java`
- `backend/src/test/java/.../domain/CityTest.java`
- City DTO test files.
- `backend/src/test/java/.../mapper/CityMapperTest.java`
- Related backend integration test files.

### Human Review

All proposed test cases, security context configuration and testing strategies were reviewed, adapted and validated by the user before being incorporated into the project.

## 2026-08-14

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Improve the application's authentication persistence after a browser page reload, ensuring that an authenticated user can be restored without requiring the user to log in again.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Analysed the authentication lifecycle in the React application.
- Identified that the in-memory `userStore` was cleared when the page was reloaded.
- Designed a React hook in the `App` component to retrieve the authenticated user's information from the backend when the application starts.
- Used the existing authentication cookie to allow the backend to identify the user without requiring the credentials to be entered again.
- Helped integrate the retrieved user information back into the application's user state.
- Reviewed the solution to ensure that normal navigation and initial application loading continued to work correctly.

### Complements

None.

### Context Files

- `frontend/web/src/App.tsx`
- Frontend user store implementation.
- Frontend authentication service.
- Backend `/users/me` endpoint.

### AI-assisted Development Files

None.

### Files Affected

- `frontend/web/src/App.tsx`

### Human Review

The proposed hook and authentication flow were reviewed, adapted and validated by the user before being incorporated into the project.

## 2026-08-11

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Improve the visual design and layout of the Sign Up page to provide a cleaner and more consistent user interface.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Reviewed the existing Sign Up page component and its current layout.
- Suggested and implemented improvements to the page structure and visual presentation.
- Adjusted the React component's styling classes to improve spacing, alignment, sizing and overall layout.
- Helped maintain consistency between the Sign Up page and the rest of the application's visual design.
- The styling changes were implemented directly through the React component without modifying the associated CSS file.

### Complements

None.

### Context Files

- `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`

### AI-assisted Development Files

None.

### Files Affected

- `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`

### Human Review

The proposed styling changes were reviewed and adapted by the user before being incorporated into the project. The user also verified that the changes only affected the React component and did not require modifications to the CSS file.

## 2026-08-10

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Help implement and debug integration tests for the User Profile page, including real authentication flow testing with cookies and asynchronous rendering assertions.

### Tool

ChatGPT / GitHub Copilot

### Version

GPT-5.5 / Claude Haiku 4.5

### Configuration

- Model: GPT-5.5 / Claude Haiku 4.5
- Interaction mode: Conversational chat / IDE integration
- Reasoning: Standard
- Agentic mode: Enabled
- IDE integration: VS Code GitHub Copilot
- Plugins/Skills: agent-customization, create-agent

### How it was used

- Assisted in creating integration tests for the User page using the real API instead of mocks.
- Helped configure the tests to use a cookie-aware fetch layer so the login cookies from the backend were preserved for the follow-up profile request.
- Suggested logging points to inspect the login response, cookie headers and profile fetch behavior during test execution.
- Helped diagnose the failure caused by the page loading profile data asynchronously and recommended waiting for the rendered content before asserting.

### Complements

None.

### Context Files

- `frontend/web/tests/integration/User.test.tsx`
- `frontend/shared/src/services/auth.service.ts`
- `frontend/shared/src/services/user.service.ts`
- `frontend/web/src/pages/UserPage/UserPage.tsx`

### AI-assisted Development Files

- `frontend/web/tests/integration/User.test.tsx`

### Files Affected

- `frontend/web/tests/integration/User.test.tsx`

### Human Review

All proposed test changes and debugging steps were reviewed and adapted by the user before being incorporated into the project.

---

## 2026-07-30

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Extend the automated test suite for both the backend and frontend while improving the user profile interface and maintaining the project documentation.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Assisted in implementing the missing unit tests for the `UserService#getUserById()` method, covering successful retrieval, unauthorized access, unauthenticated users and missing users.
- Helped complete the frontend unit and integration tests for the Sign Up page after recent implementation changes.
- Assisted in implementing additional frontend tests for the `UserService`, adapting them to the latest service implementation.
- Reviewed the mocking strategy for frontend services to improve test isolation and maintainability.
- Suggested improvements to the styling and layout of the User Profile page to achieve a cleaner and more consistent interface.
- Assisted in maintaining the project documentation by generating AI usage records following the project's established documentation format.

### Complements

None.

### Context Files

- `backend/src/main/java/.../service/UserService.java`
- `backend/src/test/java/.../service/UserServiceTest.java`
- `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`
- Frontend Sign Up test files.
- Frontend `UserService` test files.
- User Profile page components and styles.
- `docs/AI_USAGE.md`

### AI-assisted Development Files

None.

### Files Affected

- `backend/src/test/java/.../service/UserServiceTest.java`
- `frontend/web/src/tests/unit/SignUpPage.test.tsx`
- `frontend/web/src/tests/integration/SignUpPage.integration.test.tsx`
- `frontend/shared/src/services/user.service.ts`
- Frontend `UserService` test files.
- User Profile page components and styles.
- `docs/AI_USAGE.md`

### Human Review

All proposed tests, UI improvements and documentation updates were reviewed, adapted and validated by the user before being incorporated into the project.

---

## 2026-07-29

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Implement and complete the unit tests for the `UserService#getUserById()` method, ensuring the correct behaviour for authorization checks, repository interactions and exception handling.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Assisted in designing the unit tests for the `getUserById()` service method.
- Reviewed the different execution paths depending on the authenticated user and authorization rules.
- Adapted the tests to the repository implementation using `findById()` returning an `Optional`.
- Suggested test cases covering successful retrieval, unauthorized access, unauthenticated users and missing users resulting in exceptions.
- Reviewed the mocking strategy for the repository and dependent methods to ensure the service logic was tested in isolation.

### Complements

None.

### Context Files

- `backend/src/main/java/.../service/UserService.java`
- `backend/src/test/java/.../service/UserServiceTest.java`

### AI-assisted Development Files

None.

### Files Affected

- `backend/src/test/java/.../service/UserServiceTest.java`

### Human Review

The proposed unit tests and testing strategy were reviewed, adapted and validated by the user before being incorporated into the project.

---

## 2026-07-27

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Update and improve unit tests for the Log in feature to increase reliability and coverage.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Reviewed existing Log in unit tests and updated test cases to match current component behaviour.
- Fixed mock API responses, corrected assertions, and added edge-case checks to improve coverage.
- Provided concrete test code snippets and guidance for integrating the updates with Vitest.

### Complements

None.

### Context Files

- `frontend/web/src/pages/LoginPage/LoginPage.tsx`
- Existing Log in unit test files in the frontend test suite.

### AI-assisted Development Files

None.

### Files Affected

- `frontend/web/src/tests/login.test.ts`
- `frontend/web/src/pages/LoginPage/LoginPage.test.tsx`

### Human Review

The updated Log in unit tests were reviewed by the user and are ready for validation.

---

## 2026-07-23

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Improve the application's authentication mechanism by migrating JWT management to HTTP cookies and document the implementation decision regarding the use of self-signed SSL certificates during development and Continuous Integration.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Reviewed the implications of using self-signed SSL certificates in development, production and GitHub Actions workflows.
- Assisted in evaluating different alternatives for handling HTTPS during Continuous Integration.
- Helped document the implementation decision explaining why SSL is disabled in CI while remaining enabled for production deployments.
- Assisted in updating the frontend API requests to include credentials, allowing the browser to automatically manage JWT authentication cookies.
- Reviewed the advantages of using HTTP-only cookies over manually storing JWT tokens in the client.

### Complements

None.

### Context Files

- Backend security configuration.
- GitHub Actions workflow files.
- Frontend API client implementation.
- Implementation decision documentation.

### AI-assisted Development Files

None.

### Files Affected

- Frontend API client (`frontend/shared/...`)
- Backend security configuration.
- GitHub Actions workflow files.
- `docs/implementation-decisions.md`

### Human Review

The proposed authentication changes and the implementation decision were reviewed, adapted and validated by the user before being incorporated into the project.

---

## 2026-07-22

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Support and fix integration tests for the Sign Up page, including a new Sign Up integration test and a repaired existing `SignUpPage` integration test.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Helped implement a new integration test for the Sign Up flow.
- Fixed an existing Sign Up page integration test by correcting test setup and assertions.

### Complements

None.

### Context Files

- `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`
- Existing Sign Up integration test files in the frontend test suite.

### AI-assisted Development Files

None.

### Files Affected

- `frontend/web/src/tests/unit/SignUpPage.test.tsx`
- `frontend/web/src/tests/integration/SignUpPage.integration.test.tsx`

### Human Review

The integration test guidance and fix were reviewed by the user and are ready for validation.

---

## 2026-07-20

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Provide responsive styles for the Sign Up form and create Vitest unit tests for `userService` and `SignUpPage`.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Provided CSS and responsive rules for the Sign Up form (`SignUpPage`), covering layout, validation UI, and mobile-first breakpoints to ensure full responsiveness.
- Implemented Vitest unit test examples for `userService` and `SignUpPage` (component rendering, form interactions and mocked API calls), and provided test files and setup guidance.

### Complements

None.

### Context Files

- `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`
- `frontend/web/src/pages/SignUpPage/SignUpPage.css`

### AI-assisted Development Files

- `frontend/web/src/tests/userService.test.ts`
- `frontend/web/src/pages/SignUpPage/SignUpPage.test.tsx`

### Files Affected

- `frontend/web/src/pages/SignUpPage/SignUpPage.css`
- `frontend/web/src/tests/userService.test.ts`
- `frontend/web/src/pages/SignUpPage/SignUpPage.test.tsx`

### Human Review

The responsive styles and Vitest tests were reviewed by the user and are ready for integration.

---

## 2026-07-19

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Assist with the Sign Up page form implementation in `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Reviewed the Sign Up page form structure and provided guidance on field layout, input validation, and state handling in `SignUpPage.tsx`.
- Suggested a clean, user-friendly form approach with controlled React inputs, error handling, and form submission flow.

### Complements

None.

### Context Files

- `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`

### AI-assisted Development Files

None.

### Files Affected

- `frontend/web/src/pages/SignUpPage/SignUpPage.tsx`

### Human Review

The suggested Sign Up form improvements were reviewed by the user and are pending manual integration.

---

## 2026-07-18

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Provide CSS styles for the About Us page and generate unit test suggestions for `User`, `UserDTO` and `UserFormDTO`.

### Tool

ChatGPT (assistant)

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- Provided CSS snippets and structure for the About Us page including hero section, team grid, responsive breakpoints, utility classes and accessibility considerations.
- Provided example unit test code (JUnit 5 + Mockito) and test case descriptions for `User`, `UserDTO` and `UserFormDTO` focusing on mapping, validation and basic behaviour (getters/setters, equals/hashCode where applicable).

### Complements

None.

### Context Files

- Conversation design brief and existing frontend HTML/CSS structure (conversation context)

### AI-assisted Development Files

None (snippets and test examples provided; no files modified automatically).

### Files Affected

- Suggested integration targets (manual):
	- `frontend/src/styles/about.css`
	- `backend/src/test/java/com/myerasmusjourney/backend/unit/UserTest.java`
	- `backend/src/test/java/com/myerasmusjourney/backend/unit/UserDTOTest.java`
	- `backend/src/test/java/com/myerasmusjourney/backend/unit/UserFormDTOTest.java`

### Human Review

The CSS and test suggestions were reviewed by the user and are pending manual integration into the codebase.

---

- User-provided design brief and current Home page wireframe (conversation context)

### AI-assisted Development Files

None (snippets provided; no files were modified automatically).

### Files Affected

None (manual integration recommended: e.g., `frontend/src/styles/home.css`).

### Human Review

The CSS suggestions were reviewed by the user and accepted for manual integration.

---

## 2026-07-17

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Provide CSS styles for the About Us page, including layout, typography, responsive sections and team card presentation.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- The assistant generated styles for the About Us page structure, including hero section layout, team member cards, responsive grid behaviour and utility spacing classes.
- The suggestions included color contrast guidance, mobile-first breakpoints, and accessible typography for page headings and body text.

### Complements

None.

### Context Files

- Conversation context describing the About Us page design requirements.

### AI-assisted Development Files

None.

### Files Affected

- `frontend/web/src/pages/AboutUs/AboutUs.css` (suggested target for manual CSS integration)

### Human Review

The user reviewed and accepted the About Us CSS suggestions for manual implementation.

---

## 2026-07-16

### Phase

Phase 3 — Basic Functionality and Docker

### Objective

Request initial set of styles for the Home page (layout, typography, color palette and base components).

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled
- IDE integration: None
- Plugins/Skills: None

### How it was used

- The assistant provided an initial CSS baseline for the Home page including grid/flex layout, typography scale, color variables, and base component styles (cards, buttons, header).
- The user reviewed the suggestions and requested further refinements (see 2026-07-17 entry).

### Complements

None.

### Context Files

- User-provided design brief (conversation context)

### AI-assisted Development Files

None.

### Files Affected

None (snippets provided; integration pending).

### Human Review

The initial styles were reviewed by the user; further refinements were requested and provided on 2026-07-17.

---

## 2026-07-12

### Phase

Phase 2 — Repository Setup, Testing and Continuous Integration

### Objective

Improve the technical documentation of the project by completing the *Development Guide*, refining the software architecture documentation and documenting the technologies and development tools used throughout the implementation.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled

### How it was used

The AI was used to review and improve the technical documentation created during Phase 2. Existing drafts were provided and the AI suggested improvements to their structure, wording and level of technical detail while preserving the original meaning.

The AI assisted in:

- Expanding the descriptions of the development tools used throughout the project.
- Completing the documentation of the main software technologies, including React, Spring Boot, Java, OpenAPI, Maven and Vite.
- Improving the explanation of the overall software architecture.
- Reviewing and refining the descriptions of the client and server architectures.
- Analysing the proposed architecture diagrams and suggesting improvements regarding abstraction level, UML notation and documentation structure.
- Recommending the separation of the architecture into a high-level component diagram and independent frontend and backend class diagrams.
- Reviewing the documentation for technical accuracy, readability and consistency.
- Improving the English wording of the documentation.

### Complements

None.

### Context Files

None.

### AI-assisted Development Files

No AI-specific context files (such as `CLAUDE.md`, Cursor Rules or Spec-Driven Development documents) were used during this task.

### Human Review

All generated content was manually reviewed, adapted and validated before being incorporated into the project documentation.

---

## 2026-07-11

### Phase

Phase 2 — Repository Setup, Testing and Continuous Integration

### Objective

Improve the technical documentation required for Phase 2 by reviewing the *Development Guide*, refining the description of the project technologies, and ensuring that the documentation follows the official TFG guidelines.

### Tool

ChatGPT

### Version

GPT-5.5

### Configuration

- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled

### How it was used

The AI was used as a documentation assistant to review and improve the project's technical documentation.

The AI:
- Reviewed the *Technologies* section of the Development Guide.
- Improved the technical descriptions of React, Spring Boot, Java, OpenAPI and Maven.
- Suggested including MySQL as an execution technology and distinguishing between execution technologies and development tools according to the TFG guidelines.
- Improved the wording and technical accuracy of the documentation.
- Ensured consistency with the writing style used throughout the rest of the project documentation.
- Suggested improvements to the overall organization of the documentation without changing the project's technical decisions.

### Complements

None.

### Context Files

None.

### AI-assisted Development Files

No AI-specific context files (such as `CLAUDE.md`, Cursor Rules or Spec-Driven Development documents) were used during this task.

### Files Affected

- `docs/development_guide.md`
- `docs/ai_usage.md`

### Human Review

All generated text was carefully reviewed, corrected where necessary, and adapted before being incorporated into the project documentation. The final technical descriptions and documentation structure remain the responsibility of the project author.

---

## 2026-07-10

### Phase
Phase 2 – Repository Setup, Testing and Continuous Integration

### Objective
Improve and complete the technical project documentation required for Phase 2, particularly the *Development Guide*. The objective was to transform an initial draft into a more complete and professional document aligned with the project's documentation guidelines.

### Tool
ChatGPT

### Version
GPT-5.5

### Configuration
- Model: GPT-5.5
- Interaction mode: Conversational chat
- Reasoning: Standard
- Agentic mode: Disabled

### How it was used
The existing documentation draft was provided to the AI. The AI reviewed the structure, identified missing technical information required by the project guidelines, and suggested improvements to the explanations and organization while preserving the original content and writing style.

The AI also:
- Improved the explanation of the SPA architecture.
- Expanded the description of the frontend, backend and database responsibilities.
- Added information about REST API communication and Spring Data JPA.
- Reorganized the technical overview table.
- Suggested a consistent visual style using icons and section separators.
- Reviewed the document for clarity, consistency and professional English.

### Complements
None.

### Context Files
None.

### AI-assisted Development Files
No AI-specific context files (such as `CLAUDE.md`, Cursor Rules or Spec-Driven Development documents) were used during this task.

### Human Review
All generated content was manually reviewed, adapted and validated before being incorporated into the project documentation.

---

## 2026-07-09

### Phase

Phase 2 — Continuous Integration

### Objective

Finalize automated quality control.

### Usage

- Reviewed backend CORS configuration.
- Solved CI execution issues.
- Reviewed test execution order.
- Validated successful execution of all automated tests.

### Technologies

- Spring Boot
- GitHub Actions

---

## 2026-07-08

### Phase

Phase 2 — Continuous Integration

### Objective

Configure GitHub Actions.

### Usage

- Designed the CI workflows.
- Distinguished between basic and complete quality controls.
- Configured workflow triggers.
- Reviewed Maven execution inside GitHub Actions.
- Solved CI failures.
- Reviewed branch protection strategy.

### Technologies

- GitHub Actions
- Maven
- pnpm

---

## 2026-07-05

### Phase

Phase 2 — System Testing

### Objective

Implement Selenium UI tests.

### Usage

- Investigated Selenium configuration.
- Solved Firefox execution problems.
- Configured frontend startup from Java.
- Investigated ProcessBuilder behaviour.
- Configured environment variables during test execution.
- Reviewed synchronization between backend and frontend.

### Technologies

- Selenium
- Firefox
- ProcessBuilder
- JUnit

---

## 2026-07-03

### Phase

Phase 2 — Frontend Development

### Objective

Generate frontend coverage reports.

### Usage

- Investigated coverage providers.
- Compared V8 and Istanbul coverage.
- Solved coverage problems caused by the Shared module.
- Designed the final testing commands.

### Technologies

- Vitest
- Istanbul

---

## 2026-07-01

### Phase

Phase 2 — Frontend Development

### Objective

Configure frontend automated tests.

### Usage

- Configured Vitest.
- Reviewed Testing Library usage.
- Designed service mocking.
- Configured frontend integration tests.

### Technologies

- Vitest
- Testing Library

---

## 2026-06-29

### Phase

Phase 2 — Frontend Development

### Objective

Configure environment variables.

### Usage

- Investigated React environment variables.
- Configured Vite environment files.
- Designed API URL injection.
- Avoided hardcoded backend URLs.

### Technologies

- React
- Vite

---

## 2026-06-27

### Phase

Phase 2 — Frontend Development

### Objective

Design the frontend architecture.

### Usage

- Discussed frontend folder structure.
- Compared different service organization strategies.
- Designed the Shared module.
- Reviewed dependency encapsulation.
- Discussed service instances versus independent functions.

### Technologies

- React
- TypeScript
- Vite

---

## 2026-06-25

### Phase

Phase 2 — Backend Development

### Objective

Generate OpenAPI documentation.

### Usage

- Investigated SpringDoc configuration.
- Solved OpenAPI generation problems.
- Fixed compatibility issues.
- Generated OpenAPI documentation.

### Technologies

- SpringDoc OpenAPI

---

## 2026-06-23

### Phase

Phase 2 — Backend Development

### Objective

Configure Testcontainers.

### Usage

- Investigated Testcontainers integration with Spring Boot.
- Solved DataSource configuration problems.
- Configured MySQL Testcontainers.
- Reviewed test lifecycle.
- Improved integration test isolation.

### Technologies

- Testcontainers
- Spring Boot
- MySQL

---

## 2026-06-21

### Phase

Phase 2 — Backend Development

### Objective

Implement automated backend tests.

### Usage

- Discussed JUnit testing strategy.
- Reviewed repository mocking.
- Configured service unit tests.
- Analysed JaCoCo warnings.
- Reviewed integration testing strategy.

### Technologies

- Spring Boot
- JUnit
- Mockito
- JaCoCo

---

## 2026-06-17

### Phase
Phase 1 — Analysis

### Objective

Complete the project analysis and documentation.

### Usage

- Designed the navigation flow between pages.
- Reviewed wireframes.
- Discussed similar existing applications for the State of the Art.
- Defined the complementary technology section.
- Designed the destination ranking algorithm.
- Designed the trending cities algorithm.
- Created CHANGELOG and AI usage documentation.

### Files

- docs/web-interface.md
- docs/state-of-the-art.md
- docs/advanced-algorithms.md
- CHANGELOG.md
- AI_USAGE.md

---

## 2026-06-16

### Phase
Phase 1 — Functional Analysis

### Objective
Define the project scope and the initial functional requirements.

### Usage

- Brainstormed possible functionalities for the application.
- Classified functionalities into Basic, Intermediate and Advanced.
- Reviewed user roles and permissions.
- Discussed possible advanced algorithms.
- Reviewed entity relationships.
- Generated and improved project documentation in Markdown.
- Improved English wording of the documentation.

### Files

- README.md
- docs/objectives.md
- docs/functionalities.md
- docs/entities.md
- docs/user-permits.md

---

# Context Provided to the AI

During the conversations, the following contextual information was shared with the AI:

- Source code fragments.
- Build logs.
- Stack traces.
- GitHub Actions logs.
- Test execution outputs.
- Maven outputs.
- Wireframes.
- Documentation drafts.
- Project architecture.
- Repository structure.

No external project context files (CLAUDE.md, AGENTS.md or similar) have been used.

---

# Author Responsibility

Artificial Intelligence has been used as a support tool during the development of this project.

Every suggestion has been analysed and validated before being incorporated into the project.

The final implementation, architectural decisions and documentation remain the sole responsibility of the author.

---
🏠 [Home](../README.md) | 📚 Documentation
---