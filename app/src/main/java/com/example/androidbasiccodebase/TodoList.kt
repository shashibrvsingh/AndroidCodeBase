package com.example.androidbasiccodebase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.util.UUID

data class GroceryItem(
    val id: String,
    val name: String,
    val quantity: String
)

@Composable
fun TodoList(
    modifier: Modifier = Modifier
) {
    var showAddItemsModalForm by remember { mutableStateOf(false) }
    var items by remember { mutableStateOf(emptyList<GroceryItem>()) }
    var editingItem by remember { mutableStateOf<GroceryItem?>(null) }

    fun editItem(item: GroceryItem) {
        editingItem = item
        showAddItemsModalForm = true
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {

        // Top Buttons
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Button(
                    onClick = {
                        editingItem = null      // Add mode
                        showAddItemsModalForm = true
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White
                    )
                ) {
                    Text("Add Items")
                }

                Button(
                    onClick = {
                        items = emptyList()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red,
                        contentColor = Color.White
                    )
                ) {
                    Text("Reset Items")
                }
            }
        }

        // Grocery List
        Box(
            modifier = Modifier.weight(1f)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(
                    items = items,
                    key = { it.id }
                ) { item ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {

                        Text(item.name)
                        Text(item.quantity)

                        Button(
                            onClick = {
                                items = items - item
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Red,
                                contentColor = Color.White
                            )
                        ) {
                            Text("Delete")
                        }

                        Button(
                            onClick = {
                                editItem(item)
                            }
                        ) {
                            Text("Edit")
                        }
                    }
                }
            }
        }
    }

    // Add / Edit Dialog
    if (showAddItemsModalForm) {

        AddItemsModalForm(
            initialName = editingItem?.name ?: "",
            initialQuantity = editingItem?.quantity ?: "",
            isEditing = editingItem != null,

            onDismiss = {
                showAddItemsModalForm = false
                editingItem = null
            },

            onSave = { name, quantity ->

                if (editingItem == null) {

                    // Add new item
                    val newItem = GroceryItem(
                        id = UUID.randomUUID().toString(),
                        name = name,
                        quantity = quantity
                    )

                    items = items + newItem

                } else {

                    // Update existing item
                    items = items.map {
                        if (it.id == editingItem!!.id)
                            it.copy(
                                name = name,
                                quantity = quantity
                            )
                        else
                            it
                    }
                }

                showAddItemsModalForm = false
                editingItem = null
            }
        )
    }
}

@Composable
fun AddItemsModalForm(
    initialName: String = "",
    initialQuantity: String = "",
    isEditing: Boolean,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit
) {

    var itemName by remember(initialName) {
        mutableStateOf(initialName)
    }

    var itemQuantity by remember(initialQuantity) {
        mutableStateOf(initialQuantity)
    }

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {
            Text(
                if (isEditing) "Edit Item"
                else "Add New Item"
            )
        },

        text = {

            Column {

                Text("Enter the item name:")

                Spacer(modifier = Modifier.height(4.dp))

                OutlinedTextField(
                    value = itemName,
                    onValueChange = { itemName = it },
                    label = { Text("Item Name") },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Enter the quantity:")

                Spacer(modifier = Modifier.height(4.dp))

                OutlinedTextField(
                    value = itemQuantity,
                    onValueChange = { itemQuantity = it },
                    label = { Text("Item Quantity") },
                    singleLine = true
                )
            }
        },

        confirmButton = {

            Button(
                onClick = {
                    onSave(itemName, itemQuantity)
                }
            ) {
                Text(
                    if (isEditing) "Update"
                    else "Add"
                )
            }
        },

        dismissButton = {

            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}