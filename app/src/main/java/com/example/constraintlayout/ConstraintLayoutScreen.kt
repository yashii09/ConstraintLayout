package com.example.constraintlayout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun ConstraintLayoutScreen(modifier: Modifier = Modifier.fillMaxSize()) {

    ConstraintLayout{
        // 1- Define the references for the Constrains
        // createRefs(): generates the unquie refernce
        // for the composables, which are then used
        // with 'constrainAs' modifier to specify the
        // constraints
        val (box1, box2, text) = createRefs()

        //GuideLines: Helps you create consistent & adaptive
        //            layouts by positioning elements relative
        //            to a percentage or a specific distance
        //            from the start or end of the parent

        val guidelines1 = createGuidelineFromStart(16.dp ) // or you can pass 0.15f instead of 16.dp

        //Barriers
        val barriers1 = createEndBarrier(box1, box2)





        // 2 - Constrain the First Box
        Box(modifier = Modifier.size(180.dp)
            .background(Color.Red)
            .constrainAs(box1){
                // constrainAs() : allow you to define constraint
                // for a composable relative
                // to other composables or the parent layout.

                // define here the constraints
                top.linkTo(parent.top, margin = 100.dp)
                start.linkTo(guidelines1)
            }
        )

        // 2 Box
        Box(modifier = Modifier.size(180.dp)
            .background(Color.Green)
            .constrainAs(box2){

                //define constraint here
                top.linkTo(box1.bottom, margin = 20.dp)
                start.linkTo(guidelines1)
            }
        )

        // 3 composable -Text
        Text(text = "Hello Constraint Layout",
            modifier = Modifier.constrainAs(text){
                top.linkTo(box2.bottom, margin = 16.dp)
                start.linkTo(barriers1, margin = 16.dp)
            }
        )

        // Chains
        createVerticalChain(
            box1, box2,
            chainStyle = ChainStyle.Spread
        )


    }

}