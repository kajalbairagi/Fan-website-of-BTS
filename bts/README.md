# BTS Website - Complete Guide

## 📋 Project Overview

This is a comprehensive BTS (Bangtan Sonyeondan) fan website built with **Spring Boot**, **Thymeleaf**, **HTML**, **CSS**, and **JavaScript**. The website showcases BTS content including songs, videos, concerts, images, history, news, and awards.

### Features

✅ **Songs Section** - Browse BTS discography with album information, genres, and links to YouTube and Spotify  
✅ **Videos Gallery** - View official music videos, documentaries, and behind-the-scenes content  
✅ **Concerts & Tours** - Information about BTS concerts and tour dates worldwide  
✅ **Photo Gallery** - Beautiful collection of BTS photos from concerts, photoshoots, and events  
✅ **History Timeline** - Journey of BTS from debut to present  
✅ **Latest News** - Breaking news and updates about BTS and its members  
✅ **Awards & Achievements** - Recognition and awards won by BTS  
✅ **Responsive Design** - Mobile-friendly interface that works on all devices  
✅ **Interactive UI** - Smooth animations and user-friendly navigation  

---

## 🛠️ Tech Stack

### Backend
- **Java 17**
- **Spring Boot 4.0.6**
- **Spring Data JPA**
- **Hibernate**
- **H2 Database** (In-memory database)

### Frontend
- **Thymeleaf** (Template Engine)
- **HTML5**
- **CSS3**
- **JavaScript (Vanilla)**
- **Font Awesome Icons**

### Build Tool
- **Maven**

---

## 📁 Project Structure

```
bts/
├── src/
│   ├── main/
│   │   ├── java/app/
│   │   │   ├── BtsApplication.java          (Main Application Class)
│   │   │   ├── model/                        (Entity Classes)
│   │   │   │   ├── Song.java
│   │   │   │   ├── Video.java
│   │   │   │   ├── Concert.java
│   │   │   │   ├── Image.java
│   │   │   │   ├── History.java
│   │   │   │   ├── News.java
│   │   │   │   └── Award.java
│   │   │   ├── repository/                   (Database Access Layer)
│   │   │   │   ├── SongRepository.java
│   │   │   │   ├── VideoRepository.java
│   │   │   │   ├── ConcertRepository.java
│   │   │   │   ├── ImageRepository.java
│   │   │   │   ├── HistoryRepository.java
│   │   │   │   ├── NewsRepository.java
│   │   │   │   └── AwardRepository.java
│   │   │   ├── service/                      (Business Logic Layer)
│   │   │   │   ├── SongService.java
│   │   │   │   ├── VideoService.java
│   │   │   │   ├── ConcertService.java
│   │   │   │   ├── ImageService.java
│   │   │   │   ├── HistoryService.java
│   │   │   │   ├── NewsService.java
│   │   │   │   └── AwardService.java
│   │   │   ├── controller/                   (Web Layer)
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── SongController.java
│   │   │   │   ├── VideoController.java
│   │   │   │   ├── ConcertController.java
│   │   │   │   ├── ImageController.java
│   │   │   │   ├── HistoryController.java
│   │   │   │   ├── NewsController.java
│   │   │   │   └── AwardController.java
│   │   │   └── config/                       (Configuration)
│   │   │       └── DataInitializer.java      (Sample Data)
│   │   ├── resources/
│   │   │   ├── templates/                    (Thymeleaf HTML Templates)
│   │   │   │   ├── index.html                (Home Page)
│   │   │   │   ├── layout.html               (Layout Template)
│   │   │   │   ├── songs/
│   │   │   │   │   ├── list.html
│   │   │   │   │   └── detail.html
│   │   │   │   ├── videos/
│   │   │   │   │   ├── list.html
│   │   │   │   │   └── detail.html
│   │   │   │   ├── concerts/
│   │   │   │   │   ├── list.html
│   │   │   │   │   └── detail.html
│   │   │   │   ├── images/
│   │   │   │   │   ├── list.html
│   │   │   │   │   └── detail.html
│   │   │   │   ├── history/
│   │   │   │   │   ├── list.html
│   │   │   │   │   └── detail.html
│   │   │   │   ├── news/
│   │   │   │   │   ├── list.html
│   │   │   │   │   └── detail.html
│   │   │   │   └── awards/
│   │   │   │       ├── list.html
│   │   │   │       └── detail.html
│   │   │   ├── static/
│   │   │   │   ├── css/
│   │   │   │   │   └── style.css             (Main Stylesheet)
│   │   │   │   └── js/
│   │   │   │       └── script.js             (JavaScript)
│   │   │   └── application.properties        (Configuration File)
│   └── test/
│       └── java/app/
│           └── BtsApplicationTests.java
├── pom.xml                                   (Maven Configuration)
├── mvnw                                      (Maven Wrapper - Linux/Mac)
├── mvnw.cmd                                  (Maven Wrapper - Windows)
└── README.md
```

---

## 🚀 Step-by-Step Setup Guide

### Prerequisites
- **Java 17** or higher installed
- **Maven** installed (or use the provided Maven wrapper)
- **Git** (optional, for cloning)
- Modern web browser (Chrome, Firefox, Safari, Edge)

### Step 1: Navigate to Project Directory
```bash
cd f:\ProjectWeb\bts\bts
```

### Step 2: Build the Project
Using Maven wrapper (Windows):
```bash
mvnw clean install
```

Using Maven wrapper (Linux/Mac):
```bash
./mvnw clean install
```

Or using installed Maven:
```bash
mvn clean install
```

