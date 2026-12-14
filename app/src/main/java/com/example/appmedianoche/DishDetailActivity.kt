package com.example.appmedianoche

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.appmedianoche.util.EXTRA_MESSAGE_ID
import com.example.appmedianoche.util.Util
import com.example.appmedianoche.viewmodel.DishViewModel
import com.example.appmedianoche.domain.model.DishSummary
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.launch

class DishDetailActivity : AppCompatActivity() {

    private val dishViewModel: DishViewModel by viewModels { DishViewModel.Factory(application) }

    private lateinit var tvDishName: TextView
    private lateinit var tvDishPlace: TextView
    private lateinit var tvDishType: TextView
    private lateinit var tvDishRarity: TextView
    private lateinit var tvDishTaste: TextView
    private var dishId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dish_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // The dish id arrives from the previous screen
        val id = intent.getStringExtra(EXTRA_MESSAGE_ID)
        if (id.isNullOrEmpty()) {
            Toast.makeText(this, getString(R.string.msg_not_found), Toast.LENGTH_LONG).show()
            finish()
            return
        }
        dishId = id

        tvDishName = findViewById<TextView>(R.id.tvDishName)
        tvDishPlace = findViewById<TextView>(R.id.tvDishPlace)
        tvDishType = findViewById<TextView>(R.id.tvDishType)
        tvDishRarity = findViewById<TextView>(R.id.tvDishRarity)
        tvDishTaste = findViewById<TextView>(R.id.tvDishTaste)

        val btnVoteYes = findViewById<Button>(R.id.btnVoteYes)
        val btnVoteNo = findViewById<Button>(R.id.btnVoteNo)
        val btnMiniMap = findViewById<Button>(R.id.btnMiniMap)
        val btnEdit = findViewById<Button>(R.id.btnEdit)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        btnVoteYes.setOnClickListener(View.OnClickListener { view ->
            Toast.makeText(this, getString(R.string.vote_thanks), Toast.LENGTH_SHORT).show()
        })

        btnVoteNo.setOnClickListener(View.OnClickListener { view ->
            Toast.makeText(this, getString(R.string.vote_thanks), Toast.LENGTH_SHORT).show()
        })

        btnMiniMap.setOnClickListener(View.OnClickListener { view ->
            Util.openActivity(this, MapActivity::class.java, EXTRA_MESSAGE_ID, dishId)
        })
        btnEdit.setOnClickListener(View.OnClickListener { view ->
            Util.openActivity(this, DishFormActivity::class.java, EXTRA_MESSAGE_ID, dishId)
        })

        btnDelete.setOnClickListener(View.OnClickListener { view ->
            confirmDelete()
        })

        observeDish()
    }

    private fun observeDish() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                dishViewModel.observeDish(dishId).collect { item ->
                    if (item == null) finish() else showDish(item)
                }
            }
        }
    }

    private fun showDish(item: DishSummary) {
        val dish = item.dish
        tvDishName.text = dish.name
        tvDishPlace.text = item.place.name + " - " +
                getString(R.string.dish_price_hint) + dish.price
        tvDishType.text = resources.getStringArray(R.array.dish_type_options)[dish.type.ordinal]
        tvDishRarity.text = getString(R.string.filter_rarity) + " " + dish.rarityLevel + "/5"
        tvDishTaste.text = getString(R.string.dish_taste) + " " + item.averageScore
    }

    private fun confirmDelete() {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.dialog_delete_title))
            .setMessage(getString(R.string.dialog_delete_message))
            .setNegativeButton(getString(R.string.btn_cancel), null)
            .setPositiveButton(getString(R.string.btn_delete)) { dialog, which ->
                dishViewModel.removeDish(dishId) {
                    Toast.makeText(this, getString(R.string.msg_delete_success),
                        Toast.LENGTH_LONG).show()
                    finish()
                }
            }
            .show()
    }
}
