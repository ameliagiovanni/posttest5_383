package com.amel.pmob383

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var rvStatus:RecyclerView
    private lateinit var rvUnggahan: RecyclerView
    private lateinit var unggahanAdapter: UnggahanAdapter
    private lateinit var statusAdapter: StatusAdapter
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var unggahanDao: UnggahanDao
    private lateinit var appExecutor: AppExecutor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val db = DatabaseUnggahan.getDatabase(this)
        unggahanDao = db.unggahanDao()
        appExecutor = AppExecutor()

        rvStatus = findViewById(R.id.rv_status)
        rvStatus.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        statusAdapter = StatusAdapter(getDummyStatus())
        rvStatus.adapter = statusAdapter

        unggahanAdapter = UnggahanAdapter(
            onEdit = { unggahan ->
                val intent = Intent(this, UnggahActivity::class.java)
                intent.putExtra(UnggahActivity.EXTRA_POST, unggahan)
                startActivity(intent)
            },
            onDelete = { unggahan ->
                deleteUnggahan(unggahan)
            }
        )

        rvUnggahan = findViewById(R.id.rv_unggahan)
        rvUnggahan.adapter = unggahanAdapter
        rvUnggahan.layoutManager = LinearLayoutManager(this)
        rvUnggahan.isNestedScrollingEnabled = false

        // Observe LiveData
        unggahanDao.getAllUnggahan().observe(this, Observer { unggahanList ->
            unggahanList?.let {
                unggahanAdapter.setData(it)
            }
        })

        fabAdd = findViewById(R.id.fab_add)
        fabAdd.setOnClickListener {
            val intent = Intent(this, UnggahActivity::class.java)
            startActivity(intent)
        }
    }

    private fun deleteUnggahan(unggahan: Unggahan) {
        appExecutor.diskIO.execute {
            unggahanDao.delete(unggahan)

            runOnUiThread {
                Toast.makeText(this, "Unggahan ${unggahan.username} dihapus", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getDummyStatus(): List<Status> {
        return listOf(
            Status("amel", R.drawable.person_24),
            Status("anggun", R.drawable.person_24),
            Status("adel", R.drawable.person_24),
            Status("uti", R.drawable.person_24),
            Status("brilian", R.drawable.person_24),
            Status("nathan", R.drawable.person_24),
            Status("freda", R.drawable.person_24)
        )
    }
}