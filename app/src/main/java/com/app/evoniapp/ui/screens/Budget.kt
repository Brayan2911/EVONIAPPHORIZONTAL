package com.app.evoniapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.app.evoniapp.R

// --- ESTRUCTURAS DE DATOS ---
data class ExpenseItem(
    val title: String,
    val description: String,
    val category: String,
    val total: String,
    val status: String
)

data class BudgetItemData(
    val eventName: String,
    val budget: String,
    val totalSpent: String,
    val toSpend: String,
    val note: String,
    val details: List<ExpenseItem>
)

// --- DATOS DE EJEMPLO ---
val sampleBudgets = listOf(
    BudgetItemData(
        eventName = "Boda.",
        budget = "$ 24, 500",
        totalSpent = "$6, 300",
        toSpend = "$20, 200",
        note = "En caso de sobrar, utilizarlo para pequeños detalles",
        details = listOf(
            ExpenseItem("Renta del lugar", "Gasto del salon", "Bienes", "$4, 000", "Pagado"),
            ExpenseItem("Musica", "Gasto de la banda", "Entretenimiento", "$2, 300", "Pendiente")
        )
    ),
    BudgetItemData(
        eventName = "XV años",
        budget = "$ 15, 000",
        totalSpent = "$7, 300",
        toSpend = "$7, 700",
        note = "En caso de sobrar, utilizarlo para pequeños detalles",
        details = listOf(
            ExpenseItem("Renta del lugar", "Gasto del salon", "Bienes", "$5, 000", "Pagado"),
            ExpenseItem("Comida", "Banquete para 100 personas", "Comida", "$2, 300", "Pagado")
        )
    )
)

fun findBudgetByName(eventName: String?): BudgetItemData? {
    return sampleBudgets.find { it.eventName == eventName }
}

// --- PANTALLA PRINCIPAL DE PRESUPUESTOS ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.budget), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate("add_budget") }) {
                        Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_budget))
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(sampleBudgets) { budget ->
                BudgetItem(
                    item = budget,
                    modifier = Modifier.clickable {
                        navController.navigate("budget_detail/${budget.eventName}")
                    }
                )
            }
        }
    }
}

// --- ITEM DE PRESUPUESTO ---
@Composable
fun BudgetItem(item: BudgetItemData, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = stringResource(R.string.event_name_param, item.eventName), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(text = stringResource(R.string.budget_with_colon, item.budget), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(stringResource(R.string.total_spent, item.totalSpent), fontSize = 14.sp, color = Color.Gray)
            Text(stringResource(R.string.to_spend, item.toSpend), fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            Text(stringResource(R.string.note, item.note), fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            item.details.take(2).forEach {
                Text(stringResource(R.string.list_item_prefix, it.title), fontSize = 14.sp, color = Color.Gray, modifier = Modifier.padding(start = 8.dp))
            }
        }
    }
}

// --- PANTALLA DE DETALLE DEL PRESUPUESTO ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudgetDetailScreen(navController: NavController, eventName: String?) {
    val budget = findBudgetByName(eventName)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.budget_with_colon, budget?.eventName?.removeSuffix(".") ?: ""), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = stringResource(R.string.back), tint = Color(0xFFE91E63))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(stringResource(R.string.back), color = Color(0xFFE91E63))
                    }
                }
            )
        }
    ) { paddingValues ->
        if (budget != null) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item { SummaryCard(item = budget) }
                items(budget.details) { expense -> ExpenseCard(expense = expense) }
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(
                        onClick = {
                            navController.navigate("edit_budget/${budget.eventName}")
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB39DDB))
                    ) {
                        Text(stringResource(R.string.edit), modifier = Modifier.padding(horizontal = 16.dp))
                    }
                }
            }
        } else {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(stringResource(R.string.budget_not_found))
            }
        }
    }
}

