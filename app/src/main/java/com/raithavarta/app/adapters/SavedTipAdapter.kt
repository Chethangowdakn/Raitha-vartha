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

class SavedTipAdapter(
    private val onLike: (FarmingTip) -> Unit
) : ListAdapter<FarmingTip, SavedTipAdapter.SavedViewHolder>(Diff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SavedViewHolder {
        val binding = ItemTipCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SavedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SavedViewHolder, position: Int) = holder.bind(getItem(position))

    inner class SavedViewHolder(private val binding: ItemTipCardBinding) : RecyclerView.ViewHolder(binding.root) {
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
            saveButton.text = root.context.getString(R.string.offline)
            saveButton.isEnabled = false
            likeButton.setOnClickListener { onLike(tip) }
            shareButton.setOnClickListener {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "${tip.cropName}: ${tip.actionTip}\n${tip.kannadaTip}")
                }
                root.context.startActivity(Intent.createChooser(intent, root.context.getString(R.string.share)))
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<FarmingTip>() {
        override fun areItemsTheSame(oldItem: FarmingTip, newItem: FarmingTip): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: FarmingTip, newItem: FarmingTip): Boolean = oldItem == newItem
    }
}
