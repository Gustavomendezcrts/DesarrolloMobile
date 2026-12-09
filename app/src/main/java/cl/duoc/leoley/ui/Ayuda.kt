package cl.duoc.leoley.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import cl.duoc.leoley.ui.components.BarraSuperior
import cl.duoc.leoley.ui.components.MensajeEstado
import cl.duoc.leoley.ui.components.TarjetaContenido
import cl.duoc.leoley.viewmodel.AyudaViewModel

@Composable
fun Ayuda(viewModel: AyudaViewModel, onVolver: () -> Unit) {
    val context = LocalContext.current

    Scaffold(
        topBar = { BarraSuperior(titulo = "Ayuda", onVolver = onVolver) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "¿Tienes un problema o una duda? Escríbenos y te responderemos.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            TarjetaContenido {
                OutlinedTextField(
                    value = viewModel.nombre,
                    onValueChange = { viewModel.cambiarNombre(it) },
                    label = { Text("Nombre") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = viewModel.correo,
                    onValueChange = { viewModel.cambiarCorreo(it) },
                    label = { Text("Correo de contacto") },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = viewModel.mensaje,
                    onValueChange = { viewModel.cambiarMensaje(it) },
                    label = { Text("Mensaje") },
                    placeholder = { Text("Cuéntanos en qué podemos ayudarte...") },
                    minLines = 5,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                if (viewModel.error.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    MensajeEstado(texto = viewModel.error, esError = true)
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (viewModel.datosValidos()) {
                            val intent = Intent(Intent.ACTION_SENDTO).apply {
                                data = Uri.parse("mailto:")
                                putExtra(Intent.EXTRA_EMAIL, arrayOf("gu.mendezc@duocuc.cl", "ar.ruiztagle@duocuc.cl"))
                                putExtra(Intent.EXTRA_SUBJECT, "Ayuda LeoLey - ${viewModel.nombre}")
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    "Correo de contacto: ${viewModel.correo}\n\n${viewModel.mensaje}"
                                )
                            }
                            try {
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                viewModel.ponerError("No se encontró una app de correo")
                            }
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Enviar mensaje")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
