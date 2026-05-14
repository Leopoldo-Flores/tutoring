package com.example.project

import android.os.Bundle
import android.widget.Toast

// Basic Android activity imports
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// Compose UI imports
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

// Navigation imports
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

// Icons for bottom navigation
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search

/*
    MainActivity is the starting point of the app.
    ComponentActivity is an Android screen/activity.
*/
class MainActivity : ComponentActivity() {

    /*
        onCreate runs when the app first starts.

        setContent {
            Everything inside becomes visible on screen.
            This is where Compose UI is created.
    */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            /*
                rememberNavController()
                Creates the navigation controller.

                navController controls movement between screens.
            */
            val navController = rememberNavController()

            /*
                NavHost controls all app navigation.

                startDestination decides the first screen shown.
            */
            NavHost(
                navController = navController,
                startDestination = "login"
            ) {

                /*
                    composable creates a screen route/page.

                    When the route name is called,
                    this screen appears.
                */
                composable("login") {
                    LoginScreen(navController)
                }

                composable("register") {
                    RegisterScreen(navController)
                }

                composable("playlist") {
                    PlaylistScreen(navController)
                }

                composable("search") {
                    SearchScreen(navController)
                }

                composable("profile") {
                    ProfileScreen(navController)
                }
            }
        }
    }
}

/*
    @Composable means this function creates UI.

    LoginScreen:
    This screen lets the user type a username/password
    and navigate into the app.
*/
@Composable
fun LoginScreen(navController: NavHostController) {

    /*
        remember + mutableStateOf

        remember:
        Keeps data saved during recomposition.

        mutableStateOf:
        Creates changeable data/state.

        These are used for text field inputs.
    */
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    /*
        LocalContext.current
        Gives access to Android context.

        Needed for Toast messages.
    */
    val context = LocalContext.current

    /*
        Column:
        Places items vertically on screen.

        Modifier:
        Used to customize UI layout/design.

        fillMaxSize():
        Makes UI take full screen.

        padding():
        Adds spacing around content.

        Arrangement.Center:
        Centers items vertically.

        Alignment.CenterHorizontally:
        Centers items horizontally.
    */
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        /*
            Text displays words on screen.
        */
        Text(
            text = "Login Page",
            style = MaterialTheme.typography.headlineMedium
        )

        /*
            Spacer creates empty space between UI elements.
        */
        Spacer(modifier = Modifier.height(20.dp))

        /*
            TextField lets users type information.

            value:
            Current text stored.

            onValueChange:
            Updates text when user types.

            label:
            Small helper text shown inside field.
        */
        TextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        /*
            PasswordVisualTransformation
            Hides password characters.
        */
        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))

        /*
            Button creates clickable UI.

            onClick runs code when button is pressed.

            Toast.makeText()
            Creates a popup confirmation message.

            navController.navigate()
            Moves user to another screen.
        */
        Button(
            onClick = {

                Toast.makeText(
                    context,
                    "Login Successful",
                    Toast.LENGTH_SHORT
                ).show()

                navController.navigate("playlist")
            }
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                navController.navigate("register")
            }
        ) {
            Text("Go To Register")
        }
    }
}

/*
    RegisterScreen:
    Lets the user create an account.
*/
@Composable
fun RegisterScreen(navController: NavHostController) {

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Register Page",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                Toast.makeText(
                    context,
                    "Account Created",
                    Toast.LENGTH_SHORT
                ).show()

                navController.navigate("login")
            }
        ) {
            Text("Create Account")
        }
    }
}

/*
    PlaylistScreen:
    Main home screen after login.

    weight(1f):
    Makes the top section fill available space.

    BottomNavigationBar:
    Reusable bottom menu component.
*/
@Composable
fun PlaylistScreen(navController: NavHostController) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Playlist Page",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("This is where playlists would appear.")
        }

        BottomNavigationBar(navController)
    }
}

/*
    SearchScreen:
    Example search page.
*/
@Composable
fun SearchScreen(navController: NavHostController) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Search Page",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("Search for music here.")
        }

        BottomNavigationBar(navController)
    }
}

/*
    ProfileScreen:
    Example profile page.
*/
@Composable
fun ProfileScreen(navController: NavHostController) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),

            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Profile Page",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("User profile information goes here.")
        }

        BottomNavigationBar(navController)
    }
}

/*
    BottomNavigationBar:
    Reusable bottom menu/navigation.

    NavigationBar:
    Holds navigation items.

    NavigationBarItem:
    Creates clickable menu buttons.

    Icon:
    Displays an image/icon.
*/
@Composable
fun BottomNavigationBar(navController: NavHostController) {

    NavigationBar {

        NavigationBarItem(
            selected = false,

            onClick = {
                navController.navigate("playlist")
            },

            icon = {
                Icon(
                    Icons.Default.Home,
                    contentDescription = "Playlist"
                )
            },

            label = {
                Text("Playlist")
            }
        )

        NavigationBarItem(
            selected = false,

            onClick = {
                navController.navigate("search")
            },

            icon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = "Search"
                )
            },

            label = {
                Text("Search")
            }
        )

        NavigationBarItem(
            selected = false,

            onClick = {
                navController.navigate("profile")
            },

            icon = {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Profile"
                )
            },

            label = {
                Text("Profile")
            }
        )
    }
}