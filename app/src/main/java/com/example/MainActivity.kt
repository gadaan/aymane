package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val navController = rememberNavController()
        NavHost(navController = navController, startDestination = "wallet") {
          composable("wallet") {
            WalletScreen(onNavigate = { route -> navController.navigate(route) })
          }
          composable("add_card") { ScreenPlaceholder("Add Card") }
          composable("security") { ScreenPlaceholder("Security") }
          composable("tokens") { ScreenPlaceholder("Tokens") }
          composable("hce_fix") { ScreenPlaceholder("HCE Fix") }
        }
      }
    }
  }
}

@Composable
fun ScreenPlaceholder(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(title, fontSize = 24.sp)
    }
}

@Composable
fun WalletScreen(onNavigate: (String) -> Unit) {
  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = Background,
    bottomBar = {
        BottomNavigation()
    }
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
        .padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // App Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(AccentLight),
                    contentAlignment = Alignment.Center
                ) {
                    Text("JD", color = AccentDark, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Digital Wallet", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Text("HCE ACTIVE", fontSize = 11.sp, color = TextSecondary)
                }
            }
            Box(
                modifier = Modifier.size(40.dp).clip(CircleShape),
                contentAlignment = Alignment.Center
            ) {
                 Box(Modifier.size(24.dp).border(2.dp, TextSecondary, RoundedCornerShape(4.dp)))
            }
        }

        // Tokenized Card
        TokenCard()
        
        // Quick Actions
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            QuickAction("+", "Add Card", onClick = { onNavigate("add_card") })
            QuickAction("🛡", "Security", onClick = { onNavigate("security") })
            QuickAction("📊", "Tokens", onClick = { onNavigate("tokens") })
            QuickAction("🔄", "HCE Fix", onClick = { onNavigate("hce_fix") })
        }
    }
  }
}

@Composable
fun QuickAction(icon: String, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(8.dp).clickable { onClick() }) {
        Box(
            modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(AccentLight),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 24.sp)
        }
        Text(label, fontSize = 11.sp, color = TextSecondary, fontWeight = FontWeight.Medium, modifier = Modifier.padding(top = 8.dp))
    }
}

@Composable
fun TokenCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.586f)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(GradientStart, GradientEnd)))
            .padding(24.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("TOKENIZED VISA", color = Color.White.copy(alpha = 0.8f), fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    Text("Nexus Titanium", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Medium)
                }
                Box(modifier = Modifier.size(48.dp, 32.dp).clip(RoundedCornerShape(8.dp)).background(Color.White.copy(alpha = 0.2f)))
            }
            
            Text("•••• •••• •••• 4291", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Medium, letterSpacing = 4.sp)
        }
    }
}

@Composable
fun BottomNavigation() {
    Row(
        modifier = Modifier.fillMaxWidth().height(80.dp).background(NavBackground).padding(16.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        NavItem("💳", "Wallet", true)
        NavItem("🌩", "Pay", false)
        NavItem("🔑", "Vault", false)
        NavItem("⚙", "Settings", false)
    }
}

@Composable
fun NavItem(icon: String, label: String, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(4.dp)) {
        Box(
            modifier = Modifier.size(64.dp, 32.dp).clip(CircleShape).background(if (selected) AccentLight else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, fontSize = 18.sp)
        }
        Text(label, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}
