package com.example.exameninventario

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Pantalla MENU PRINCIPAL ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenInventory(navController: NavController, viewModel: InventoryViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inventario", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFED5A7F),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("ScreenAddProduct") },
                containerColor = Color(0xFFED5A7F)
            ) {
                Icon(Icons.Filled.Add, contentDescription = null, tint = Color.White)
            }
        },
        containerColor = Color(0xFF9C9C9C)
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.products) { product ->
               // EXPANSION /////////////////////////////////////////////////
                var expanded by remember { mutableStateOf(false) }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    onClick = { expanded = !expanded }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(text = product.name, fontWeight = FontWeight.Bold, color = Color.Black)
                                Text(text = "Código: ${product.sku}", color = Color.DarkGray, fontSize = 14.sp)
                            }
                            Text(
                                text = formatCurrency(product.salePrice),
                                color = Color(0xFFED5A7F),
                                fontWeight = FontWeight.Bold
                            )
                        }

                        if (expanded) {
                            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color.LightGray)

                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Categoría: ${product.category}", fontSize = 14.sp, color = Color.Black)
                                Text("Costo: ${formatCurrency(product.costPrice)}", fontSize = 14.sp, color = Color.Black)
                                Text("Mínimo requerido: ${product.minStock}", fontSize = 14.sp, color = Color.Black)

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Stock: ${product.currentStock}",
                                        fontWeight = FontWeight.Bold,
                                        color = if (product.currentStock <= product.minStock) Color.Red else Color(0xFF4CAF50)
                                    )

                                    Row {
                                        IconButton(onClick = { viewModel.decreaseStock(product.id) }) {
                                            Text("-", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.Red)
                                        }
                                        IconButton(onClick = { viewModel.increaseStock(product.id) }) {
                                            Text("+", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// INGRESO DE PRODUCTOS ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenAddProduct(navController: NavController, viewModel: InventoryViewModel) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var sku by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var salePrice by remember { mutableStateOf("") }
    var costPrice by remember { mutableStateOf("") }
    var currentStock by remember { mutableStateOf("") }
    var minStock by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo Producto") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFED5A7F), titleContentColor = Color.White)
            )
        },
        containerColor = Color(0xFF9C9C9C)
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            val fieldColors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedBorderColor = Color(0xFFED5A7F)
            )

            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth(), colors = fieldColors)
            OutlinedTextField(value = sku, onValueChange = { sku = it }, label = { Text("Código") }, modifier = Modifier.fillMaxWidth(), colors = fieldColors)
            OutlinedTextField(value = category, onValueChange = { category = it }, label = { Text("Categoría") }, modifier = Modifier.fillMaxWidth(), colors = fieldColors)
            OutlinedTextField(value = salePrice, onValueChange = { salePrice = it }, label = { Text("Precio Venta") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(), colors = fieldColors)
            OutlinedTextField(value = costPrice, onValueChange = { costPrice = it }, label = { Text("Precio Costo") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(), colors = fieldColors)
            OutlinedTextField(value = currentStock, onValueChange = { currentStock = it }, label = { Text("Stock Actual") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(), colors = fieldColors)
            OutlinedTextField(value = minStock, onValueChange = { minStock = it }, label = { Text("Stock Mínimo") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(), colors = fieldColors)

            Button(
                onClick = {
                    if (name.isBlank() || sku.isBlank() || category.isBlank() || salePrice.isBlank() || costPrice.isBlank() || currentStock.isBlank() || minStock.isBlank()) {
                        Toast.makeText(context, "Llena todos los campos", Toast.LENGTH_SHORT).show()
                    } else if (viewModel.products.any { it.sku.equals(sku, ignoreCase = true) }) {
                        Toast.makeText(context, "El código ya existe", Toast.LENGTH_SHORT).show()
                    } else {
                        viewModel.addProduct(Product(
                            name = name, sku = sku, category = category,
                            salePrice = salePrice.toDoubleOrNull() ?: 0.0,
                            costPrice = costPrice.toDoubleOrNull() ?: 0.0,
                            currentStock = currentStock.toIntOrNull() ?: 0,
                            minStock = minStock.toIntOrNull() ?: 0
                        ))
                        navController.popBackStack()
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFED5A7F))
            ) { Text("Guardar Producto") }
        }
    }
}

// LOGICA ADICIONAL ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
fun formatCurrency(amount: Double): String {
    return "Q" + String.format("%.2f", amount)
}