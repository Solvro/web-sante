package kn.solvro.papuaadmin.api

import kn.solvro.papuaadmin.domain.Vehicle
import kn.solvro.papuaadmin.domain.VehicleStorage
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/vehicles")
class VehicleEndpoint(private val vehicleStorage: VehicleStorage) {
    @GetMapping("")
    fun getAll() =
        vehicleStorage.getAll()
            .map { it.toResponse() }

    @GetMapping("/{id}")
    fun getSingle(@PathVariable("id") id: Long) =
        vehicleStorage.getOne(id)
            .toResponse()

    @PostMapping("")
    fun save(@RequestBody vehicleRequest: VehicleRequest) =
        vehicleRequest.toDomain()
            .let(vehicleStorage::save)
            .toResponse()

    @PutMapping("/{id}")
    fun update(
        @PathVariable("id") id: Long,
        @RequestBody vehicleRequest: VehicleRequest
    ) =
        vehicleRequest.toDomain()
            .let { vehicleStorage.update(id, it) }
            .toResponse()

    @DeleteMapping("/{id}")
    fun delete(@PathVariable("id") id: Long) =
        vehicleStorage.delete(id)
}

data class VehicleRequest(
    val name: String
)

data class VehicleResponse(
    val id: Long,
    val name: String
)

private fun VehicleRequest.toDomain() = Vehicle(
    name = name
)

private fun Vehicle.toResponse() = VehicleResponse(
    id = id,
    name = name
)
