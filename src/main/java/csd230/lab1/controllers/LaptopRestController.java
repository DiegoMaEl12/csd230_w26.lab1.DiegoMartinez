package csd230.lab1.controllers;

import csd230.lab1.entities.LaptopEntity;
import csd230.lab1.repositories.LaptopEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Laptop REST API", description = "JSON API for managing laptops")
@RestController
@RequestMapping("/api/rest/laptops")
@CrossOrigin(origins = "*")
public class LaptopRestController {
    private final LaptopEntityRepository laptopRepository;

    public LaptopRestController(LaptopEntityRepository laptopRepository) {
        this.laptopRepository = laptopRepository;
    }

    @Operation(summary = "Get all laptops as JSON")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of laptops",
                    content = @Content(schema = @Schema(implementation = LaptopEntity.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @GetMapping
    public List<LaptopEntity> all() {
        return laptopRepository.findAll();
    }

    @Operation(summary = "Get a single laptop by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Laptop found",
                    content = @Content(schema = @Schema(implementation = LaptopEntity.class))),
            @ApiResponse(responseCode = "404", description = "Laptop not found",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @GetMapping("/{id}")
    public LaptopEntity getLaptop(@PathVariable Long id) {
        return laptopRepository.findById(id)
                .orElseThrow(() -> new LaptopNotFoundException(id));
    }

    @Operation(summary = "Create a new laptop")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Laptop created successfully",
                    content = @Content(schema = @Schema(implementation = LaptopEntity.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @PostMapping
    public LaptopEntity newLaptop(@RequestBody LaptopEntity newLaptop) {
        return laptopRepository.save(newLaptop);
    }

    @Operation(summary = "Update or Replace a laptop")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Laptop updated successfully",
                    content = @Content(schema = @Schema(implementation = LaptopEntity.class))),
            @ApiResponse(responseCode = "201", description = "Laptop created successfully",
                    content = @Content(schema = @Schema(implementation = LaptopEntity.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public LaptopEntity replaceLaptop(@RequestBody LaptopEntity newLaptop, @PathVariable Long id) {
        return laptopRepository.findById(id)
                .map(laptop -> {
                    laptop.setStorageSize(newLaptop.getStorageSize());
                    laptop.setSerialNumber(newLaptop.getSerialNumber());
                    laptop.setQuantity(newLaptop.getQuantity());
                    laptop.setPrice(newLaptop.getPrice());

                    return laptopRepository.save(laptop);
                })
                .orElseGet(() -> {
                    newLaptop.setId(id);
                    return laptopRepository.save(newLaptop);
                });
    }

    @Operation(summary = "Delete a laptop")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Laptop deleted successfully",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Laptop not found",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public void deleteLaptop(@PathVariable Long id) {
        laptopRepository.deleteById(id);
    }
}