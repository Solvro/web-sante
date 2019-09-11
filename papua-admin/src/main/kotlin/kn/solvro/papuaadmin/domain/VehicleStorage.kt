package kn.solvro.papuaadmin.domain

import org.springframework.stereotype.Service

@Service
class VehicleStorage(private val vehicleRepository: VehicleRepository) {
    fun getAll() =
        vehicleRepository.getAll()

    fun getOne(id: Long) =
        vehicleRepository.getOne(id)

    fun save(vehicle: Vehicle) =
        vehicleRepository.save(vehicle)

    fun update(id: Long, vehicle: Vehicle) =
        vehicleRepository.update(id, vehicle)

    fun delete(id: Long) =
        vehicleRepository.delete(id)
}

interface VehicleRepository {
    fun getAll(): List<Vehicle>
    fun getOne(id: Long): Vehicle
    fun save(vehicle: Vehicle): Vehicle
    fun update(id: Long, vehicle: Vehicle): Vehicle
    fun delete(id: Long)
}

data class Vehicle(
    val id: Long = 0,
    val name: String
)