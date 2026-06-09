package com.jsxer17.demoapp2026.ui.notification

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.jsxer17.demoapp2026.data.remote.dto.NotificationDto
import com.jsxer17.demoapp2026.databinding.ItemNotificationBinding

class NotificationAdapter(
    private var notifications: List<NotificationDto> = emptyList(),
    private val onDeleteClick: (NotificationDto) -> Unit
) : RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder>() {

    inner class NotificationViewHolder(private val binding: ItemNotificationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(notification: NotificationDto) {
            binding.tvInvoiceNumber.text = "Compra: ${notification.invoice_number}"
            binding.tvStatus.text = notification.status
            binding.tvDateTime.text = notification.created_at

            binding.btnDelete.setOnClickListener {
                onDeleteClick(notification)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val binding = ItemNotificationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        holder.bind(notifications[position])
    }

    override fun getItemCount(): Int = notifications.size

    fun updateData(newNotifications: List<NotificationDto>) {
        notifications = newNotifications
        notifyDataSetChanged()
    }
}
