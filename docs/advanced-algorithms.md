
# 🧠 Advanced Algorithms / Data Processing

The application will implement data-driven algorithms to analyze user-generated content and provide insights about Erasmus destinations.

---

## 📊 1. Destination Ranking Algorithm (Reliability + Rating)

Cities and destinations are ranked using a scoring system that combines the adjusted average rating of their experiences with a reliability coefficient. The algorithm considers the following factors:

- Number of published experiences (posts).
- Average rating of experiences, calculated globally and separately for each category.
- Reliability factor based on the amount of available data.
- Consistency of ratings across different categories, measured through standard deviation.

### 📌 Reliability System

To ensure fair comparisons between destinations, the algorithm applies a reliability coefficient based on the number of published experiences.

The global quantity reliability follows these reference values:

| Number of experiences | Reliability |
| :---: | :---: |
| 0 | 0% |
| 10 | 30% |
| 20 | 60% |
| 30 | 80% |
| 50 | 90% |
| 100 or more | 95% |

Values between these reference points are calculated using linear interpolation. This ensures that destinations with fewer experiences have a lower reliability coefficient, while reliability gradually increases as more data becomes available.

### 📌 Category Rating Adjustment

The algorithm calculates the average rating and reliability independently for each category.

The reliability of a category depends on the number of experiences published in that category and the configured category reliability threshold. The original average rating is then adjusted towards a neutral value of 5 according to its reliability:

$$
R_c = 5 + F_c \cdot (\overline{R}_c - 5)
$$

Where:

- `R_c`: Adjusted rating of the category.
- `F_c`: Category reliability coefficient.
- `R̄_c`: Original average rating of the category.

Consequently, categories with fewer experiences have adjusted ratings closer to 5, reducing the influence of ratings based on limited information.

### 📌 Global Rating and Category Deviation

Once the adjusted ratings of all categories containing experiences have been calculated, their arithmetic mean is obtained:

$$
R_g = \frac{\sum_{c=1}^{n} R_c}{n}
$$

The algorithm then calculates the standard deviation of these adjusted category ratings:

$$
D = \sqrt{\frac{\sum_{c=1}^{n}(R_c - R_g)^2}{n}}
$$

This measures how much the adjusted ratings differ between categories. A penalty is applied to the global average to account for inconsistencies:

$$
R_{city} = R_g - 0.5 \cdot D
$$

This approach rewards destinations with consistently positive ratings across different categories rather than allowing a particularly high rating in just one category to dominate the overall result.

### 📌 Final City Reliability

The final reliability coefficient combines two independent factors:

- **Quantity reliability:** Reliability based on the total number of experiences published in the city.
- **Category coverage:** Proportion of categories that have reached 100% reliability.

Category coverage is calculated as follows:

$$
C = \frac{\text{Categories with 100\% reliability}}{\text{Total number of categories}}
$$

The final city reliability is then calculated by multiplying both factors:

$$
F_{city} = F_{quantity} \cdot C
$$

This ensures that the reliability of a destination depends not only on the total number of published experiences but also on how well the different categories are represented.

### 📊 Final Ranking Score

The final city score combines the adjusted global rating with the final reliability coefficient:

$$
S_{city} = 5 + F_{city} \cdot (R_{city} - 5)
$$

This adjustment brings the final score closer to 5 when the available data has low reliability, reducing the impact of potentially unrepresentative ratings.

Cities are sorted in descending order according to their final scores, and the seven highest-ranked destinations are displayed.

The ranking is calculated globally, considering all available experience categories, and separately for each category, allowing users to discover the highest-ranked destinations according to their interests.

---

## 📈 2. Trending Destinations Algorithm

A second algorithm will be implemented to detect **trending cities over time**.

This system will analyze:

- Number of posts in the last 7–14 days
- Growth rate of new publications compared to previous periods
- Recent user activity per destination

### 📌 Output

This algorithm will be used to display a **“Trending Cities” section**, where destinations are ordered based on their recent growth in activity.

Examples:
- Barcelona ↑ (high recent growth)
- Berlin ↑↑ (rapid growth trend)
- Amsterdam ↓ (declining activity)

---
🏠 [Home](../README.md) | 📚 Documentation
---