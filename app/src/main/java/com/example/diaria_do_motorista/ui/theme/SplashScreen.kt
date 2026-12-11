package com.example.diaria_do_motorista.ui.theme

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.diaria_do_motorista.R
import kotlinx.coroutines.delay

@Composable
fun AppSplashScreen(
    onTimeout: () -> Unit,
    modifier: Modifier = Modifier
){
    //ANIMAÇÃO PARA FADE IN
    val alphaAnimation = remember { Animatable(0f) }
    //EFEITO PARA EXECUTAR ANIMAÇAÕ E TIMEOUT
    LaunchedEffect(Unit) {
        // Animação de entrada
        alphaAnimation.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 800,
                easing = FastOutSlowInEasing
            )
        )
        //AGUARDA 2 SEGUNDOS
        delay(200)
        //CHAMA CALLBACK PARA NAVEGAR
        onTimeout()
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (MaterialTheme.colorScheme.background == Color.White){
                    Color(0xff2196f3)
                }else{
                    Color(0xff1565c0)
                }
            ),
        contentAlignment = Alignment.Center
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            //LOGO
            Image(
                painter = painterResource(id = R.drawable.ic_logo),
                contentDescription = "Logo do App",
                modifier = Modifier
                    .size(150.dp)
                    .alpha(alphaAnimation.value)
            )
            Spacer(modifier = Modifier.height(24.dp))
            //TITULO DO APP
            Text(
                text = "Diária do Motorista",
                color =  Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.alpha(alphaAnimation.value)
            )
            Spacer(modifier = Modifier.height(8.dp))
          //SUBTITULO
            Text(
                text = "Sua gestão de diárias simplificada",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 16.sp,
                modifier = Modifier.alpha(alphaAnimation.value)
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Loading indicator
            CircularProgressIndicator(
                modifier = Modifier
                    .size(48.dp)
                    .alpha(alphaAnimation.value),
                color = Color.White,
                strokeWidth = 4.dp
            )
        }
    }
}
