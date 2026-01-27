package com.example.documentocomprassap

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.documentocomprassap.update.UpdateChecker
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Checa de existe nova atualização disponível
        val updateChecker = UpdateChecker(this)
        updateChecker.checkForUpdate()

        recyclerView = findViewById(R.id.recyclerPurchasing)
        recyclerView.layoutManager = LinearLayoutManager(this)

        carregarLista()
    }

    private fun carregarLista() {

        val database = AppDatabase.getDatabase(this)
        val repository = PurchasingRepository(
            database.PurchasingDao(),
            RetrofitInstance.api
        )

        lifecycleScope.launch {
            val lista = repository.carregarDocumentos()
            recyclerView.adapter = PurchasingAdapter(lista) {
                item -> mostrarDialogEdicao(item, repository)
            }
        }

        /*lifecycleScope.launch {
            try {
                val response = RetrofitInstance.api.getPurchasingDocuments()
                val lista = response.d.results

                recyclerView.adapter = PurchasingAdapter(lista)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }*/
    }

    private fun mostrarDialogEdicao(
        item: PurchasingDocumentItem,
        repository: PurchasingRepository
    ) {
        val editText = EditText(this)
        editText.setText(item.PurchasingDocument)
        editText.isEnabled = true // Documento SAP NÃO muda (chave)

        AlertDialog.Builder(this)
            .setTitle("Editar documento")
            .setMessage("Marcar documento como alterado localmente?")
            .setView(editText)
            .setPositiveButton("Salvar") { _, _ ->

                lifecycleScope.launch {
                    repository.atualizarDocumento(
                        item.copy(
                            alteradoLocalmente = true,
                            pendenteSync = true
                        )
                    )

                    carregarLista()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

}