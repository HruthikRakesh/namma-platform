package com.example.nammaplatform

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CoachAdapter(private val coachList: List<String>) :
    RecyclerView.Adapter<CoachAdapter.CoachViewHolder>() {

    class CoachViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val coachText: TextView = itemView.findViewById(R.id.coachText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CoachViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.coach_item, parent, false)

        return CoachViewHolder(view)
    }

    override fun onBindViewHolder(holder: CoachViewHolder, position: Int) {
        holder.coachText.text = coachList[position]
    }

    override fun getItemCount(): Int {
        return coachList.size
    }
}