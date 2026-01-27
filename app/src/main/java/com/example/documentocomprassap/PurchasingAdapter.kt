package com.example.documentocomprassap

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PurchasingAdapter(
    private val list: List<PurchasingDocumentItem>,
    private val onEdit: (PurchasingDocumentItem) -> Unit
) : RecyclerView.Adapter<PurchasingAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txt: TextView = view.findViewById(R.id.txtPurchasingDocument)
        val txtStatus: TextView = view.findViewById(R.id.txtStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_purchasing_document, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.txt.text = list[position].PurchasingDocument
        if (item.pendenteSync) {
            holder.txtStatus.text = "Pendente de sincronização"
            holder.txtStatus.setTextColor(
                holder.itemView.context.getColor(android.R.color.holo_orange_dark)
            )
        } else {
            holder.txtStatus.text = "Sincronizado Agora"
            holder.txtStatus.setTextColor(
                holder.itemView.context.getColor(android.R.color.holo_green_dark)
            )
        }

        holder.itemView.setOnClickListener {
            onEdit(item)
        }
    }

    override fun getItemCount() = list.size
}