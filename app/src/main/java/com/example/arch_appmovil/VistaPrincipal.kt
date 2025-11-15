package com.example.arch_appmovil

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui  .unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun VistaPrincipal(vm: VistaModelo = viewModel()) {
    val estado by vm.ui.collectAsState()

    LaunchedEffect(Unit) { vm.recibir(Accion.Cargar) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Datos:")
        Spacer(Modifier.height(8.dp))
        estado.listado.forEachIndexed { idx, elem ->
            Row {
                Text(elem.nombre)
                Spacer(Modifier.width(8.dp))
                Button(onClick = { vm.recibir(Accion.CambiarFavorito(idx)) }) {
                    Text(if (elem.favorito) "Quitar" else "Favorito")
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}