### Step 3: Run the Application
Using Maven wrapper (Windows):
```bash
mvnw spring-boot:run
```

Using Maven wrapper (Linux/Mac):
```bash
./mvnw spring-boot:run
```

Or using installed Maven:
```bash
mvn spring-boot:run
```

### Step 4: Access the Application
Open your browser and navigate to:
```
http://localhost:8080/
```

The home page should load with sample BTS data!

---

## 📖 Using the Application

### 🏠 Home Page
- View featured news, videos, concerts, and songs
- Quick access to all sections
- Browse all categories with the "Explore More" section

### 🎵 Songs Section
- Browse all BTS songs with album information
- Click on any song to see detailed information
- Links to watch on YouTube and listen on Spotify

### 🎥 Videos Section
- View official music videos and documentaries
- See video details including upload date and view count
- Direct links to YouTube videos

### 🎤 Concerts Section
- Find information about BTS concerts and tours
- Details about venue, date, and location
- Links to ticket purchasing platforms

### 📷 Gallery Section
- Browse BTS photos
- Filter by category (Concerts, Photoshoots, Albums, Events)
- View high-quality images

### 📜 History Section
- Timeline of BTS journey
- Major milestones and achievements
- Year-by-year progression

### 📰 News Section
- Latest news and updates
- Full article reading
- Source information

### 🏆 Awards Section
- All awards and recognitions won by BTS
- Award categories and awarding bodies
- Year-wise organization

---

## 🔄 Database Information

### H2 Database
The application uses H2 (In-Memory Database) which automatically:
- Creates tables on startup
- Populates sample data via `DataInitializer.java`
- Stores data in memory (resets when application restarts)

### Access H2 Console
To view/manage the database directly:
```
http://localhost:8080/h2-console
```

**H2 Console Settings:**
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **User Name:** `sa`
- **Password:** (leave empty)

---

## 🎨 Customization Guide

### Adding New Songs
1. Open `DataInitializer.java`
2. Add a new Song object in `initializeSongs()` method:
```java
Song newSong = new Song();
newSong.setTitle("Song Title");
newSong.setArtist("BTS");
newSong.setAlbum("Album Name");
newSong.setReleaseYear("2024");
newSong.setDuration("3:45");
newSong.setGenre("Pop");
newSong.setDescription("Song description");
newSong.setYoutubeUrl("YouTube URL");
newSong.setSpotifyUrl("Spotify URL");
newSong.setImageUrl("Image URL");
songService.saveSong(newSong);
```

### Customizing Styles
Edit `src/main/resources/static/css/style.css` to change:
- Colors (update `--primary-color`, `--secondary-color`, etc.)
- Fonts and typography
- Layout and spacing
- Responsive breakpoints

### Modifying Templates
Edit HTML files in `src/main/resources/templates/` to:
- Change layout
- Modify text and content
- Update navigation
- Adjust structure

---

## 🔧 Adding New Features

### Add a New Content Section (e.g., Members)
1. **Create Entity Class** (`Member.java`)
2. **Create Repository** (`MemberRepository.java`)
3. **Create Service** (`MemberService.java`)
4. **Create Controller** (`MemberController.java`)
5. **Create Templates** (HTML files in templates folder)
6. **Update Navigation** in layout template

---

## 📱 Responsive Design Features

The website is fully responsive and works on:
- **Desktop** (1920px and above)
- **Laptop** (1200px to 1920px)
- **Tablet** (768px to 1200px)
- **Mobile** (320px to 768px)

Media queries are defined in `style.css` for optimal viewing on all devices.

---

## 🐛 Troubleshooting

### Application won't start
- Ensure Java 17 is installed: `java -version`
- Check if port 8080 is available
- Clear Maven cache: `mvn clean`

### H2 Database not working
- Check application.properties file
- Ensure all dependencies are installed
- Restart the application

### Styles not loading
- Clear browser cache (Ctrl+Shift+Delete)
- Check if CSS file is in correct location
- Verify file permissions

### Data not displaying
- Confirm DataInitializer ran successfully
- Check browser console for JavaScript errors
- Verify Thymeleaf templates are syntactically correct

---

## 📦 Dependencies

Key Maven dependencies used:
- `spring-boot-starter-web` - Web framework
- `spring-boot-starter-thymeleaf` - Template engine
- `spring-boot-starter-data-jpa` - Database access
- `h2` - In-memory database
- `lombok` - Java annotations library

---

## 📝 Future Enhancement Ideas

1. **Admin Panel** - Add/Edit/Delete content via web interface
2. **User Authentication** - Login system for users
3. **Comments & Reviews** - Allow fans to comment on songs/videos
4. **Search Functionality** - Advanced search across all sections
5. **API Endpoints** - RESTful APIs for mobile apps
6. **Email Notifications** - Newsletter and alerts
7. **Social Media Integration** - Share on social platforms
8. **Database Migration** - Move from H2 to MySQL/PostgreSQL
9. **Caching** - Improve performance with caching
10. **Testing** - Unit and integration tests

---

## 📄 License

This project is created for educational purposes and BTS fan appreciation. 

---

## 🤝 Support & Contribution

For bugs, features, or improvements:
1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

---

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Thymeleaf Documentation](https://www.thymeleaf.org)
- [Maven Documentation](https://maven.apache.org)
- [H2 Database](https://h2database.com)
- [BTS Official Website](https://www.bts.bighitentertainment.com)

---

**Happy exploring the BTS universe! 💜**

For any questions or issues, feel free to reach out or check the Spring Boot documentation.

Last Updated: May 2024
