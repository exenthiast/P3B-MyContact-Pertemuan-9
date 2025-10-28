package com.example.mycontact

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycontact.data.AppDatabase
import com.example.mycontact.data.Contact
import com.example.mycontact.databinding.ActivityMainBinding
import com.example.mycontact.databinding.FormContactBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val contactDao by lazy { AppDatabase.get(this).contactDao() }
    private lateinit var contactViewAdapter: ContactViewAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        contactViewAdapter = ContactViewAdapter(
            onEdit = { contact -> showEditDialog(contact)},
            onDelete = { contact -> showDeleteDialog(contact)}
        )

        refreshList()

        with(binding) {
            rvContact.apply {
                adapter = contactViewAdapter
                layoutManager = LinearLayoutManager(this@MainActivity)
            }
            btnAdd.setOnClickListener {
                showAddDialog()
            }
        }
    }

    private fun refreshList() {
        lifecycleScope.launch {
            val items = withContext(Dispatchers.IO) { contactDao.getAll() }
            contactViewAdapter.setItems(items)
        }
    }

    private fun showAddDialog() {
        val formBinding = FormContactBinding.inflate(layoutInflater)

        val builder = AlertDialog.Builder(this@MainActivity)
        builder.setTitle("Add Contact")
        builder.setView(formBinding.root)

        builder.setPositiveButton("Save") { dialog, which ->
            val name = formBinding.edtName.text.toString().trim()
            val phone = formBinding.edtPhone.text.toString().trim()


            if (name.isEmpty() || phone.isEmpty()) {
                lifecycleScope.launch {
                    withContext(Dispatchers.IO) {
                        contactDao.insert(Contact(name = name, phone = phone))
                    }
                    withContext(Dispatchers.Main) {
                        refreshList()
                    }
                }
            } else {
                Toast.makeText(
                    this@MainActivity,
                    "Nama dan Phone harus diisi.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        builder.setNeutralButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }

        val dialog = builder.create()
        dialog.show()
    }

    private fun showEditDialog(contact: Contact) {

    }

    private fun showDeleteDialog(contact: Contact) {

    }
}
