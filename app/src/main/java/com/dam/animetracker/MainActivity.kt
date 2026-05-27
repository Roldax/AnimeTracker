package com.dam.animetracker

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AnimeAdapter
    private var isAdmin: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Comprobamos el rol del usuario que ha iniciado sesión leyendo las SharedPreferences
        val sharedPref = getSharedPreferences("AnimeTrackerPrefs", android.content.Context.MODE_PRIVATE)
        val loggedInUser = sharedPref.getString("LOGGED_IN_USER", null)
        // Si el nombre de usuario es "admin", le damos permisos de administrador
        isAdmin = (loggedInUser == "admin")

        // Configuramos la lista en pantalla (RecyclerView)
        recyclerView = findViewById(R.id.recyclerViewAnime)
        // Usamos un LinearLayoutManager para que los elementos se muestren uno debajo de otro (vertical)
        recyclerView.layoutManager = LinearLayoutManager(this)
        // Le pasamos al adaptador la lista de animes de nuestro repositorio y el rol del usuario
        adapter = AnimeAdapter(AnimeRepository.animes, isAdmin)
        recyclerView.adapter = adapter

        // Barra de navegación superior
        val topAppBar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.topAppBar)
        topAppBar.setNavigationIcon(android.R.drawable.ic_menu_myplaces)
        // Si el usuario pulsa en el icono de la barra, le llevamos a su perfil para ver/editar sus datos
        topAppBar.setNavigationOnClickListener {
            startActivity(Intent(this, UserProfileActivity::class.java))
        }

        // Botones flotantes (FABs)
        val fabAddAnime = findViewById<FloatingActionButton>(R.id.fabAddAnime)
        val fabViewUsers = findViewById<FloatingActionButton>(R.id.fabViewUsers)

        // Si es administrador, le mostramos los botones para añadir animes e inspeccionar usuarios
        if (isAdmin) {
            fabAddAnime.visibility = View.VISIBLE
            fabViewUsers.visibility = View.VISIBLE

            fabAddAnime.setOnClickListener {
                startActivity(Intent(this, AnimeFormActivity::class.java))
            }

            fabViewUsers.setOnClickListener {
                startActivity(Intent(this, AdminUsersActivity::class.java))
            }
        } else {
            // Si es un usuario corriente, ocultamos por completo los botones flotantes de edición
            fabAddAnime.visibility = View.GONE
            fabViewUsers.visibility = View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        // Cuando regresamos a esta pantalla (por ejemplo, después de añadir o editar un anime),
        // refrescamos la lista para que se vean los cambios en el catálogo al instante
        adapter.notifyDataSetChanged()
    }

    // Adaptador interno para pintar los elementos del catálogo
    inner class AnimeAdapter(private var animes: MutableList<Anime>, private val isAdmin: Boolean) : RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder>() {

        // ViewHolder que representa la vista física de cada fila de anime (item_anime.xml)
        inner class AnimeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val title: TextView = view.findViewById(R.id.animeTitle)
            val status: TextView = view.findViewById(R.id.animeStatus)
            val rating: RatingBar = view.findViewById(R.id.animeRating)
            val votesCount: TextView = view.findViewById(R.id.animeVotesCount)
            val cover: com.google.android.material.imageview.ShapeableImageView = view.findViewById(R.id.animeCover)
            val btnEdit: ImageView = view.findViewById(R.id.btnEdit)
            val btnDelete: ImageView = view.findViewById(R.id.btnDelete)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimeViewHolder {
            // Inflamos el XML de la fila del anime para convertirlo en objeto de código Kotlin
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_anime, parent, false)
            return AnimeViewHolder(view)
        }

        override fun onBindViewHolder(holder: AnimeViewHolder, position: Int) {
            val anime = animes[position]
            // Rellenamos los datos del anime correspondiente a esta posición
            holder.title.text = anime.name
            holder.status.text = "Status: ${anime.status}"
            holder.rating.rating = anime.rating // Nota media calculada dinámicamente
            holder.votesCount.text = "(${anime.votesCount} votos)"
            
            // Si tiene una imagen de portada local configurada en R.drawable, la cargamos
            anime.coverResId?.let {
                holder.cover.setImageResource(it)
            } ?: run {
                // Si no, le ponemos un fondo gris
                holder.cover.setImageResource(0)
                holder.cover.setBackgroundColor(android.graphics.Color.LTGRAY)
            }
            
            // Si el usuario hace clic en el anime, le llevamos a su pantalla de detalles
            holder.itemView.setOnClickListener {
                val intent = Intent(this@MainActivity, AnimeDetailActivity::class.java)
                intent.putExtra("ANIME_ID", anime.id)
                startActivity(intent)
            }

            // Opciones especiales si es administrador
            if (isAdmin) {
                // Hacemos visibles los iconos de lápiz (editar) y papelera (eliminar)
                holder.btnEdit.visibility = View.VISIBLE
                holder.btnDelete.visibility = View.VISIBLE

                // Botón Editar
                holder.btnEdit.setOnClickListener {
                    val intent = Intent(this@MainActivity, AnimeFormActivity::class.java)
                    intent.putExtra("ANIME_ID", anime.id)
                    startActivity(intent)
                }

                // Botón Eliminar con diálogo de confirmación
                holder.btnDelete.setOnClickListener {
                    AlertDialog.Builder(this@MainActivity)
                        .setTitle("Eliminar Anime")
                        .setMessage("¿Estás seguro de que quieres borrar ${anime.name}?")
                        .setPositiveButton("Sí") { _, _ ->
                            // Lo borramos del catálogo en memoria
                            AnimeRepository.animes.remove(anime)
                            notifyDataSetChanged() // Refrescamos la pantalla
                            Toast.makeText(this@MainActivity, "Borrado: ${anime.name}", Toast.LENGTH_SHORT).show()
                        }
                        .setNegativeButton("No", null)
                        .show()
                }
            } else {
                // Si no es admin, ocultamos los botones de edición
                holder.btnEdit.visibility = View.GONE
                holder.btnDelete.visibility = View.GONE
            }
        }

        override fun getItemCount(): Int = animes.size
    }
}
