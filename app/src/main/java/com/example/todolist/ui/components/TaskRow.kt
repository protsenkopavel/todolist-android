package com.example.todolist.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.Task

@Composable
fun TaskRow(
    task: Task,
    onToggleDone: (Long) -> Unit,
    onDelete: (Long) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = task.isDone,
                onCheckedChange = { onToggleDone(task.id) }
            )

            Spacer(Modifier.width(8.dp))

            Text(
                text = task.title,
                modifier = Modifier.weight(1f),
                style = if (task.isDone) {
                    TextStyle(textDecoration = TextDecoration.LineThrough)
                } else {
                    LocalTextStyle.current
                }
            )

            TextButton(onClick = { onDelete(task.id) }) {
                Text("Удалить")
            }
        }
    }
}