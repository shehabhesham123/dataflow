package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.core.data.handler.HandlerContext
import com.example.myapplication.core.data.policy.ExponentialRetryPolicy
import com.example.myapplication.features.location.data.datasource.CacheDataSource
import com.example.myapplication.features.location.data.datasource.PreferenceDataSource
import com.example.myapplication.features.location.data.datasource.RemoteDataSource
import com.example.myapplication.features.location.data.handler.CacheHandler
import com.example.myapplication.features.location.data.handler.PreferenceHandler
import com.example.myapplication.features.location.data.handler.RemoteHandler
import com.example.myapplication.features.location.data.key.LocationDataKey
import com.example.myapplication.features.location.data.local.database.Dao
import com.example.myapplication.features.location.data.local.preference.SharedPreference
import com.example.myapplication.features.location.data.remote.ApiService
import com.example.myapplication.features.location.data.repo.LocationRepoImpl
import com.example.myapplication.features.location.data.request.GetClientRoleRequest
import com.example.myapplication.features.location.presentation.viewmodel.LocationViewmodel
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    @OptIn(DelicateCoroutinesApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        val remoteHandler = RemoteHandler(
            null, RemoteDataSource(ApiService),
            ExponentialRetryPolicy()
        )
        val cacheHandler =
            CacheHandler(remoteHandler, CacheDataSource(Dao), ExponentialRetryPolicy())
        val preferenceHandler =
            PreferenceHandler(
                cacheHandler,
                PreferenceDataSource(SharedPreference),
                ExponentialRetryPolicy()
            )
        val viewmodel = LocationViewmodel(LocationRepoImpl(preferenceHandler))
        viewmodel.getRole()

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}