package com.dam.animetracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dam.animetracker.data.AppDatabase
import com.dam.animetracker.data.User
import kotlinx.coroutines.launch

class AdminUsersActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_users)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewUsers)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val database = AppDatabase.getDatabase(this)
        val userDao = database.userDao()

        lifecycleScope.launch {
            val users = userDao.getAllUsers()
            recyclerView.adapter = UserAdapter(users)
        }
    }

    inner class UserAdapter(private val users: List<User>) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

        inner class UserViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val username: TextView = view.findViewById(R.id.textUsername)
            val userId: TextView = view.findViewById(R.id.textUserId)
            val email: TextView = view.findViewById(R.id.textUserEmail)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_user, parent, false)
            return UserViewHolder(view)
        }

        override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
            val user = users[position]
            holder.username.text = user.username
            holder.userId.text = "User ID: ${user.id}"
            holder.email.text = user.email
        }

        override fun getItemCount(): Int = users.size
    }
}
