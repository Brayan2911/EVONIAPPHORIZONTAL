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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.evoniapp.R
import com.app.evoniapp.ui.theme.EVONIAPPTheme

// --- Colors ---
private val pinkColor = Color(0xFFE6AACE)
// Exact Colors from the target image
private val formSaveButtonColor = Color(0xFFB0A0C8)
private val formGreen = Color(0xFF9E9D89)
private val formBrown = Color(0xFFA98D80)
private val formSelectionGray = Color(0xFFADACA8)


// --- Data Models ---
private data class FullGuestDetails(
    val id: Int, val eventName: String, val guestNumber: Int, val name: String,
    val note: String, val ageGroup: String, val sex: String, val table: String,
    val menu: String, val contact: String, val invitation: String,
    val date: String, val confirmation: String
)

private data class SummaryGuest(val id: Int, val eventName: String, val guestNumber: Int, val name: String, val sex: String, val ageGroup: String, val date: String?)

// --- Sample Data ---
private val detailedGuestList = listOf(
    FullGuestDetails(1, "Boda.", 1, "Pedro Julian Perez.", "Amigo de la novia.", "Adulto", "Masculino.", "Redonda.", "Adulto", "449 123 45 67", "Enviada.", "15 Jul 2026, 19:00 hrs", "Confirmada"),
    FullGuestDetails(2, "Boda.", 2, "Pedro Julian Perez.", "Amigo de la novia.", "Adulto", "Masculino.", "Redonda.", "Adulto", "449 123 45 67", "Enviada.", "15 Jul 2026, 19:00 hrs", "Confirmada")
)

private val summaryGuestList = listOf(
    SummaryGuest(1, "Boda.", 1, "Pedro Julian Perez.", "Masculino.", "Adulto", null),
    SummaryGuest(2, "Boda.", 2, "Pedro Perez.", "Masculino.", "Niño", "15 Jul 2026, 19:00 hrs"),
    SummaryGuest(3, "XV años.", 3, "Maria Jose Nones.", "Femenino.", "Adulto", "25 Ago 2026, 19:00 hrs")
)


// --- 1. Main Guest List Screen (Image 1) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuestsScreen(
    onBackPressed: () -> Unit,
    onAddGuestPressed: () -> Unit,
    onGuestCardClick: (String) -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(
            title = { Text(stringResource(R.string.guests), fontWeight = FontWeight.Bold, fontSize = 22.sp) },
            navigationIcon = { Row(verticalAlignment = Alignment.CenterVertically) { IconButton(onClick = onBackPressed) { Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back), tint = pinkColor) }; Text(stringResource(R.string.back), color = pinkColor, fontSize = 16.sp) } },
            actions = { IconButton(onClick = onAddGuestPressed) { Icon(Icons.Filled.Add, stringResource(R.string.add_guest), modifier = Modifier.size(32.dp), tint = pinkColor) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
        ) },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(vertical = 16.dp)) {
            items(summaryGuestList) { guest ->
                SummaryGuestCard(guest = guest, onClick = { onGuestCardClick(guest.eventName) })
            }
        }
    }
}

@Composable
private fun SummaryGuestCard(guest: SummaryGuest, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(stringResource(R.string.event_name_param, guest.eventName), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(stringResource(R.string.guest_number, guest.guestNumber), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            if (guest.id == 2) { guest.date?.let { GuestInfoRow(icon = Icons.Default.WatchLater, text = it, iconColor = pinkColor) } }
            GuestInfoRow(icon = Icons.Default.Person, text = stringResource(R.string.name_param, guest.name))
            GuestInfoRow(icon = Icons.Default.Face, text = stringResource(R.string.sex, guest.sex))
            GuestInfoRow(text = guest.ageGroup)
            if (guest.id != 1) { guest.date?.let { GuestInfoRow(icon = Icons.Default.WatchLater, text = it, iconColor = pinkColor) } }
        }
    }
}


// --- 2. Event Guest List Screen (Image 2) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventGuestListScreen(
    eventName: String,
    onBackPressed: () -> Unit,
    onAddGuestPressed: () -> Unit,
    onEditGuestPressed: (Int) -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(
            title = { Text(stringResource(R.string.guests_event, eventName), fontWeight = FontWeight.Bold, fontSize = 22.sp) },
            navigationIcon = { Row(verticalAlignment = Alignment.CenterVertically) { IconButton(onClick = onBackPressed) { Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back), tint = pinkColor) }; Text(stringResource(R.string.back), color = pinkColor, fontSize = 16.sp) } },
            actions = { IconButton(onClick = onAddGuestPressed) { Icon(Icons.Filled.Add, stringResource(R.string.add_guest), modifier = Modifier.size(32.dp), tint = pinkColor) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
        ) },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(vertical = 16.dp)) {
            items(detailedGuestList.filter { it.eventName == eventName }) { guest ->
                DetailedGuestCard(guest = guest, onEditClick = { onEditGuestPressed(guest.id) })
            }
        }
    }
}

