package kn.solvro.papuaadmin.external

import kn.solvro.papuaadmin.domain.Vehicle
import kn.solvro.papuaadmin.domain.VehicleRepository
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.io.Serializable
import javax.persistence.Column
import javax.persistence.Entity
import javax.persistence.GeneratedValue
import javax.persistence.GenerationType.AUTO
import javax.persistence.Id
import javax.persistence.Table

@Repository
class JpaVehicleRepository(
    private val vehicleEntityRepository: JpaVehicleEntityRepository
) : VehicleRepository {
    override fun getAll() =
        vehicleEntityRepository.findAll()
            .map { it.toDomain() }

    override fun getOne(id: Long) =
        vehicleEntityRepository.findById(id)
            .orElseThrow { Exception() }
            .toDomain()

    override fun save(vehicle: Vehicle) =
        vehicle.toEntity()
            .let(vehicleEntityRepository::save)
            .toDomain()

    override fun update(id: Long, vehicle: Vehicle) =
        vehicleEntityRepository.findById(id)
            .orElseThrow { Exception() }
            .copy(name = vehicle.name)
            .let(vehicleEntityRepository::save)
            .toDomain()

    override fun delete(id: Long) =
        vehicleEntityRepository.deleteById(id)
}

@Repository
interface JpaVehicleEntityRepository : JpaRepository<VehicleEntity, Long>

@Entity
@Table(name = "vehicles")
data class VehicleEntity(
    @Id @GeneratedValue(strategy = AUTO) val id: Long = 0,
    @Column val name: String
) : Serializable

private fun VehicleEntity.toDomain() = Vehicle(
    id = id,
    name = name
)

private fun Vehicle.toEntity() = VehicleEntity(
    id = id,
    name = name
)