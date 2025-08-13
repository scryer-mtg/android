package se.fzy.scryer_mtg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import se.fzy.scryer_mtg.ui.theme.Blue500
import se.fzy.scryer_mtg.ui.theme.Blue800
import se.fzy.scryer_mtg.ui.theme.Gray50
import se.fzy.scryer_mtg.ui.theme.Gray500
import se.fzy.scryer_mtg.ui.theme.Green500
import se.fzy.scryer_mtg.ui.theme.LocalThemeColors
import se.fzy.scryer_mtg.ui.theme.Red500
import se.fzy.scryer_mtg.ui.theme.Red800
import se.fzy.scryer_mtg.ui.theme.ScryerTheme
import se.fzy.scryer_mtg.ui.theme.ThemeColors

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { ScryerTheme { DemoContent() } }
    }
}

@Composable
fun DemoContent() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            Text(
                "The Scryer",
                modifier = Modifier.padding(horizontal = 8.dp).padding(top = 24.dp),
                style =
                    MaterialTheme.typography.displayLarge.copy(
                        color = MaterialTheme.colorScheme.primary
                    ),
            )
            Text(
                "For Magic the Gathering",
                modifier = Modifier.padding(horizontal = 8.dp),
                style =
                    MaterialTheme.typography.headlineMedium.copy(MaterialTheme.colorScheme.tertiary),
            )
            Text(
                "Press the buttons to change the current theme colors.",
                modifier = Modifier.padding(horizontal = 8.dp),
            )
            Spacer(Modifier.size(16.dp))
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 8.dp)) {
                val themeColorFlow = LocalThemeColors.current

                Button(onClick = { themeColorFlow.value = ThemeColors.Default }) { Text("Default") }
                Spacer(Modifier.size(8.dp))
                Button(onClick = { themeColorFlow.value = ThemeColors(Gray50, Gray500) }) {
                    Text("White")
                }
                Spacer(Modifier.size(8.dp))
                Button(onClick = { themeColorFlow.value = ThemeColors(Blue500, Blue800) }) {
                    Text("Blue")
                }
                Spacer(Modifier.size(8.dp))
                Button(onClick = { themeColorFlow.value = ThemeColors(Red500, Red800) }) {
                    Text("Red")
                }
                Spacer(Modifier.size(8.dp))
                Button(onClick = { themeColorFlow.value = ThemeColors(Red500, Green500) }) {
                    Text("Red/Green")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ScryerTheme { DemoContent() }
}
