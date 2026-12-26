package com.mamay.firebaseug.repositori

import com.google.firebase.firestore.FirebaseFirestore
import com.mamay.firebaseug.modeldata.Siswa
import kotlinx.coroutines.tasks.await

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSatuSiswa(id: Long): Siswa?
    suspend fun editSatuSiswa(id: Long, siswa: Siswa)
    suspend fun hapusSatuSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                Siswa(
                    id = doc.getLong("id") ?: 0,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc.getString("alamat") ?: "",
                    telpon = doc.getString("telpon") ?: ""
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        val docRef = if (siswa.id == 0L) collection.document() else collection.document(siswa.id.toString())
        val data = hashMapOf(
            "id" to (siswa.id.takeIf { it != 0L } ?: docRef.id.hashCode()),
            "nama" to siswa.nama,
            "alamat" to siswa.alamat,
            "telpon" to siswa.telpon
        )
        docRef.set(data).await()
    }

    private suspend fun dokumenSiswa(id: Long) =
        collection.whereEqualTo("id", id).limit(2).get().await().documents.singleOrNull()

    override suspend fun getSatuSiswa(id: Long): Siswa? {
        val doc = dokumenSiswa(id) ?: return null
        return Siswa(
            id = id,
            nama = doc.getString("nama") ?: "",
            alamat = doc.getString("alamat") ?: "",
            telpon = doc.getString("telpon") ?: ""
        )
    }

    override suspend fun editSatuSiswa(id: Long, siswa: Siswa) {
        val doc = checkNotNull(dokumenSiswa(id))
        doc.reference.update(
            mapOf(
                "nama" to siswa.nama,
                "alamat" to siswa.alamat,
                "telpon" to siswa.telpon
            )
        ).await()
    }

    override suspend fun hapusSatuSiswa(id: Long) {
        val doc = checkNotNull(dokumenSiswa(id))
        doc.reference.delete().await()
    }
}
