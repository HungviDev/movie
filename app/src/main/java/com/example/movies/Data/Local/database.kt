package com.example.movies.Data.Local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.movies.Data.Dao.InvoiceServiceDao
import com.example.movies.Data.Dao.PromotionDAO
import com.example.movies.Data.Dao.ShowtimeDAO
import com.example.movies.Data.Dao.TicketDAO
import com.example.movies.Data.Dao.movieDAO
import com.example.movies.Data.Dao.roomDAO
import com.example.movies.Data.Dao.seatDAO
import com.example.movies.Data.Dao.serviceDAO
import com.example.movies.Data.Dao.userDAO
import com.example.movies.Data.Entity.Service
import com.example.movies.Data.Entity.Showtime
import com.example.movies.Data.Entity.invoice
import com.example.movies.Data.Entity.invoiceService
import com.example.movies.Data.Entity.movie
import com.example.movies.Data.Entity.promotion
import com.example.movies.Data.Entity.room
import com.example.movies.Data.Entity.seat
import com.example.movies.Data.Entity.ticket
import com.example.movies.Data.Entity.user
import kotlin.jvm.java

@Database(entities = [user::class, ticket::class, Showtime::class, seat::class, room::class, promotion::class, movie::class, invoice::class, Service::class,invoiceService::class], version = 1)
abstract class database: RoomDatabase() {
    abstract fun userDao(): userDAO
    abstract fun ticketDao(): TicketDAO
    abstract fun showtimeDao(): ShowtimeDAO
    abstract fun seatDao(): seatDAO
    abstract fun roomDao(): roomDAO
    abstract fun promotionDao(): PromotionDAO
    abstract fun movieDao(): movieDAO
    abstract fun invoiceDao(): InvoiceServiceDao
    abstract fun serviceDao(): serviceDAO

    companion object {
        private var INSTANCE: database? = null
        fun getDatabase(context: Context): database {
            if (INSTANCE == null) {
                synchronized(this) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        database::class.java,
                        "Movies" // tên database
                    )
                        .build()
                }
            }
            return INSTANCE!!
        }
    }
}