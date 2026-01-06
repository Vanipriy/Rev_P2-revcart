# RevCart - E-commerce Microservices Application

A full-stack e-commerce application built with Spring Boot microservices and Angular frontend, featuring OAuth2 authentication with Google.

## 🚀 Features

- **Microservices Architecture** - Scalable backend services
- **OAuth2 Authentication** - Google login integration
- **JWT Security** - Secure token-based authentication
- **Real-time Notifications** - WebSocket integration
- **Admin Dashboard** - Complete admin management
- **Order Management** - Full order lifecycle
- **Payment Integration** - Secure payment processing
- **Delivery Tracking** - Real-time delivery updates

## 🏗️ Architecture

### Backend Services (Port 8080-8090)
- **API Gateway** (8080) - Route management
- **Auth Service** (8081) - Authentication & OAuth2
- **User Service** (8082) - User management
- **Product Service** (8083) - Product catalog
- **Cart Service** (8084) - Shopping cart
- **Order Service** (8085) - Order processing
- **Payment Service** (8086) - Payment handling
- **Notification Service** (8087) - Real-time notifications
- **Delivery Service** (8088) - Delivery management
- **Analytics Service** (8089) - Analytics & reporting
- **Admin Service** (8090) - Admin operations

### Frontend (Port 4200)
- **Angular 18** - Modern web framework
- **Responsive Design** - Mobile-first approach
- **Real-time Updates** - WebSocket integration

## 🛠️ Prerequisites

- **Java 17+**
- **Node.js 18+**
- **MySQL 8.0+**
- **Consul** (for service discovery)
- **Google Cloud Console** (for OAuth2)

## ⚙️ Setup Instructions

### 1. Clone Repository
```bash
git clone <repository-url>
cd RevCart-P2
```

### 2. Environment Configuration
```bash
# Copy environment template
cp .env.example .env

# Edit .env with your configurations
```

### 3. Google OAuth2 Setup
1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing
3. Enable Google+ API
4. Create OAuth 2.0 credentials
5. Add authorized redirect URI: `http://localhost:8081/login/oauth2/code/google`
6. Update `.env` with your client ID and secret

### 4. Database Setup
```sql
CREATE DATABASE revcart_auth;
CREATE DATABASE revcart_products;
CREATE DATABASE revcart_orders;
-- Add other databases as needed
```

### 5. Start Services

#### Backend Services
```bash
# Start Consul
consul agent -dev

# Start each microservice
cd microservices/auth-service
mvn spring-boot:run

# Repeat for other services
```

#### Frontend
```bash
cd revcart-frontend
npm install
ng serve
```

## 🔐 OAuth2 Authentication Flow

1. User clicks "Login with Google"
2. Redirects to Google OAuth2 authorization
3. User authorizes application
4. Google redirects back with authorization code
5. Backend exchanges code for user info
6. JWT token generated and returned
7. Frontend stores token and updates UI

## 📱 Usage

### For Customers
1. **Browse Products** - View product catalog
2. **Google Login** - Quick OAuth2 authentication
3. **Add to Cart** - Manage shopping cart
4. **Checkout** - Secure payment process
5. **Track Orders** - Real-time order updates

### For Admins
1. **Dashboard** - Analytics and insights
2. **Product Management** - CRUD operations
3. **Order Management** - Process orders
4. **User Management** - Manage customers
5. **Delivery Tracking** - Monitor deliveries

## 🌐 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/signup` - User registration
- `GET /oauth2/authorization/google` - Google OAuth2 login

### Products
- `GET /api/products` - List products
- `POST /api/products` - Create product (Admin)
- `PUT /api/products/{id}` - Update product (Admin)

### Orders
- `POST /api/orders` - Create order
- `GET /api/orders` - List user orders
- `GET /api/orders/{id}` - Get order details

## 🔧 Configuration

### Environment Variables
```bash
# Database
DB_USERNAME=root
DB_PASSWORD=your_password

# OAuth2
GOOGLE_CLIENT_ID=your_client_id
GOOGLE_CLIENT_SECRET=your_client_secret

# JWT
JWT_SECRET=your_jwt_secret

# Email
MAIL_USERNAME=your_email
MAIL_PASSWORD=your_password
```

## 🚀 Deployment

### Docker (Optional)
```bash
# Build and run with Docker Compose
docker-compose up -d
```

### Production
1. Update environment variables for production
2. Configure SSL certificates
3. Set up load balancer
4. Configure database clustering
5. Set up monitoring and logging

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👥 Team

- **Developer** - Full-stack development
- **UI/UX** - Design and user experience
- **DevOps** - Infrastructure and deployment

## 📞 Support

For support, email support@revcart.com or create an issue in the repository.

---

**RevCart** - Building the future of e-commerce 🛒