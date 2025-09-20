    package com.example.movies.Data.Entity

    import androidx.room.Entity
    import androidx.room.ForeignKey
    import androidx.room.PrimaryKey

    @Entity(
        tableName = "invoice_services",
        foreignKeys = [
            ForeignKey(
                entity = Service::class,
                parentColumns = ["serviceId"],
                childColumns = ["serviceId"],
                onDelete = ForeignKey.CASCADE
            ),
            ForeignKey(
                entity = invoice::class,
                parentColumns = ["invoiceId"],
                childColumns = ["invoice_id"],
                onDelete = ForeignKey.CASCADE
            )
        ]
    )
    data class invoiceService(
        @PrimaryKey(autoGenerate = true) val id: Int = 0,
        val invoice_id: Int,
        val serviceId: Int,
        val quantity: Int,
        val totalPrice: Double
    )