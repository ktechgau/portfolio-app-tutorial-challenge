package com.example.myportfolioapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myportfolioapp.ui.theme.MyPortfolioAppTheme
import java.util.Date

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyPortfolioAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Portfolio(modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Portfolio(modifier: Modifier = Modifier) {
    //Adding mutable states to pic and text so that when the button is clicked it acts accordingly
    var currentStep by remember{ mutableStateOf(1)}

    val imageResource = when (currentStep){
        1 -> R.drawable.screenshot_20251126_164007
        2 -> R.drawable.next_keyboard
        3 -> R.drawable.composequadrant
        else -> {R.drawable.screenshot_20251126_164007}
    }

    val textResource = when (currentStep){
        1 -> R.string.business_card
        2 -> R.string.next_keyboard
        3 -> R.string.composequadrant
        else -> {R.string.business_card}
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        PortfolioImage(
            imageResId = imageResource,
            contentDescription = "Business Card screenshot",
            modifier = Modifier
                .weight(1f)
                .padding(70.dp) //Margin: Pushes border away from the screen edges
                .shadow(
                    elevation = 5.dp,
                    shape = RoundedCornerShape(5.dp)
                )
                .clip(RoundedCornerShape(5.dp)) //clips the image to match the border
        )
        PortfolioDescription(
            descriptionResId = textResource,
            dateOfProject = R.string.business_card_date,
            modifier = Modifier
                .padding(horizontal = 70.dp) //Only pads left and right of screen!
        )
        Spacer(modifier = Modifier.height(20.dp))
        NavigationButtons(
            modifier = Modifier,
            onPreviousClick = {
                // If current step is 1, the previous button goes to 3, otherwise it goes back one step
                if (currentStep == 1){
                    currentStep = 3
                } else{
                    currentStep --
                }
            },
            onNextClick = {
                // If current step is on 3, the next button goes to 1, otherwise if goes up a step
                if (currentStep == 3){
                    currentStep = 1
                } else{
                    currentStep ++
                }
            }
        )
    }
}

@Composable
internal fun PortfolioImage(
    imageResId: Int,
    contentDescription: String,
    modifier: Modifier = Modifier
){
    Image(
        painter = painterResource(imageResId),
        contentDescription = contentDescription,
        modifier = modifier
    )
}

@Composable
internal fun PortfolioDescription(
    descriptionResId: Int,
    dateOfProject: Int,
    modifier: Modifier = Modifier
){
    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            fontSize = 12.sp,
            text = stringResource(descriptionResId),
            textAlign = TextAlign.Center
        )
        Text(
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            text = stringResource(dateOfProject)
        )
    }
}

@Composable
internal fun NavigationButtons(
    modifier: Modifier = Modifier,
    // "I am expecting a variable named onPreviousClick. It must be a function that takes no inputs () and returns nothing Unit."
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
    ){
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Button(
            onClick = {onPreviousClick()}){
            Text(stringResource(R.string.nav_button_one))
        }

        Spacer(modifier = Modifier.width(20.dp)) // adds space between the buttons
        Button(
            onClick = {onNextClick()}){
            Text(stringResource(R.string.nav_button_two))
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyPortfolioAppTheme {
        Portfolio()
    }
}