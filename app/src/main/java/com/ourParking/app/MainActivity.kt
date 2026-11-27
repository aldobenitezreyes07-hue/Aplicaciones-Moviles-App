package com.example.ourparking
//8.el patrón Inyección de dependencias
//16.se realiza mediante un enum class Screen, una variable de estado y un bloque when.
//19.El punto de entrada de la aplicación es la Activity que Android inicia cuando el
// usuario abre la aplicación.
//22@Composable: identifica una función que construye una parte de la interfaz de usuario.
//@Preview: permite visualizar una función Composable en
// Android Studio sin ejecutar la aplicación en un emulador.
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import com.ourParking.app.di.DatabaseModule
import com.ourParking.app.ui.screens.HomeScreen
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.ourParking.app.ui.screens.RegistroScreen
import com.ourParking.app.ui.screens.TipoUsuarioScreen
import com.ourParking.app.ui.screens.HomeConductorScreen
import com.ourParking.app.ui.screens.RegistroEspacioScreen
import com.ourParking.app.ui.screens.HomePropietarioScreen






private enum class Screen {
    ONBOARDING,
    LOGIN,
    REGISTER,
    USER_TYPE,
    HOME,
    HOME_CONDUCTOR,
    REGISTRO_ESPACIO,
    HOME_PROPIETARIO
}
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        DatabaseModule.inicializar(applicationContext)

        setContent {
            OurParkingTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    OurParkingApp()
                }
            }
        }
    }
}
//23.Se declara mediante funciones que utilizan la anotación @Composable.
@Composable
private fun OurParkingApp() {

    var screen by remember {
        mutableStateOf(Screen.ONBOARDING)
    }

    when (screen) {

        Screen.ONBOARDING -> OnboardingScreen(
            onFinish = {
                screen = Screen.LOGIN
            }
        )

        Screen.LOGIN -> LoginScreen(
            onLoginSuccess = {
                screen = Screen.HOME
            },
            onRegister = {
                screen = Screen.REGISTER
            }
        )

        Screen.REGISTER -> RegistroScreen(
            onCrearCuenta = {
                screen = Screen.USER_TYPE
            },
            onRegresar = {
                screen = Screen.LOGIN
            }
        )

        Screen.USER_TYPE -> TipoUsuarioScreen(
            onContinuar = { tipo ->

                if (tipo == "Conductor") {
                    screen = Screen.HOME_CONDUCTOR
                } else {
                    screen = Screen.REGISTRO_ESPACIO
                }

            },
            onRegresar = {
                screen = Screen.REGISTER
            }
        )

        Screen.HOME_CONDUCTOR -> HomeConductorScreen()

        Screen.REGISTRO_ESPACIO -> RegistroEspacioScreen(
            onTerminar = {
                screen = Screen.HOME_PROPIETARIO
            },
            onRegresar = {
                screen = Screen.USER_TYPE
            }
        )

        Screen.HOME_PROPIETARIO -> HomePropietarioScreen()

        Screen.HOME -> HomeScreen()
    }
}
private data class OnboardingPage(
    val title: Int,
    val description: Int,
    val symbol: String,
    val accent: Color
)

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
private fun OnboardingScreen(onFinish: () -> Unit) {
    val pages = listOf(
        OnboardingPage(
            R.string.onboarding_find_title,
            R.string.onboarding_find_description,
            "📍",
            MaterialTheme.colorScheme.primary
        ),
        OnboardingPage(
            R.string.onboarding_reserve_title,
            R.string.onboarding_reserve_description,
            "▣",
            MaterialTheme.colorScheme.tertiary
        ),
        OnboardingPage(
            R.string.onboarding_rent_title,
            R.string.onboarding_rent_description,
            "⌂",
            MaterialTheme.colorScheme.secondary
        )
    )
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        TextButton(
            onClick = onFinish,
            modifier = Modifier.align(Alignment.TopEnd).padding(top = 28.dp, end = 20.dp)
        ) {
            Text(stringResource(R.string.onboarding_skip))
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            val item = pages[page]
            Column(
                modifier = Modifier.fillMaxSize().padding(horizontal = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .clip(RoundedCornerShape(30.dp))
                        .background(item.accent.copy(alpha = 0.10f)),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier.size(105.dp).clip(CircleShape)
                            .background(item.accent.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(item.symbol, fontSize = 54.sp, color = item.accent)
                    }
                }
                Spacer(Modifier.height(34.dp))
                Text(
                    text = stringResource(item.title),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(item.description),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 22.sp
                )
            }
        }

        Column(
            modifier = Modifier.align(Alignment.BottomCenter)
                .fillMaxWidth().padding(start = 28.dp, end = 28.dp, bottom = 42.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(pages.size) { index ->
                    Box(
                        modifier = Modifier
                            .width(if (pagerState.currentPage == index) 22.dp else 7.dp)
                            .height(7.dp)
                            .clip(CircleShape)
                            .background(
                                if (pagerState.currentPage == index)
                                    pages[index].accent
                                else MaterialTheme.colorScheme.outlineVariant
                            )
                    )
                }
            }
            Spacer(Modifier.height(30.dp))
            Button(
                onClick = {
                    if (pagerState.currentPage == pages.lastIndex) onFinish()
                    else scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    if (pagerState.currentPage == pages.lastIndex)
                        stringResource(R.string.onboarding_start)
                    else stringResource(R.string.onboarding_next)
                )
            }
        }
    }
}

