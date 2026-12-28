package com.example.figma_collaboration

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val model = ViewModelProvider(requireActivity())[ShopModel::class.java]
        model.load(resources)
        setupOrder(view, model)

        val grid = view.findViewById<RecyclerView>(R.id.products)
        val adapter = ProductAdapter()
        val columns = resources.getInteger(R.integer.columns)
        grid.layoutManager = GridLayoutManager(requireContext(), columns)
        grid.adapter = adapter
        grid.itemAnimator = null

        fun showDeals() {
            val heading = view.findViewById<TextView>(R.id.heading)
            heading.text = model.category ?: getString(R.string.popular)
            adapter.show(model.products.filter {
                model.category == null || it.category == model.category
            })
        }

        showDeals()
        view.findViewById<View>(R.id.dealsHeader).setOnClickListener {
            val categories = model.products.map { it.category }.distinct()
            val choices = listOf(getString(R.string.all_deals)) + categories
            AlertDialog.Builder(requireContext())
                .setTitle(R.string.categories)
                .setItems(choices.toTypedArray()) { _, index ->
                    model.category = categories.getOrNull(index - 1)
                    showDeals()
                }
                .show()
        }
    }

    private fun setupOrder(view: View, model: ShopModel) {
        val amount = resources.getInteger(R.integer.order_amount)
        val discount = resources.getInteger(R.integer.order_discount)
        val reducedAmount = amount * (100 - discount) / 100.0
        val button = view.findViewById<TextView>(R.id.repeatOrder)
        view.findViewById<TextView>(R.id.orderOffer).text = getString(R.string.offer, discount)
        view.findViewById<TextView>(R.id.orderTotal).text = getString(R.string.total, amount)

        fun updateButton() {
            button.setText(if (model.repeatOrder) R.string.remove_order else R.string.repeat_order)
        }

        updateButton()
        button.setOnClickListener {
            if (model.repeatOrder) {
                model.repeatOrder = false
                updateButton()
            } else {
                AlertDialog.Builder(requireContext())
                    .setTitle(getString(R.string.again, discount))
                    .setMessage(getString(R.string.previous_items, reducedAmount))
                    .setPositiveButton(R.string.confirm) { _, _ ->
                        model.repeatOrder = true
                        updateButton()
                    }
                    .setNegativeButton(android.R.string.cancel, null)
                    .show()
            }
        }
    }
}
