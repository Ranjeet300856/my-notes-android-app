package com.example.mynotes.screens

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import com.example.mynotes.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mynotes.ui.theme.AppGradient
import com.example.mynotes.ui.theme.AppIcon
import com.example.mynotes.viewmodel.MainViewModel

//Welcome Screen
@Composable
fun WelcomeScreen(mainViewModel: MainViewModel, onboardingCompleted: () -> Unit) {
    val configuration = LocalConfiguration.current
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.welcome_bg),
            contentDescription = "Welcome",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        if(configuration.orientation == Configuration.ORIENTATION_PORTRAIT) {
            WelcomePortrait(mainViewModel, onboardingCompleted)
        } else {
            WelcomeLandscape(mainViewModel, onboardingCompleted)
        }
    }
}

//On Portrait
@Composable
fun WelcomePortrait(mainViewModel: MainViewModel, onboardingCompleted: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(bottom = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LogoImage(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        )

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Your Thoughts,\n Beautifully Organized",
            color = Color(0xFFD0C5E8),
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )

        StartButton(
            onboardingCompleted = onboardingCompleted,
            modifier = Modifier.weight(0.7f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom,
            mainViewModel = mainViewModel
        )

        Spacer(modifier = Modifier.height(15.dp))
        DeveloperCredit()
    }
}


//On Landscape
@Composable
fun WelcomeLandscape(mainViewModel: MainViewModel, onboardingCompleted: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxSize(),
    ) {
        LogoImage(
            modifier = Modifier.weight(0.4f)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically)
        )

        StartButton(
            onboardingCompleted = onboardingCompleted,
            mainViewModel = mainViewModel,
            modifier = Modifier.weight(0.6f)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(30.dp, Alignment.CenterVertically),
            showText = true,
        )
    }
}

//Logo Image
@Composable
fun LogoImage(
    modifier: Modifier,
    verticalArrangement: Arrangement.Vertical,
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally
) {
    Column(
        modifier = modifier,
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment
    ) {
        Image(
            painter = painterResource(id = R.drawable.main_icon),
            contentDescription = "Main Notes Icon",
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = Color.White
                    )
                ) {
                    append("My")
                }

                withStyle(
                    style = SpanStyle(
                        brush = AppGradient
                    )
                ) {
                    append("Notes")
                }
            },

            fontSize = 46.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.sp
        )
    }
}

//Developer Credit
@Composable
fun DeveloperCredit() {
    Text(
        text = "Developed by Ranjeet Suthar",
        fontSize = 18.sp,
        color = Color(0xFFD0C5E8),
        fontWeight = FontWeight.Normal
    )
}

//Start Button
@Composable
fun StartButton(
    modifier: Modifier,
    horizontalAlignment: Alignment.Horizontal,
    verticalArrangement: Arrangement.Vertical,
    showText: Boolean = false,
    mainViewModel: MainViewModel,
    onboardingCompleted: () -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = verticalArrangement
    ) {
        if(showText) {
            Text(
                text = "Your Thoughts, Beautifully Organized.",
                color = Color(0xFFD0C5E8),
                fontSize = 22.sp,
                textAlign = TextAlign.Center
            )
        }

        Button(
            onClick = {
                mainViewModel.completeOnboarding()
                onboardingCompleted()
            },
            modifier = Modifier.fillMaxWidth(0.8f)
                .height(56.dp),
            shape = RoundedCornerShape(50.dp),
            contentPadding = PaddingValues(0.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
                    .clip(RoundedCornerShape(50.dp))
                    .background(brush = AppGradient),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Get Started",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    AppIcon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Get Started"
                    )
                }
            }
        }

        if(showText) DeveloperCredit()
    }
}