@Composable
private fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onRegister: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var mostrarAviso by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().weight(0.34f)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier.size(62.dp).clip(RoundedCornerShape(18.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text("📍", fontSize = 30.sp)
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "OurParking",
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    stringResource(R.string.login_tagline),
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth().weight(0.66f)
                .padding(horizontal = 24.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; message = null },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(stringResource(R.string.email_label)) },
                placeholder = { Text(stringResource(R.string.email_hint)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(Modifier.height(14.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; message = null },
                modifier = Modifier.fillMaxWidth(),
                label = { Text(stringResource(R.string.password_label)) },
                placeholder = { Text(stringResource(R.string.password_hint)) },
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Filled.VisibilityOff
                                else Icons.Filled.Visibility,
                            contentDescription = stringResource(
                                if (passwordVisible) R.string.hide_password else R.string.show_password
                            )
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                shape = RoundedCornerShape(12.dp)
            )
            /*Posible error 1*/

            val forgotMessage = stringResource(R.string.forgot_message)

            TextButton(
                onClick = onRegister
            ) {
                Text("Registrarse")
            }
            /*posible error 2*/

            val emailError = stringResource(R.string.email_error)
            val passwordError = stringResource(R.string.password_error)
            val loginSuccess = stringResource(R.string.login_success)

            Button(
                onClick = {
                    message = when {
                        !android.util.Patterns.EMAIL_ADDRESS
                            .matcher(email)
                            .matches() -> emailError

                        password.length < 6 -> passwordError

                        else -> {
                            onLoginSuccess()
                            loginSuccess
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(stringResource(R.string.login_button))
            }

            message?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                HorizontalDivider(modifier = Modifier.weight(1f))
                Text(
                    stringResource(R.string.or_continue),
                    modifier = Modifier.padding(horizontal = 12.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                HorizontalDivider(modifier = Modifier.weight(1f))
            }
            Spacer(Modifier.height(14.dp))
            /*posible error 3*/
            val googleMessage = stringResource(R.string.social_message, "Google")
            val appleMessage = stringResource(R.string.social_message, "Apple")

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = { message = googleMessage },
                    modifier = Modifier.weight(1f)
                ) { Text(stringResource(R.string.google)) }
                OutlinedButton(
                    onClick = { message = appleMessage },
                    modifier = Modifier.weight(1f)
                ) { Text(stringResource(R.string.apple)) }
            }
            Spacer(Modifier.height(12.dp))
            /*posible error 4*/
            val registerMessage = stringResource(R.string.register_message)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(R.string.no_account),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                TextButton(onClick = { message = registerMessage }) {
                    Text(stringResource(R.string.register), fontWeight = FontWeight.Bold)
                }
                TextButton(
                    onClick = { mostrarAviso = true }
                ) {
                    Text("Aviso de privacidad")
                }
            }
        }
    }
    if (mostrarAviso) {
        AlertDialog(
            onDismissRequest = { mostrarAviso = false },
            title = {
                Text("Aviso de privacidad")
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(
                        rememberScrollState()
                    )
                ) {
                    Text(
                        text = """

                        OURPARKING

                        Aviso de privacidad

                        OurParking informa que los datos personales proporcionados por los usuarios serán utilizados para el funcionamiento de la aplicación, administración de cuentas y servicios de estacionamiento.

                        Datos que podemos recopilar:
                        • Nombre.
                        • Correo electrónico.
                        • Contraseña.
                        • Ubicación, cuando el usuario autorice su uso.

                        Finalidades:
                        • Crear y administrar cuentas.
                        • Permitir la búsqueda de estacionamientos.
                        • Facilitar reservaciones.
                        • Mostrar información de estacionamientos disponibles.
                        • Mejorar el funcionamiento de la aplicación.

                        Protección de datos:
                        Los datos serán tratados de manera responsable y se procurará protegerlos contra accesos no autorizados.

                        Derechos del usuario:
                        El usuario podrá solicitar acceso, rectificación, cancelación u oposición al tratamiento de sus datos personales (derechos ARCO).

                        Contacto:
                        [Agregar correo de contacto del responsable]

                        Responsable:
                        [Agregar nombre del responsable y domicilio]

                        Este aviso podrá actualizarse cuando sea necesario.

                    """.trimIndent()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { mostrarAviso = false }
                ) {
                    Text("Cerrar")
                }
            }
        )
    }
}

@Composable
private fun getStringSafe(id: Int, vararg args: String): String {
    val context = androidx.compose.ui.platform.LocalContext.current
    return context.getString(id, *args)
}