package com.example.raitavarta

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tips: List<TipModel>
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val imageTip: ImageView =
            itemView.findViewById(R.id.imageTip)

        val titleTip: TextView =
            itemView.findViewById(R.id.titleTip)

        val descTip: TextView =
            itemView.findViewById(R.id.descTip)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TipViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_tip_card,
                parent,
                false
            )

        return TipViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TipViewHolder,
        position: Int
    ) {

        val tip = tips[position]

        holder.imageTip.setImageResource(tip.image)

        holder.titleTip.text = tip.title

        holder.descTip.text = tip.description
    }

    override fun getItemCount(): Int {

        return tips.size
    }
}