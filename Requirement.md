🦷 Dental Clinic SaaS – Feature List (Multi-Tenant)
🎯 User Roles
- Super Admin (SaaS Owner)
- Clinic Admin
- Dentist
- Staff / Receptionist
- Patient (Mobile App / Web)
🧱 Core Architecture (Must-Have)
- Multi-tenant architecture (data isolation per clinic)
- Role-Based Access Control (RBAC)
- API-first design (mobile-ready)
- PDPA / HIPAA-ready compliance
---------------------------------------------------
Rule for Implement
- Must use Spring boot 4.x and Java 25
- Code coverage 100%
- All of API must have unit test with Mockito (slide test)
- All of API must have integration test with RestTestClient
- If you don't understand, you have a question. You have to ask me.
- This project must always start server without error
- All of API Response must be DTO object, must be JSON format and use Mapper for convert Entity to DTO (DTO to Entity too)
- All of API must be documented with Swagger
- All of API must be protected by JWT token
- try to use functional programming
- Must use a Spring boot modulith pattern
---------------------------------------------------
🔹 PHASE 1: MVP (Go-to-Market)
👤 Dentist Module
- [x] Dentist sign up / Login (Email)
- [x] Dentist can work more than one clinic
- [x] Dentist profile
- [x] Dentist gets all by clinic
- [x] Dentist schedules appointment by clinic
- [x] Dentist schedules appointment all clinic
- [x] Dentist can view patient's treatment history
👤 Patient Module
- [x] Sign up / Login (Email)
- [x] Online appointment booking
  - [x] Select clinic
  - [x] Select dentist
  - [x] Select service
- [x] View / reschedule / cancel appointments
- [x] Automated notifications (Email)
- [x] Treatment history
- [x] Online payments
- [x] Digital receipts
🦷 Clinic Operations Module
📅 Appointment Management
- [x] Calendar-based scheduling
- [x] Drag & drop appointments
- [x] Walk-in support
- [x] Auto dentist assignment by service
- [x] Before appointment dentist should check dentist availability
- [x] Before appointment should check clinic availability
📋 Basic Dental EMR
- [x] Patient profiles
- [x] Tooth chart
- [x] Diagnosis & clinical notes
- [x] Image / X-ray attachments
💼 Clinic Admin Module
- [x] Clinic profile management
- [x] Dentist & staff management
- [x] Service & pricing configuration
- [x] Business hours setup
- [x] User roles & permissions
💳 Payment Module
- [x] Cash / PromptPay
- [x] Payment status tracking
- [x] Receipt export
📊 Basic Reports
- [x] Daily / monthly revenue
- [x] Patient volume
- [x] Top services
---------------------------------------------------
🔹 PHASE 2: Growth (Differentiation)
📑 Advanced Treatment Planning
- [] Multi-step treatment plans
- [] Total cost estimation
- [] Patient digital consent
- [] Installment & payment scheduling
💬 Communication Module
- [] In-app chat (patient ↔ clinic)
- [] Image & file sharing
- [] Message templates
🎁 CRM & Loyalty
- [] Membership system
- [] Reward points
- [] Coupons & promotions
- [] Automated recall (e.g. 6-month dental check reminders)
📦 Inventory Management
- [] Dental supply inventory
- [] Auto stock deduction per treatment
- [] Low-stock alerts
👥 Staff Management
- [] Shift scheduling
- [] Working hours tracking
- [] Performance reports
  💳 Payment Module
- [] Credit Card
---------------------------------------------------
🔹 PHASE 3: Enterprise / Scale
🌐 Multi-Branch Support
- [] Multiple clinic branches
- [] Shared patient records across branches
- [] Consolidated dashboards
🤖 Automation & AI
- [] AI-assisted X-ray analysis
- [] AI treatment recommendations
- [] AI chatbot for pre-screening
📈 Advanced Analytics
- [] Patient lifetime value (LTV)
- [] Conversion metrics
- [] Revenue forecasting
- [] Churn analysis
🔐 Security & Compliance
- [] PDPA consent management
- [] Audit logs
- [] Data encryption (at rest & in transit)
- [] Backup & disaster recovery
🔧 Super Admin (SaaS Owner)
🧑‍💻 Tenant Management
- [] Create / suspend clinics
- [] Subscription plan management (Free / Pro / Enterprise)
- [] Feature access control per plan
💰 Billing & Subscription
- [] Subscription management
- [] Invoicing
- [] Automated recurring billing
📊 SaaS Dashboard
- [] Number of active clinics
- [] MRR / ARPU
- [] Tenant usage metrics
📱 Platform Support
- [] Web Admin (Clinic back office)
- [] Patient Mobile App
- [] Dentist Mobile App (optional)
- [] White-label public booking page
🧠 Unique Selling Points (USP)
- [] Dental-specific SaaS
- [] PDPA-compliant by design
- [] Mobile-first experience
- [] Multi-clinic & multi-branch ready
- [] Easy integration with payment gateways & LINE