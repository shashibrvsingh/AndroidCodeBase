package com.example.androidbasiccodebase
import android.R.attr.icon
import android.R.attr.onClick
import android.util.Log
import java.util.UUID
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


data class GroceryItem(
    val id: String,
    val name: String,
    val quantity: String
)

@Composable
fun TodoList(
    modifier: Modifier = Modifier
) {
    var showAddItemModalForm by remember { mutableStateOf(false) }

    var itemList by remember {
        mutableStateOf<List<GroceryItem>>(emptyList())
    }
    var editedItem by remember {
        mutableStateOf<GroceryItem?>(null)
    }

    fun editItemFunction(id: String, name: String, quantity: String) {
       editedItem=    GroceryItem(
            id = id,
            name = name,
            quantity = quantity
        )
        showAddItemModalForm = true

    }


    Column(
        modifier = Modifier.fillMaxSize(
            0.5f
        ).padding(20.dp).background(Color.White)
    ) {
        Box(
            modifier = Modifier.fillMaxSize().weight(1f)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier.fillMaxSize().weight(1f)
                ) {
                    Button(onClick = { showAddItemModalForm = true }) {
                        Text("Add Items")
                    }
                }
                Box(
                    modifier = Modifier.fillMaxSize().weight(1f)
                ) {
                    Button(onClick = { }) {
                        Text("Reset Items")
                    }
                }

            }

        }

        Box(
            modifier = Modifier.fillMaxSize().weight(9f)
        ) {
//********   box for Lazy Column *********
            LazyColumn {
                items(itemList) { item ->

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically

                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize().weight(4f)
                        ) {
                            Text(
                                text = "${item.name} ",
                                fontSize = 20.sp,
                            )
                        }
                        Box(
                            modifier = Modifier.fillMaxSize().weight(2f)

                        ) {
                            Text(
                                text = "${item.quantity} ",
                                fontSize = 20.sp,
                            )
                        }
//********   box for icon delete button *********
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .weight(2f)
                        ) {
                            IconButton(
                                onClick = {
                                    editItemFunction(item.id, item.name, item.quantity)
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    tint = Color.Blue,
                                    contentDescription = "Edit item"
                                )
                            }
                        }
//********   box for icon edit button *********
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .weight(2f)
                        ) {
                            IconButton(
                                onClick = {
                                    itemList = itemList.filter {
                                        it.id != item.id
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    tint = Color.Red,
                                    contentDescription = "Delete item"
                                )
                            }
                        }
// ***************


                    }

                }
            }
//********   box for Lazy Column *********


        }


    }

    if (showAddItemModalForm) {
        AddTodoItemModalForm(

            onDismissRequest = {
                showAddItemModalForm = false
            },
            onConfirmation = { itemId, itemName, itemQuantity ->
//                code to update the item in the list

                val updatedItem = GroceryItem(
                    id = itemId,
                    name = itemName,
                    quantity = itemQuantity
                )
                Log.d("GROCERY_DEBUG", "itemId = $itemList")
//                print( itemId)
                itemList = if (itemList.any { it.id == itemId }) {
                    Log.d("item exits", "${(itemList.any { it.id == itemId })}")
                    // editing an existing item -> replace it in place
                    Log.d("Line no:  ", "${itemId }")
//                    Log.d("Line no:  ", "${ }")

                    itemList.map { if (it.id == itemId) updatedItem else it }
                } else {
                    // new item -> append
                    itemList + updatedItem
                }

                editedItem = null
                showAddItemModalForm = false
            },
            editedItem

        )
    }
}

@Composable
fun AddTodoItemModalForm(
    onDismissRequest: () -> Unit,
    onConfirmation: (String, String, String) -> Unit
    , editedItem: GroceryItem?
) {
    val itemId = UUID.randomUUID().toString()
//    var itemId by remember { mutableStateOf() }
    var itemName by remember { mutableStateOf(editedItem?.name ?: "") }
    var itemQuantity by remember { mutableStateOf(editedItem?.quantity ?: "") }

    AlertDialog(
        onDismissRequest = {
            onDismissRequest()
        },

        title = {
            Text("Add Todo")
        },

        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = itemName,
                    onValueChange = {
                        itemName = it
                    },
                    label = {
                        Text("itemName")
                    },
                    singleLine = true
                )

                OutlinedTextField(
                    value = itemQuantity,
                    onValueChange = {
                        itemQuantity = it
                    },
                    label = {
                        Text("itemQuantity")
                    },
                    minLines = 3
                )
            }
        },

        confirmButton = {
            TextButton(
                onClick = {
                    onConfirmation(editedItem?.id?: itemId,itemName, itemQuantity)
                }
            ) {
                Text(if (editedItem != null) "Update" else "Submit")
            }
        },

        dismissButton = {
            TextButton(
                onClick = {
                    onDismissRequest()
                }
            ) {
                Text("Cancel")
            }
        }
    )
}



@Composable
fun FilledButtonExample(onClick: () -> Unit) {
    Button(onClick = { onClick() }) {
        Text("Filled")
    }
}
@Composable
fun ElevatedButtonExample(onClick: () -> Unit) {
    ElevatedButton(
        onClick = { onClick() },
        colors= ButtonDefaults.elevatedButtonColors(
        containerColor = Color.Yellow,
        contentColor = Color.Blue
    ),
        border = BorderStroke(
            width = 2.dp,
            color = Color.Red
        )
    ) {
        Text("Elevated")
    }
}
@Composable
fun BestButton() {
    Button(
        onClick = {
            // Handle click
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF2563EB),   // Blue
            contentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 10.dp
        )
    ) {
        Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Continue",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview
@Composable
fun ToggleIconButtonExample() {
    // isToggled initial value should be read from a view model or persistent storage.
    var isToggled by rememberSaveable { mutableStateOf(false) }

    IconButton(
        onClick = { isToggled = !isToggled }
    ) {
        Icon(
            painter = if (isToggled) painterResource(R.drawable.ic_launcher_background) else painterResource(R.drawable.ic_launcher_background),
            contentDescription = if (isToggled) "Selected icon button" else "Unselected icon button."
        )
    }
}