package com.example.locationapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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

@Composable
fun TodoList(
    modifier: Modifier = Modifier
) {
    var showAddItemsModalForm by remember { mutableStateOf(false) }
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
            modifier = modifier.weight(6f)
        ) {
            Text("bull")
        }
    }
    if (showAddItemsModalForm) {
        AddItemsModalForm(
            onDismiss = { showAddItemsModalForm = false },
            onAdd = { itemName ->
                println("Item added: $itemName")
                showAddItemsModalForm = false
            }
        )
    }
}

@Composable
fun AddItemsModalForm(
    onDismiss: () -> Unit,
    onAdd: (String) -> Unit
) {
    var itemName by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,

        title = {
            Text("Add New Item")
        },

        text = {
            Column {
                Text("Enter the item name:")

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = itemName,
                    onValueChange = { itemName = it },
                    label = { Text("Item Name") },
                    singleLine = true
                )
            }
        },

        confirmButton = {
            Button(
                onClick = {
                    onAdd(itemName)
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

