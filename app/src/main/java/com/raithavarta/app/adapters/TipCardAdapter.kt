package com.raithavarta.app.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raithavarta.app.R
import com.raithavarta.app.databinding.ItemTipCardBinding
import com.raithavarta.app.model.FarmingTip

class TipCardAdapter(
    private val onLike: (FarmingTip) -> Unit,
    private val onSave: (FarmingTip) -> Unit,
    private val onViewed: (FarmingTip) -> Unit
) : ListAdapter<FarmingTip, TipCardAdapter.TipViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val binding = ItemTipCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TipViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        holder.bind(getItem(position))
        onViewed(getItem(position))
    }

    inner class TipViewHolder(private val binding: ItemTipCardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(tip: FarmingTip) = with(binding) {
            Glide.with(cropImage).load(tip.imageRes).into(cropImage)
            cropName.text = tip.cropName
            pestName.text = tip.pestName
            actionTip.text = tip.actionTip
            kannadaTip.text = tip.kannadaTip
            bestTime.text = root.context.getString(R.string.best_time) + ": " + tip.bestTime
            district.text = root.context.getString(R.string.district) + ": " + tip.district
            soilType.text = root.context.getString(R.string.soil_type) + ": " + tip.soilType
            likeButton.text = if (tip.isLiked) root.context.getString(R.string.liked) else root.context.getString(R.string.like)
            saveButton.text = if (tip.isSaved) root.context.getString(R.string.saved_state) else root.context.getString(R.string.save_offline)
            likeButton.setOnClickListener { onLike(tip) }
            saveButton.setOnClickListener { onSave(tip) }
            shareButton.setOnClickListener {
                val share = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "${tip.cropName} - ${tip.pestName}\n${tip.actionTip}\n${tip.kannadaTip}")
                }
                root.context.startActivity(Intent.createChooser(share, root.context.getString(R.string.share)))
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<FarmingTip>() {
        override fun areItemsTheSame(oldItem: FarmingTip, newItem: FarmingTip): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: FarmingTip, newItem: FarmingTip): Boolean = oldItem == newItem
    }
}
