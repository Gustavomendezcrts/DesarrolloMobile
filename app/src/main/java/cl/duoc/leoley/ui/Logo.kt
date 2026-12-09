package cl.duoc.leoley.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import cl.duoc.leoley.R

@Composable
fun Logo(tamano: Dp) {
    val forma = RoundedCornerShape(28.dp)
    Image(
        painter = painterResource(id = R.drawable.login),
        contentDescription = "Logo de LeoLey",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(tamano)
            .clip(forma)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), forma)
    )
}
