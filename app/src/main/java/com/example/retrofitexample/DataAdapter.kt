package com.example.retrofitexample

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DataAdapter(val repos: List<Model>) :
    RecyclerView.Adapter<DataAdapter.ViewHolder>() {
    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView) {

        val id:TextView = itemView.findViewById(R.id.idText)
        val name:TextView = itemView.findViewById(R.id.nametxt)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataAdapter.ViewHolder {
        return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.row,parent,false))
    }

    override fun onBindViewHolder(holder: DataAdapter.ViewHolder, position: Int) {
        holder.id.text=repos[position].id.toString()
        holder.name.text=repos[position].name
    }

    override fun getItemCount(): Int {
        return repos.size
    }
}