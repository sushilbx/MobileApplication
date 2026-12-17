package com.mobileapplication.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.divider.MaterialDividerItemDecoration
import com.mobileapplication.app.databinding.FragmentHomeBinding
import com.mobileapplication.app.databinding.ItemExperimentBinding

/** Lists all experiments. */
class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentHomeBinding.bind(view)
        binding.experiments.addItemDecoration(
            MaterialDividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL).apply {
                dividerColor = ContextCompat.getColor(requireContext(), R.color.grey_line)
                dividerInsetStart = resources.getDimensionPixelSize(R.dimen.side_margin)
                dividerInsetEnd = dividerInsetStart
                isLastItemDecorated = false
            }
        )
        binding.experiments.adapter = ExperimentAdapter { experiment ->
            val navController = findNavController()
            // Ignore a second tap while the first one is already opening a screen.
            if (navController.currentDestination?.id == R.id.homeFragment) {
                navController.navigate(experiment.destination)
            }
        }
    }

    private class ExperimentAdapter(
        private val onClick: (Experiment) -> Unit
    ) : RecyclerView.Adapter<ExperimentAdapter.Holder>() {

        class Holder(val binding: ItemExperimentBinding) : RecyclerView.ViewHolder(binding.root)

        override fun getItemCount() = experiments.size

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
            val inflater = LayoutInflater.from(parent.context)
            return Holder(ItemExperimentBinding.inflate(inflater, parent, false))
        }

        override fun onBindViewHolder(holder: Holder, position: Int) {
            val experiment = experiments[position]
            holder.binding.number.text = (position + 1).toString()
            holder.binding.name.setText(experiment.title)
            holder.binding.widget.text = experiment.widget
            holder.binding.root.setOnClickListener { onClick(experiment) }
        }
    }
}
