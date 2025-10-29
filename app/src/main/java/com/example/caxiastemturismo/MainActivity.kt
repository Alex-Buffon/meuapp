package com.example.caxiastemturismo

import android.content.Intent
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.caxiastemturismo.data.Establishment
import com.example.caxiastemturismo.data.Region
import com.example.caxiastemturismo.data.SampleData
import com.example.caxiastemturismo.ui.theme.CaxiasTemTurismoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CaxiasTemTurismoTheme {
                CaxiasTemTurismoApp()
            }
        }
    }
}

@Composable
fun CaxiasTemTurismoApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val sampleData = remember { SampleData() }

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = "regionList"
    ) {
        composable("regionList") {
            RegionListScreen(
                sampleData = sampleData,
                onRegionClick = { region ->
                    navController.navigate("establishmentList/${region.name}")
                }
            )
        }
        composable(
            "establishmentList/{regionName}",
            arguments = listOf(navArgument("regionName") { type = NavType.StringType })
        ) { backStackEntry ->
            val regionName = backStackEntry.arguments?.getString("regionName")
            val region = regionName?.let { runCatching { Region.valueOf(it) }.getOrNull() } ?: Region.CENTRO
            val establishments = sampleData.getEstablishmentsForRegion(region)
            EstablishmentListScreen(
                region = region,
                establishments = establishments,
                onBack = { navController.popBackStack() },
                onEstablishmentClick = { establishment ->
                    navController.navigate("detail/${establishment.name}")
                }
            )
        }
        composable(
            "detail/{establishmentName}",
            arguments = listOf(navArgument("establishmentName") { type = NavType.StringType })
        ) { backStackEntry ->
            val establishmentName = backStackEntry.arguments?.getString("establishmentName")
            val establishment = sampleData.allEstablishments.find { it.name == establishmentName }
            establishment?.let {
                DetailScreen(
                    establishment = it,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionListScreen(
    sampleData: SampleData,
    onRegionClick: (Region) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            val context = LocalContext.current
            CenterAlignedTopAppBar(
                title = { Text("Caxias Tem Turismo") },
                actions = {
                    Row {
                        TextButton(onClick = { openUrl(context, "https://www.facebook.com/caxiastemturismo") }) {
                            Text("Facebook", style = MaterialTheme.typography.labelLarge)
                        }
                        TextButton(onClick = { openUrl(context, "https://www.instagram.com/caxiastemturismo") }) {
                            Text("Instagram", style = MaterialTheme.typography.labelLarge)
                        }
                        TextButton(onClick = { openUrl(context, "https://www.caxiastemturismo.com.br") }) {
                            Text("Site", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 160.dp),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(innerPadding)
        ) {
            items(Region.entries) { region ->
                val preview = sampleData.getEstablishmentsForRegion(region).firstOrNull()
                RegionCard(
                    region = region,
                    preview = preview,
                    onClick = { onRegionClick(region) }
                )
            }
        }
    }
}

@Composable
fun RegionCard(region: Region, preview: Establishment?, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(targetValue = if (isPressed) 0.95f else 1f, label = "scale")

    Card(
        modifier = modifier
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            contentAlignment = Alignment.BottomStart,
            modifier = Modifier
                .height(180.dp)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = region.imageRes),
                contentDescription = getRegionTitle(region),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.92f)),
                            startY = 180f
                        )
                    )
            )
            // Fundo semi-transparente por baixo dos textos para garantir legibilidade
            Box(
                modifier = Modifier
                    .padding(12.dp)
                    .background(Color.Black.copy(alpha = 0.45f), shape = RoundedCornerShape(8.dp))
                    .padding(horizontal = 10.dp, vertical = 8.dp)
            ) {
                Column {
                    Text(
                        text = getRegionTitle(region),
                        style = MaterialTheme.typography.titleMedium.copy(color = Color.White, fontWeight = FontWeight.SemiBold)
                    )
                    if (preview != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = preview.name,
                            style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.95f)),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Suppress("DEPRECATION")
@Composable
fun EstablishmentListScreen(
    region: Region,
    establishments: List<Establishment>,
    onBack: () -> Unit,
    onEstablishmentClick: (Establishment) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchText by remember { mutableStateOf("") }
    val filteredEstablishments = remember(searchText, establishments) {
        establishments.filter {
            it.name.contains(searchText, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(getRegionTitle(region), maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Pesquisar...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { /* pode fechar o teclado */ })
            )
            if (filteredEstablishments.isEmpty()) {
                EmptyState()
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredEstablishments) { establishment ->
                        EstablishmentCard(
                            establishment = establishment,
                            onClick = { onEstablishmentClick(establishment) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = null,
            modifier = Modifier.size(120.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Nenhum resultado encontrado",
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun EstablishmentCard(establishment: Establishment, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = establishment.images.firstOrNull() ?: R.drawable.app_background),
                contentDescription = establishment.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = establishment.name, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Endereço", modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = establishment.address,
                        style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.primary),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.clickable {
                            openNavigation(context, establishment.address)
                        }
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Phone, contentDescription = "Telefone")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = establishment.phone,
                        style = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.primary),
                        modifier = Modifier.clickable {
                            openWhatsApp(context, establishment.whatsapp ?: establishment.phone)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Suppress("DEPRECATION")
@Composable
fun DetailScreen(establishment: Establishment, onBack: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(establishment.name, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Image(
                    painter = painterResource(id = establishment.images.firstOrNull() ?: R.drawable.app_background),
                    contentDescription = establishment.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }
            item {
                Text(text = establishment.name, style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = establishment.description, style = MaterialTheme.typography.bodyLarge)
            }
            item { HorizontalDivider() }
            item {
                Text("Contato e Localização", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Endereço")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = establishment.address,
                        style = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.primary),
                        modifier = Modifier.clickable {
                            openNavigation(context, establishment.address)
                        }
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Phone, contentDescription = "Telefone")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = establishment.phone,
                        style = MaterialTheme.typography.bodyLarge.copy(color = MaterialTheme.colorScheme.primary),
                        modifier = Modifier.clickable {
                            openWhatsApp(context, establishment.whatsapp ?: establishment.phone)
                        }
                    )
                }
            }
        }
    }
}

// Abre Waze se estiver instalado, senão tenta Google Maps app, senão abre browser com busca no Maps
fun openNavigation(context: Context, query: String) {
    val encoded = Uri.encode(query)

    // Tenta Waze
    val wazeUri = Uri.parse("waze://?q=$encoded")
    val wazeIntent = Intent(Intent.ACTION_VIEW, wazeUri)
    if (wazeIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(wazeIntent)
        return
    }

    // Tenta Google Maps app
    val gmapUri = Uri.parse("geo:0,0?q=$encoded")
    val gmapIntent = Intent(Intent.ACTION_VIEW, gmapUri)
    gmapIntent.setPackage("com.google.android.apps.maps")
    if (gmapIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(gmapIntent)
        return
    }

    // Fallback: browser
    val browserUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=$encoded")
    val browserIntent = Intent(Intent.ACTION_VIEW, browserUri)
    context.startActivity(browserIntent)
}

// Abre conversa no WhatsApp (app se disponível, senão web wa.me). Se o número for curto, cai para discador.
fun openWhatsApp(context: Context, phone: String, message: String = "Olá, tenho interesse neste estabelecimento.") {
    val digits = phone.filter { it.isDigit() }

    // Normaliza número BR adicionando DDI 55 quando apropriado
    var normalized = digits
    if ((digits.length == 10 || digits.length == 11) && !digits.startsWith("55")) {
        normalized = "55$digits"
    }

    val textEncoded = Uri.encode(message)

    // 1) tentar WhatsApp (app)
    val uriApp = Uri.parse("whatsapp://send?phone=$normalized&text=$textEncoded")
    val appIntent = Intent(Intent.ACTION_VIEW, uriApp)
    appIntent.setPackage("com.whatsapp")
    if (appIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(appIntent)
        return
    }

    // 2) tentar WhatsApp Business
    val appIntentWb = Intent(Intent.ACTION_VIEW, uriApp)
    appIntentWb.setPackage("com.whatsapp.w4b")
    if (appIntentWb.resolveActivity(context.packageManager) != null) {
        context.startActivity(appIntentWb)
        return
    }

    // 3) fallback para web (wa.me)
    val webUri = Uri.parse("https://wa.me/$normalized?text=$textEncoded")
    val webIntent = Intent(Intent.ACTION_VIEW, webUri)
    if (webIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(webIntent)
        return
    }

    // Se chegou aqui, nenhum método disponível -> informar usuário
    Toast.makeText(context, "WhatsApp não disponível neste dispositivo.", Toast.LENGTH_SHORT).show()
}

fun getRegionTitle(region: Region): String {
    return region.name.replace('_', ' ').split(' ').joinToString(" ") { word ->
        word.lowercase().replaceFirstChar { it.uppercase() }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
fun PreviewRegionListScreen() {
    CaxiasTemTurismoTheme {
        RegionListScreen(sampleData = SampleData(), onRegionClick = {})
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewEstablishmentCard() {
    CaxiasTemTurismoTheme {
        EstablishmentCard(
            establishment = SampleData().allEstablishments.first(),
            onClick = {}
        )
    }
}

// Utilitário para abrir URLs em um navegador ou app apropriado
fun openUrl(context: Context, url: String) {
    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(browserIntent)
}
