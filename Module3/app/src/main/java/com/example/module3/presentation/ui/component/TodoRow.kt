package com.example.module3.presentation.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.module3.R
import com.example.module3.domain.model.TodoItem

@Composable
fun TodoRow(todo: TodoItem, onOpen: () -> Unit, onToggle: () -> Unit) {
    val checkboxDescription = stringResource(R.string.todo_toggle_description, todo.title)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
            .padding(start = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(todo.title, modifier = Modifier.weight(1f))
        Checkbox(
            checked = todo.isCompleted,
            onCheckedChange = { onToggle() },
            modifier = Modifier
                .testTag("todo_checkbox_${todo.id}")
                .semantics { contentDescription = checkboxDescription },
        )
    }
}