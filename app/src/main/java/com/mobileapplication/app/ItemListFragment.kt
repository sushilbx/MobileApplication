package com.mobileapplication.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.divider.MaterialDividerItemDecoration
import com.mobileapplication.app.databinding.FragmentItemListBinding
import com.mobileapplication.app.databinding.ItemFruitBinding

/** Experiment 10: a list of items in a RecyclerView. */
class ItemListFragment : Fragment(R.layout.fragment_item_list) {

    private var selected = NONE

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentItemListBinding.bind(view)
        selected = savedInstanceState?.getInt(KEY_SELECTED) ?: selected
        val items = resources.getStringArray(R.array.items)

        fun render() {
            binding.selected.text = if (selected == NONE) {
                getString(R.string.list_prompt)
            } else {
                getString(R.string.you_selected, items[selected])
            }
        }

        binding.items.addItemDecoration(
            MaterialDividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL).apply {
                dividerColor = ContextCompat.getColor(requireContext(), R.color.grey_line)
                dividerInsetStart = resources.getDimensionPixelSize(R.dimen.side_margin)
                dividerInsetEnd = dividerInsetStart
                isLastItemDecorated = false
            }
        )
        binding.items.adapter = ItemAdapter(items, selected) { position ->
            selected = position
            render()
        }
        render()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_SELECTED, selected)
    }

    private class ItemAdapter(
        private val items: Array<String>,
        private var selected: Int,
        private val onSelect: (Int) -> Unit
    ) : RecyclerView.Adapter<ItemAdapter.Holder>() {

        class Holder(val binding: ItemFruitBinding) : RecyclerView.ViewHolder(binding.root)

        override fun getItemCount() = items.size

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
            val inflater = LayoutInflater.from(parent.context)
            val holder = Holder(ItemFruitBinding.inflate(inflater, parent, false))
            holder.binding.root.setOnClickListener {
                val position = holder.bindingAdapterPosition
                if (position == RecyclerView.NO_POSITION) return@setOnClickListener
                val previous = selected
                selected = position
                if (previous != NONE) notifyItemChanged(previous)
                notifyItemChanged(position)
                onSelect(position)
            }
            return holder
        }

        override fun onBindViewHolder(holder: Holder, position: Int) {
            holder.binding.name.text = items[position]
            holder.binding.letter.text = items[position].take(1)
            holder.binding.root.isSelected = position == selected
        }
    }

    private companion object {
        const val KEY_SELECTED = "selected"
        const val NONE = -1
    }
}
