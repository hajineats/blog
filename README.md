# Modern Personal Blog 🚀

A sleek and modern personal blog built with Spring Boot (Kotlin) and React (Vite). Features a beautiful, responsive design with modern UI components and smooth animations.

## ✨ Features

- **Modern Design**: Clean, sleek interface with smooth animations
- **Responsive**: Works perfectly on desktop, tablet, and mobile
- **Fast**: Built with Vite for lightning-fast development and builds
- **Type Safe**: Full TypeScript support for better development experience
- **SEO Friendly**: Proper meta tags and semantic HTML
- **Search**: Full-text search functionality
- **Tags**: Organize posts with tags and browse by category
- **Markdown**: Rich content support with syntax highlighting

## 🏗️ Architecture

- **Backend**: Spring Boot 3.2 with Kotlin running on port 8080
- **Frontend**: React 18 with Vite running on port 3000 (proxies to backend)
- **Database**: H2 in-memory database (easily configurable for production)
- **Styling**: Tailwind CSS with custom design system
- **Build System**: Gradle for backend, npm/Vite for frontend

## 📁 Project Structure

```
├── server/                          # Spring Boot Kotlin backend
│   ├── src/main/kotlin/com/blog/
│   │   ├── BlogApplication.kt       # Main application class
│   │   ├── controller/              # REST controllers
│   │   ├── service/                 # Business logic
│   │   ├── repository/              # Data access layer
│   │   ├── model/                   # JPA entities
│   │   └── dto/                     # Data transfer objects
│   ├── src/main/resources/
│   │   ├── application.yml          # Configuration
│   │   └── data.sql                 # Sample data
│   └── build.gradle.kts             # Dependencies and build config
├── client/                          # React Vite frontend
│   ├── src/
│   │   ├── components/              # Reusable UI components
│   │   ├── pages/                   # Page components
│   │   ├── hooks/                   # Custom React hooks
│   │   ├── types/                   # TypeScript type definitions
│   │   ├── utils/                   # Utility functions
│   │   └── App.tsx                  # Main app component
│   ├── package.json                 # Dependencies
│   ├── vite.config.ts               # Vite configuration
│   └── tailwind.config.js           # Tailwind CSS config
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- **Java 17+** (for Spring Boot)
- **Node.js 18+** (for React/Vite)
- **npm or yarn** (package manager)

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd modern-personal-blog
```

### 2. Start the Backend (Spring Boot Kotlin)

```bash
cd server
./gradlew bootRun
```

The backend will start on http://localhost:8080

**API Endpoints:**
- `GET /api/posts` - Get all published posts
- `GET /api/posts/{id}` - Get post by ID
- `GET /api/posts/search?query=...` - Search posts
- `GET /api/posts/tags/{tag}` - Get posts by tag
- `GET /api/posts/tags` - Get all tags

### 3. Start the Frontend (React Vite)

```bash
cd client
npm install
npm run dev
```

The frontend will start on http://localhost:3000 and automatically proxy API calls to the backend.

### 4. Access the Application

Open your browser and navigate to http://localhost:3000

## 🎨 Design Features

- **Modern Typography**: Inter font family for clean readability
- **Color Scheme**: Professional blue and gray palette
- **Animations**: Smooth fade-in and slide-up animations
- **Cards**: Elegant card-based layout with subtle shadows
- **Responsive Grid**: Adaptive layouts for all screen sizes
- **Dark Mode Ready**: Easy to extend with dark mode support

## 🛠️ Development

### Backend Development

```bash
cd server
./gradlew bootRun --continuous  # Auto-restart on changes
```

### Frontend Development

```bash
cd client
npm run dev  # Hot reload enabled by default
```

### Building for Production

**Backend:**
```bash
cd server
./gradlew build
java -jar build/libs/blog-0.0.1-SNAPSHOT.jar
```

**Frontend:**
```bash
cd client
npm run build
npm run preview  # Preview production build
```

## 📝 Sample Content

The application comes with sample blog posts to demonstrate features:
- Welcome post with introduction
- Technical tutorial about Spring Boot and React
- Future trends in web development

## 🔧 Configuration

### Backend Configuration (application.yml)
- Database settings
- Server port configuration
- JPA/Hibernate settings
- Logging levels

### Frontend Configuration
- Vite proxy settings in `vite.config.ts`
- Tailwind CSS customization in `tailwind.config.js`
- TypeScript configuration in `tsconfig.json`

## 🚀 Deployment

This application is ready for deployment to:
- **Heroku** (with PostgreSQL addon)
- **Railway** 
- **Vercel** (frontend) + **Railway** (backend)
- **Docker** containers
- **AWS/GCP/Azure** cloud platforms

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is open source and available under the MIT License.