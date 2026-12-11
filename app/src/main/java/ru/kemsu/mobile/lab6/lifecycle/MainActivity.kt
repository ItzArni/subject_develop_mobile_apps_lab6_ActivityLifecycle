package ru.kemsu.mobile.lab6.lifecycle

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// Демонстрационный журнал текущего процесса. Полная история также доступна в Logcat.
object LifecycleTrace {
    private val _events = MutableStateFlow<List<String>>(emptyList())
    val events = _events.asStateFlow()
    fun record(message: String) {
        Log.d("ActivityLifecycle", message)
        _events.value = (_events.value + message).takeLast(100)
    }
}

class MainActivity : ComponentActivity() {
    private fun record(event: String) = LifecycleTrace.record(
        "${System.identityHashCode(this).toString(16)}: $event"
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        record("onCreate")
        enableEdgeToEdge()
        setContent { MaterialTheme { LifecycleScreen() } }
    }
    override fun onStart() { super.onStart(); record("onStart") }
    override fun onResume() { super.onResume(); record("onResume") }
    override fun onPause() { record("onPause"); super.onPause() }
    override fun onStop() { record("onStop"); super.onStop() }
    override fun onRestart() { super.onRestart(); record("onRestart") }
    override fun onDestroy() {
        record("onDestroy changingConfiguration=$isChangingConfigurations")
        super.onDestroy()
    }
}

@Composable
fun LifecycleScreen() {
    val events by LifecycleTrace.events.collectAsState()
    var count by rememberSaveable { mutableIntStateOf(0) }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("ActivityLifecycle", style = MaterialTheme.typography.headlineSmall)
            Text("Нажмите Home и вернитесь в приложение, затем поверните экран. В Logcat используйте тег ActivityLifecycle.")
            Button(onClick = { count++ }, modifier = Modifier.testTag("counter")) {
                Text("Счетчик: $count")
            }
            Text("Журнал событий текущего процесса", style = MaterialTheme.typography.titleMedium)
            LazyColumn(Modifier.weight(1f).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(events) { Text(it, style = MaterialTheme.typography.bodyMedium) }
            }
        }
    }
}
