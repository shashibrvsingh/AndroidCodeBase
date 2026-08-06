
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.util.UUID

val id = UUID.randomUUID().toString()

data class GroceryItem(
    val id: String ,
    val name: String,
    val quantity: String
)
@Composable
fun TodoList(
    modifier: Modifier = Modifier
) {
    var showAddItemsModalForm by remember { mutableStateOf(false) }

    var items by remember { mutableStateOf(emptyList<GroceryItem>()) }

    fun editItem(itemId: String, itemName: String, itemQuantity: String){
        showAddItemsModalForm = true

    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Box(
            modifier = modifier
                .weight(1f)
                .padding(vertical = 10.dp)
        ) {
            Row(
                modifier= modifier.padding(vertical = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)

            ) {
                Button(
                    onClick = { showAddItemsModalForm= true},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White
                    )
                ) {
                    Text("Add Items")
                }
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue,
                        contentColor = Color.White
                    )
                ) {
                    Text("Reset Items")
                }
            }
        }

        Box(
            modifier = Modifier.weight(6f)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(items) { item ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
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
                        Button(onClick={
                            editItem(item.id, item.name,item.quantity)
                        }){
                            Text("Edit")
                        }
                    }
                }
            }
        }
    }
    if (showAddItemsModalForm) {
        AddItemsModalForm(
            onDismiss = { showAddItemsModalForm = false },
            onAdd = {itemId, itemName,quantity ->
                val newItem = GroceryItem(
                    id= itemId,
                    name = itemName,
                    quantity= quantity)

                items = items + newItem
                println("Item added: $itemName")
                showAddItemsModalForm = false
            }
        )
    }
}


@Composable
fun AddItemsModalForm(
    onDismiss: () -> Unit,
    onAdd: (String, String, String) -> Unit
) {
    val itemId = UUID.randomUUID().toString()
    var itemName by remember { mutableStateOf("") }
    var itemQuantity by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text("Add New Item")
        },

        text = {
            Column {
                Text("Enter the item name:")

                Spacer(modifier = Modifier.height(3.dp))

                OutlinedTextField(
                    value = itemName,
                    onValueChange = { itemName = it },
                    label = { Text("Item Name") },
                    singleLine = true
                )

                Text("Enter the Qunatity:")

                Spacer(modifier = Modifier.height(3.dp))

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
                    onAdd(itemId, itemName,itemQuantity)
                }
            ) {
                Text("Add")
            }
        },

        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
