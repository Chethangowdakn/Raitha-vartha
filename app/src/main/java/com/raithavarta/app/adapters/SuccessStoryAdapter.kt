package com.raithavarta.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.transition.AutoTransition
import androidx.transition.TransitionManager
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raithavarta.app.R
import com.raithavarta.app.databinding.ItemSuccessStoryBinding
import com.raithavarta.app.model.SuccessStory

class SuccessStoryAdapter : ListAdapter<SuccessStory, SuccessStoryAdapter.StoryViewHolder>(Diff) {
    private val expandedIds = mutableSetOf<Int>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val binding = ItemSuccessStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) = holder.bind(getItem(position))

    inner class StoryViewHolder(private val binding: ItemSuccessStoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(story: SuccessStory) = with(binding) {
            Glide.with(farmerPhoto).load(story.photoRes).into(farmerPhoto)
            farmerName.text = story.farmerName
            storyMeta.text = "${story.district} - ${story.crop}"
            yieldIncrease.text = "+${story.yieldIncreasePercent}%"
            problem.text = root.context.getString(R.string.story_problem, story.problem)
            solution.text = root.context.getString(R.string.story_solution, story.solution)
            expandedContent.visibility = if (story.id in expandedIds) View.VISIBLE else View.GONE
            root.setOnClickListener {
                if (story.id in expandedIds) expandedIds.remove(story.id) else expandedIds.add(story.id)
                TransitionManager.beginDelayedTransition(root as ViewGroup, AutoTransition().setDuration(180))
                expandedContent.visibility = if (story.id in expandedIds) View.VISIBLE else View.GONE
            }
        }
    }

    object Diff : DiffUtil.ItemCallback<SuccessStory>() {
        override fun areItemsTheSame(oldItem: SuccessStory, newItem: SuccessStory): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SuccessStory, newItem: SuccessStory): Boolean = oldItem == newItem
    }
}
