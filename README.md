NoVeggies Android App
NoVeggies is an Android application for browsing and ordering non-vegetarian food items, such as chicken, seawater fish, freshwater fish, and eggs. The app allows users to register, log in, view item categories, place orders, and check order history.
Features

User Authentication: Register and log in with username and password.
Category Browsing: View items in categories like Chicken, Seawater Fish, Freshwater Fish, and Eggs.
Order Placement: Add items to a cart and place orders with SMS confirmation.
Order History: View past orders and their details.
RecyclerView Integration: Displays items in a grid layout for easy browsing.
Backend Integration: Uses Volley to communicate with a PHP-based backend for user data and order management.

Prerequisites

Android Studio
Java 8 or higher
Android SDK
PHP backend server with APIs (e.g., login.php, registration.php, ordersave.php, historyview.php, historyview2.php, cat_read.php)
Dependencies:
Volley (com.android.volley)
RecyclerView (androidx.recyclerview)
SMS permissions for order confirmation



Setup

Clone the repository:git clone https://github.com/abhishekspaswan/NoVeggies-andriod-app.git


Open the project in Android Studio.
Update the Globalclass with the correct backend server IP (e.g., ob.ip for API endpoints).
Sync the project with build.gradle to install dependencies.
Ensure the backend server is running and accessible.
Run the app on an emulator or physical device.

Project Structure

Java Classes:
MainActivity.java: Entry point (currently minimal, may display IP address).
Welcomepage.java: Welcome screen with login/registration options.
Login.java: Handles user login with Volley requests to login.php.
Registration.java: Handles user registration with Volley requests to registration.php.
Dashbord.java: Main dashboard for category selection and navigation.
Category_items.java: Displays items in a selected category using RecyclerView.
RecyclerViewAdapter.java: Adapter for displaying category items.
Order.java: Manages order placement and SMS confirmation.
Orderhistory.java: Displays order history in a ListView.
History_view.java: Shows details of a selected order.


Layouts: XML files in res/layout/ define the UI for each activity.
Globalclass: Stores global variables like user ID, name, and order data.

Usage

Launch the app and navigate to the welcome page.
Register or log in to access the dashboard.
Select a category (e.g., Chicken) to view items.
Add items to the cart and proceed to order placement.
Confirm the order to receive an SMS with order details.
View past orders in the order history section.

Notes

Ensure the backend server is configured with the correct PHP scripts (login.php, registration.php, etc.).
The app requires SMS permissions for sending order confirmation messages.
The Globalclass assumes a valid IP address for the backend server.
Add drawable resources for item images in res/drawable/.
The repository name contains a typo (NoVeggies-andriod-app). Consider renaming to NoVeggies-android-app for clarity.