@Composable
private fun DetailedGuestCard(guest: FullGuestDetails, onEditClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(stringResource(R.string.event_name_param, guest.eventName), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(stringResource(R.string.guest_number, guest.guestNumber), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            GuestInfoRow(icon = Icons.Default.Person, text = stringResource(R.string.name_param, guest.name))
            GuestInfoRow(text = stringResource(R.string.note, guest.note))
            GuestInfoRow(text = guest.ageGroup)
            GuestInfoRow(icon = Icons.Default.Face, text = stringResource(R.string.sex, guest.sex))
            GuestInfoRow(text = stringResource(R.string.table, guest.table))
            GuestInfoRow(text = stringResource(R.string.menu, guest.menu))
            GuestInfoRow(text = stringResource(R.string.contact, guest.contact))
            GuestInfoRow(text = stringResource(R.string.invitation, guest.invitation))
            GuestInfoRow(icon = Icons.Default.WatchLater, text = stringResource(R.string.date) + ": " + guest.date, iconColor = pinkColor)
            GuestInfoRow(text = stringResource(R.string.confirmation, guest.confirmation))
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onEditClick, modifier = Modifier.align(Alignment.End), shape = RoundedCornerShape(8.dp), colors = ButtonDefaults.buttonColors(containerColor = formSaveButtonColor)) {
                Text(stringResource(R.string.edit), color = Color.White)
            }
        }
    }
}


// --- Helper for both card types ---
@Composable
private fun GuestInfoRow(icon: ImageVector? = null, text: String, iconColor: Color? = null) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 4.dp)) {
        if (icon != null) {
            Icon(imageVector = icon, contentDescription = null, tint = iconColor ?: MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(12.dp))
        } else {
            Spacer(modifier = Modifier.width(32.dp))
        }
        Text(text, fontSize = 14.sp)
    }
}


// --- Add & Edit Screens ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddGuestScreen(onBackPressed: () -> Unit, onSave: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.add_guest), fontWeight = FontWeight.Bold) }, navigationIcon = { TextButton(onClick = onBackPressed) { Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back), tint = pinkColor); Text(stringResource(R.string.back), color = pinkColor) } }, colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)) },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
                .horizontalScroll(rememberScrollState())
        ) {
            GuestFormFields()
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(onClick = onBackPressed, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Icon(Icons.Default.Close, stringResource(R.string.discard));
                    Text(stringResource(R.string.discard))
                }
                Button(onClick = onSave, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = formSaveButtonColor)) {
                    Icon(Icons.Default.Check, stringResource(R.string.save), tint = Color.White);
                    Text(stringResource(R.string.save), color = Color.White)
                }
            }
            Spacer(modifier = Modifier.height(16.dp)) // Added bottom space
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditGuestScreen(guestId: Int, onBackPressed: () -> Unit, onSave: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.edit_guest), fontWeight = FontWeight.Bold) }, navigationIcon = { IconButton(onClick = onBackPressed) { Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back)) } }, actions = { Button(onClick = onSave) { Text(stringResource(R.string.save)) } }) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).horizontalScroll(rememberScrollState()).padding(16.dp)) {
            val guest = detailedGuestList.find { it.id == guestId }
            if (guest != null) {
                GuestFormFields(isEdit = true, guest = guest)
            } else {
                Text(stringResource(R.string.guest_not_found))
            }
        }
    }
}

