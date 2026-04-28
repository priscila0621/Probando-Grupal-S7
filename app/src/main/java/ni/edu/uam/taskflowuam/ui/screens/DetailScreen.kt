package ni.edu.uam.taskflow.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ni.edu.uam.taskflow.viewmodel.TaskViewModel

@Composable
fun DetailScreen(nav: NavController, vm: TaskViewModel, id: Int) {

    val task = vm.getTask(id)

    if (task == null) {
        Text("Tarea no encontrada")
        return
    }

    var showDelete by remember { mutableStateOf(false) }

    Column(Modifier.padding(16.dp)) {

        Text(task.title, style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(8.dp))

        Text(task.description)

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { nav.navigate("edit/$id") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Editar")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = { showDelete = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Eliminar")
        }
    }

    if (showDelete) {
        AlertDialog(
            onDismissRequest = { showDelete = false },
            confirmButton = {
                Button(onClick = {
                    vm.deleteTask(id)
                    nav.popBackStack()
                }) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDelete = false }) {
                    Text("Cancelar")
                }
            },
            title = { Text("Confirmar") },
            text = { Text("¿Seguro que deseas eliminar esta tarea?") }
        )
    }
}