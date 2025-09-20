import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.example.movies.Data.Entity.Showtime
import com.example.movies.Data.Entity.room

@Entity(
    tableName = "room_showtime",
    foreignKeys = [
        ForeignKey(
            entity = room::class,
            parentColumns = ["roomId"],
            childColumns = ["roomId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Showtime::class,
            parentColumns = ["showtimeId"],
            childColumns = ["showtimeId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class RoomShowtime(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val roomId: Int,
    val showtimeId: Int
)