@Composable
private fun GuestFormFields(isEdit: Boolean = false, guest: FullGuestDetails? = null) {
    var name by remember { mutableStateOf(guest?.name ?: "") }
    var note by remember { mutableStateOf(guest?.note ?: "") }
    var phone by remember { mutableStateOf(guest?.contact ?: "") }

    // State for dropdowns
    val tableNotSpecified = stringResource(R.string.table_not_specified)
    val family = stringResource(R.string.family)
    val menuNotSpecified = stringResource(R.string.menu_not_specified)
    var selectedMesa by remember { mutableStateOf(guest?.table ?: tableNotSpecified) }
    var selectedGrupo by remember { mutableStateOf(family) } // Default value
    var selectedMenu by remember { mutableStateOf(guest?.menu ?: menuNotSpecified) }

    // Options for dropdowns
    val mesaOptions = listOf(stringResource(R.string.round_table), stringResource(R.string.square_table), stringResource(R.string.imperial_table), stringResource(R.string.bar))
    val grupoOptions = listOf(stringResource(R.string.bride_family), stringResource(R.string.groom_family), stringResource(R.string.bride_friends), stringResource(R.string.groom_friends), stringResource(R.string.work))
    val menuOptions = listOf(stringResource(R.string.adult), stringResource(R.string.child), stringResource(R.string.vegetarian), stringResource(R.string.vegan))

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(stringResource(R.string.name), fontWeight = FontWeight.Medium)
        OutlinedTextField(value = name, onValueChange = { name = it }, placeholder = { Text(stringResource(R.string.add_name_placeholder)) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant, focusedBorderColor = formSaveButtonColor, unfocusedBorderColor = Color.Transparent))
        Text(stringResource(R.string.note_label), fontWeight = FontWeight.Medium)
        OutlinedTextField(value = note, onValueChange = { note = it }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant, focusedBorderColor = formSaveButtonColor, unfocusedBorderColor = Color.Transparent))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { FormToggleButton(text = stringResource(R.string.adult), selected = (guest?.ageGroup == "Adulto"), color = formGreen); FormToggleButton(text = stringResource(R.string.child), selected = (guest?.ageGroup == "Niño"), color = formGreen); FormToggleButton(text = stringResource(R.string.baby), selected = (guest?.ageGroup == "Bebé"), color = formGreen) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { FormToggleButton(text = stringResource(R.string.man), selected = (guest?.sex == "Masculino."), color = formBrown); FormToggleButton(text = stringResource(R.string.woman), selected = (guest?.sex == "Femenino."), color = formBrown) }

        FormDropdownField(label = stringResource(R.string.table_label), options = mesaOptions, selectedOption = selectedMesa, onOptionSelected = { selectedMesa = it })
        FormDropdownField(label = stringResource(R.string.group_label), options = grupoOptions, selectedOption = selectedGrupo, onOptionSelected = { selectedGrupo = it })
        FormDropdownField(label = stringResource(R.string.menu_label), options = menuOptions, selectedOption = selectedMenu, onOptionSelected = { selectedMenu = it })

        Text(stringResource(R.string.contact_label), fontWeight = FontWeight.Medium)
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text(stringResource(R.string.phone_placeholder)) }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp), colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant, focusedBorderColor = formSaveButtonColor, unfocusedBorderColor = Color.Transparent))
        FormSelectionGroup(label = stringResource(R.string.invitation_label), options = listOf(stringResource(R.string.sent), stringResource(R.string.not_sent)), selected = guest?.invitation ?: "")
        FormSelectionGroup(label = stringResource(R.string.confirmation_label), options = listOf(stringResource(R.string.confirmed), stringResource(R.string.waiting), stringResource(R.string.declined)), selected = guest?.confirmation ?: "")
    }
}

@Composable
private fun FormToggleButton(text: String, selected: Boolean, color: Color) { Button(onClick = { /* TODO */ }, shape = RoundedCornerShape(50), colors = ButtonDefaults.buttonColors(containerColor = if (selected) color else MaterialTheme.colorScheme.surfaceVariant, contentColor = if(selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)) { Text(text) } }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FormDropdownField(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val tableNotSpecified = stringResource(R.string.table_not_specified)

    Text(label, fontWeight = FontWeight.Medium)
    Box {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            onClick = { expanded = true }
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(selectedOption, color = if (selectedOption == tableNotSpecified) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface)
                Icon(Icons.Filled.ExpandMore, stringResource(R.string.expand), tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun FormSelectionGroup(label: String, options: List<String>, selected: String) { Text(label, fontWeight = FontWeight.Medium); Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { options.forEach { option -> Button(onClick = { /* TODO */ }, shape = RoundedCornerShape(50), colors = ButtonDefaults.buttonColors(containerColor = if (option == selected) formSelectionGray else MaterialTheme.colorScheme.surfaceVariant, contentColor = if(option == selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)) { Text(option) } } } }


// --- Previews ---
@Preview(showBackground = true, device = "spec:width=360dp,height=800dp,dpi=480")
@Composable
private fun GuestsScreenPreview() { EVONIAPPTheme { GuestsScreen(onBackPressed = {}, onAddGuestPressed = {}, onGuestCardClick = {}) } }

@Preview(showBackground = true, device = "spec:width=360dp,height=800dp,dpi=480")
@Composable
private fun EventGuestListScreenPreview() { EVONIAPPTheme { EventGuestListScreen(eventName = "Boda.", onBackPressed = {}, onAddGuestPressed = {}, onEditGuestPressed = {}) } }

@Preview(showBackground = true)
@Composable
private fun AddGuestScreenPreview() { EVONIAPPTheme { AddGuestScreen(onBackPressed = {}, onSave = {}) } }

@Preview(showBackground = true)
@Composable
private fun EditGuestScreenPreview() { EVONIAPPTheme { EditGuestScreen(guestId = 1, onBackPressed = {}, onSave = {}) } }
