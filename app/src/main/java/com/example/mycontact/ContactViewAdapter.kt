package com.example.mycontact

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mycontact.data.Contact
import com.example.mycontact.databinding.ItemContactBinding

class ContactViewAdapter(
    private val onEdit: (Contact) -> Unit,
    private val onDelete: (Contact) -> Unit
): RecyclerView.Adapter<ContactViewAdapter.ItemContactViewHolder>() {

    private val contacts = mutableListOf<Contact>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
        ): ItemContactViewHolder {
        val binding = ItemContactBinding.inflate(
            LayoutInflater.from(parent.context),
            parent, false
        )
        return ItemContactViewHolder(binding)

    }

    override fun onBindViewHolder(
        holder: ItemContactViewHolder,
        position: Int
    ) {
        holder.bind(contacts[position])
    }

    override fun getItemCount(): Int {
        return contacts.count()
    }

    inner class ItemContactViewHolder(private val binding: ItemContactBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(contact: Contact) {
            with(binding) {
                txtName.setText(contact.name)
                txtPhone.setText(contact.phone)

                btnEdit.setOnClickListener { onEdit(contact) }
                btnDelete.setOnClickListener { onDelete(contact) }
            }
        }
    }

    fun setItems(newData: List<Contact>) {
        contacts.clear()
        contacts.addAll(newData)
        notifyDataSetChanged()
    }
}
