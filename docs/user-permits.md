# User Permits

This section defines the different types of users in the system and their permissions. The application implements a role-based access control system (RBAC) with three user roles: Anonymous User, Authenticated User, and Administrator.

---

## 👤 Anonymous User

Anonymous users are visitors who have not authenticated into the system. They have read-only access to public content and can use the platform's discovery features.

### Permissions:
- Create a new account.
- Log in to the application.
- Browse published experiences.
- Filter experiences by city, category, minimum and maximum rating, and date.
- Explore trending cities.
- View city information, including associated experiences and average ratings.
- Access multimedia content attached to experiences.
- Share experiences through external social networks and applications.
- Explore the interactive map of Europe displaying all registered cities.
- View city markers containing the city name and average rating, and access their corresponding city pages.
- Explore individual city maps displaying the geographical locations associated with published experiences.
- Access the city ranking, both globally and by category.

---

## 🔵 Authenticated User

Authenticated users are registered users who have logged into the system. They have access to all public features, as well as additional capabilities for managing their own account and contributing content to the platform.

### Permissions:
- View their own profile information, including display name, email and profile picture.
- Update their profile information.
- Upload or update their profile picture.
- Delete their own account.
- View their own published experiences and comments.
- Create and publish new experiences.
- Delete their own experiences.
- Upload multimedia content (images and videos) to their experiences.
- Use the address autocomplete service when publishing an experience to select its geographical location.
- Create comments on published experiences.
- Delete their own comments.

### Ownership rules:
- Users can only modify or delete their own account and content, according to the permissions available to their role.
- Users can delete only the experiences and comments they have created.
- Ownership is enforced at backend level.

---

## 🔴 Administrator User

The administrator is the highest privilege role and has additional permissions for managing platform content, cities and user accounts.

### Permissions:
- Add new cities to the application.
- Preview a city's geographical location on an interactive map before adding it to the database.
- Update user account information.
- Delete any user account.
- Delete any experience or comment, regardless of its author.
- View users' published experiences and comments.
- Moderate platform content to ensure its quality and correctness.

---

## 🔐 Access Control Summary

The following table summarizes the main permissions available to each user role.

| Action | Anonymous | Authenticated | Admin |
| :--- | :---: | :---: | :---: |
| Browse experiences | ✔️ | ✔️ | ✔️ |
| Filter experiences | ✔️ | ✔️ | ✔️ |
| View city information | ✔️ | ✔️ | ✔️ |
| Explore trending cities | ✔️ | ✔️ | ✔️ |
| View multimedia content | ✔️ | ✔️ | ✔️ |
| Share experiences | ✔️ | ✔️ | ✔️ |
| Explore cities map | ✔️ | ✔️ | ✔️ |
| Explore city maps | ✔️ | ✔️ | ✔️ |
| View city ranking | ✔️ | ✔️ | ✔️ |
| Create an account | ✔️ | ❌ | ❌ |
| Log in | ✔️ | ❌ | ❌ |
| Manage own profile | ❌ | ✔️ | ✔️ |
| Upload profile picture | ❌ | ✔️ | ✔️ |
| Delete own account | ❌ | ✔️ | ✔️ |
| Create experience | ❌ | ✔️ | ✔️ |
| Upload experience multimedia | ❌ | ✔️ | ✔️ |
| Autocomplete experience addresses | ❌ | ✔️ | ✔️ |
| Delete own experience | ❌ | ✔️ | ✔️ |
| Create comment | ❌ | ✔️ | ✔️ |
| Delete own comment | ❌ | ✔️ | ✔️ |
| Delete any experience or comment | ❌ | ❌ | ✔️ |
| Manage users | ❌ | ❌ | ✔️ |
| Add cities | ❌ | ❌ | ✔️ |
| Preview city location | ❌ | ❌ | ✔️ |
| View users' experiences and comments | ❌ | ❌ | ✔️ |

---

🏠 [Home](../README.md) | 📚 Documentation

---