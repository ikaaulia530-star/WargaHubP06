package id.antasari.p06.wargahub

import android.app.Application
import androidx.room3.Room
import id.antasari.p06.wargahub.data.Preferences
import id.antasari.p06.wargahub.data.ReportRepository
import id.antasari.p06.wargahub.data.WargaDatabase
import id.antasari.p06.wargahub.platform.Notifier
import id.antasari.p06.wargahub.security.AuthRepository

class WargaHubApp : Application() {

    val auth by lazy { AuthRepository() }

    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            WargaDatabase::class.java,
            "wargahub_p06.db"
        ).build()
    }

    val reports by lazy {
        ReportRepository(database.reports(), auth)
    }

    val preferences by lazy {
        Preferences(applicationContext)
    }

    val notifier by lazy {
        Notifier(applicationContext)
    }

    override fun onCreate() {
        super.onCreate()
        notifier.prepare()
    }
}