@Composable
fun SummaryCard(item: BudgetItemData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(stringResource(R.string.event_name_param, item.eventName), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(stringResource(R.string.budget_with_colon, item.budget), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Text(stringResource(R.string.total_spent, item.totalSpent), fontSize = 14.sp, color = Color.DarkGray)
            Text(stringResource(R.string.to_spend, item.toSpend), fontSize = 14.sp, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(8.dp))
            Text(stringResource(R.string.note, item.note), fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun ExpenseCard(expense: ExpenseItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(expense.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(stringResource(R.string.description, expense.description), fontSize = 14.sp, color = Color.DarkGray)
            Text(stringResource(R.string.category, expense.category), fontSize = 14.sp, color = Color.DarkGray)
            Text(stringResource(R.string.total, expense.total), fontSize = 14.sp, color = Color.DarkGray)
            Text(stringResource(R.string.status, expense.status), fontSize = 14.sp, color = Color.DarkGray)
        }
    }
}

// --- PANTALLA PARA AGREGAR PRESUPUESTO (SIN CAMBIOS) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBudgetScreen(navController: NavController) {
    var title by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    var spent by remember { mutableStateOf("") }
    var remaining by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var expenseTitle by remember { mutableStateOf("") }
    var expenseDescription by remember { mutableStateOf("") }
    var expenseCategory by remember { mutableStateOf("") }
    var expenseTotal by remember { mutableStateOf("") }
    var isPaid by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.add_budget_title), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = stringResource(R.string.back), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(stringResource(R.string.back), color = Color.Gray)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .horizontalScroll(rememberScrollState())
        ) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text(stringResource(R.string.title)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = budget, onValueChange = { budget = it }, label = { Text(stringResource(R.string.budget)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = spent, onValueChange = { spent = it }, label = { Text(stringResource(R.string.expense)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = remaining, onValueChange = { remaining = it }, label = { Text(stringResource(R.string.remaining_to_pay)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text(stringResource(R.string.note_label)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { /*TODO*/ }) {
                Text(stringResource(R.string.add))
            }
            Divider(modifier = Modifier.padding(vertical = 16.dp))
            Text(stringResource(R.string.add_expense), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = expenseTitle, onValueChange = { expenseTitle = it }, label = { Text(stringResource(R.string.title)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = expenseDescription, onValueChange = { expenseDescription = it }, label = { Text(stringResource(R.string.description_label)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = expenseCategory, onValueChange = { expenseCategory = it }, label = { Text(stringResource(R.string.category_label)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = expenseTotal, onValueChange = { expenseTotal = it }, label = { Text(stringResource(R.string.total_label)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Button(onClick = { isPaid = true }, colors = ButtonDefaults.buttonColors(containerColor = if (isPaid) Color.LightGray else Color.Transparent)) {
                    Text(stringResource(R.string.paid))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(onClick = { isPaid = false }, colors = ButtonDefaults.buttonColors(containerColor = if (!isPaid) MaterialTheme.colorScheme.primary else Color.Transparent)) {
                    Text(stringResource(R.string.pending))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.save))
            }
        }
    }
}


// --- ¡NUEVA PANTALLA DE EDICIÓN! ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditBudgetScreen(navController: NavController, eventName: String?) {
    val budgetToEdit = findBudgetByName(eventName)

    if (budgetToEdit == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(stringResource(R.string.error_budget_not_found))
        }
        return
    }

    var title by remember { mutableStateOf(budgetToEdit.eventName) }
    var budget by remember { mutableStateOf(budgetToEdit.budget) }
    var spent by remember { mutableStateOf(budgetToEdit.totalSpent) }
    var remaining by remember { mutableStateOf(budgetToEdit.toSpend) }
    var note by remember { mutableStateOf(budgetToEdit.note) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.edit_budget_title), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    TextButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = stringResource(R.string.back), tint = Color.Gray)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(stringResource(R.string.back), color = Color.Gray)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .horizontalScroll(rememberScrollState())
        ) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text(stringResource(R.string.title)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = budget, onValueChange = { budget = it }, label = { Text(stringResource(R.string.budget)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = spent, onValueChange = { spent = it }, label = { Text(stringResource(R.string.expense)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = remaining, onValueChange = { remaining = it }, label = { Text(stringResource(R.string.remaining_to_pay)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text(stringResource(R.string.note_label)) }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.save_changes))
            }
        }
    }
}


// --- PREVIEWS ---
@Preview(showBackground = true)
@Composable
fun BudgetScreenPreview() {
    BudgetScreen(rememberNavController())
}

@Preview(showBackground = true)
@Composable
fun AddBudgetScreenPreview() {
    AddBudgetScreen(rememberNavController())
}

@Preview(showBackground = true)
@Composable
fun BudgetDetailScreenPreview() {
    BudgetDetailScreen(rememberNavController(), "Boda.")
}

@Preview(showBackground = true)
@Composable
fun EditBudgetScreenPreview() {
    EditBudgetScreen(rememberNavController(), "Boda.")
}
