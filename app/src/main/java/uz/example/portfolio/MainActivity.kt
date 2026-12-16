package uz.example.portfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101827)
private val SurfaceDark = Color(0xFF1B2638)
private val Accent = Color(0xFF65E4C0)
private val Muted = Color(0xFF9AA9BC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PortfolioApp() }
    }
}

data class Project(val title: String, val description: String, val tags: List<String>)

@Composable
fun PortfolioApp() {
    var selectedTab by remember { mutableStateOf(0) }
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Navy,
            surface = SurfaceDark,
            onPrimary = Navy,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Navy,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    val tabs = listOf(
                        "Bosh sahifa" to Icons.Default.Home,
                        "Loyihalar" to Icons.Default.Work,
                        "Men haqimda" to Icons.Default.Person
                    )
                    tabs.forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = { Icon(item.second, contentDescription = item.first) },
                            label = { Text(item.first, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Accent,
                                selectedTextColor = Accent,
                                indicatorColor = Navy,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selectedTab) {
                0 -> HomeScreen(Modifier.padding(padding))
                1 -> ProjectsScreen(Modifier.padding(padding))
                else -> AboutScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            Text("MY PORTFOLIO", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Spacer(Modifier.height(28.dp))
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .background(Brush.linearGradient(listOf(Accent, Color(0xFF4387D8))), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("NS", color = Navy, fontSize = 38.sp, fontWeight = FontWeight.ExtraBold)
            }
            Spacer(Modifier.height(24.dp))
            Text("Salom, men", color = Muted, fontSize = 18.sp)
            Text("Navro‘z Saliyev", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Text("Android Developer", color = Accent, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(12.dp))
            Text(
                "Men zamonaviy va qulay mobil ilovalar yaratishga qiziqaman. Kotlin va Jetpack Compose yordamida g‘oyalarni ishlaydigan mahsulotga aylantiraman.",
                color = Muted, fontSize = 15.sp, lineHeight = 24.sp
            )
            Spacer(Modifier.height(22.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                FilledTonalButton(onClick = { }) { Icon(Icons.Default.Email, null); Spacer(Modifier.width(8.dp)); Text("Bog‘lanish") }
                OutlinedButton(onClick = { }) { Text("CV ko‘rish") }
            }
        }
        item {
            SectionTitle("Ko‘nikmalar")
            Spacer(Modifier.height(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SkillBar("Kotlin", 0.85f, "85%")
                SkillBar("Jetpack Compose", 0.75f, "75%")
                SkillBar("UI/UX Design", 0.65f, "65%")
            }
        }
        item {
            SectionTitle("Nimalar qilaman")
            Spacer(Modifier.height(12.dp))
            FeatureCard("Mobil ilovalar", "Android uchun tezkor va qulay ilovalar.", Icons.Default.Code)
        }
    }
}

@Composable
fun ProjectsScreen(modifier: Modifier = Modifier) {
    val projects = listOf(
        Project("Task Manager", "Kundalik vazifalarni rejalashtirish va kuzatish uchun mobil ilova.", listOf("Kotlin", "Compose", "Room")),
        Project("Weather App", "Ob-havo ma’lumotlarini sodda interfeysda ko‘rsatish loyihasi.", listOf("Kotlin", "API", "Compose")),
        Project("Personal Portfolio", "Dasturchi haqida ma’lumot va loyihalarni namoyish qiluvchi portfolio.", listOf("Material 3", "Compose"))
    )
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("MENING ISHLARIM", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Text("Loyihalar", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text("Amalga oshirgan ishlarim bilan tanishing.", color = Muted)
        }
        items(projects) { project ->
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceDark),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp)) {
                    Icon(Icons.Default.Code, null, tint = Accent, modifier = Modifier.size(30.dp))
                    Spacer(Modifier.height(12.dp))
                    Text(project.title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(project.description, color = Muted, lineHeight = 22.sp)
                    Spacer(Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        project.tags.forEach { tag ->
                            Surface(color = Navy, shape = RoundedCornerShape(30.dp)) {
                                Text(tag, color = Accent, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Text("TANISHUV", color = Accent, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 3.sp)
            Text("Men haqimda", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Card(colors = CardDefaults.cardColors(containerColor = SurfaceDark), shape = RoundedCornerShape(20.dp)) {
                Column(Modifier.padding(20.dp)) {
                    Text("Qisqacha", color = Accent, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Men texnologiya va dasturlashga qiziquvchi Android dasturchi nomzodiman. Asosiy e’tiborim Kotlin, Jetpack Compose va zamonaviy mobil interfeyslar yaratishga qaratilgan.",
                        color = Muted, lineHeight = 24.sp
                    )
                }
            }
        }
        item {
            SectionTitle("Texnologiyalar")
            listOf("Kotlin", "Jetpack Compose", "Material Design 3", "Android Studio", "Git & GitHub").forEach {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 7.dp)) {
                    Box(Modifier.size(8.dp).background(Accent, CircleShape))
                    Spacer(Modifier.width(12.dp))
                    Text(it, color = Color.White, fontSize = 15.sp)
                }
            }
        }
        item {
            SectionTitle("Maqsadim")
            Text("Foydalanuvchilar uchun foydali, chiroyli va ishonchli mobil ilovalar yaratish.", color = Muted, lineHeight = 24.sp)
        }
    }
}

@Composable
fun SkillBar(name: String, progress: Float, percent: String) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(name, color = Color.White, fontWeight = FontWeight.Medium)
            Text(percent, color = Accent)
        }
        Spacer(Modifier.height(7.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(7.dp),
            color = Accent,
            trackColor = SurfaceDark
        )
    }
}

@Composable
fun FeatureCard(title: String, description: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(colors = CardDefaults.cardColors(containerColor = SurfaceDark), shape = RoundedCornerShape(18.dp)) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Accent, modifier = Modifier.size(34.dp))
            Spacer(Modifier.width(14.dp))
            Column {
                Text(title, color = Color.White, fontWeight = FontWeight.Bold)
                Text(description, color = Muted, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
}
