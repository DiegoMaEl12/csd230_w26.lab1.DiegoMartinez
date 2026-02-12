package csd230.lab1.controllers;

import csd230.lab1.entities.PhoneEntity;
import csd230.lab1.repositories.PhoneEntityRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Phone REST API", description = "JSON API for managing phones")
@RestController
@RequestMapping("/api/rest/phones")
@CrossOrigin(origins = "*")
public class PhoneRestController {
    private final PhoneEntityRepository phoneRepository;

    public PhoneRestController(PhoneEntityRepository phoneRepository) {
        this.phoneRepository = phoneRepository;
    }

    @Operation(summary = "Get all phones as JSON")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of phones",
                    content = @Content(schema = @Schema(implementation = PhoneEntity.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @GetMapping
    public List<PhoneEntity> all() {
        return phoneRepository.findAll();
    }

    @Operation(summary = "Get a single phone by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Phone found",
                    content = @Content(schema = @Schema(implementation = PhoneEntity.class))),
            @ApiResponse(responseCode = "404", description = "Phone not found",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @GetMapping("/{id}")
    public PhoneEntity getPhone(@PathVariable Long id) {
        return phoneRepository.findById(id)
                .orElseThrow(() -> new PhoneNotFoundException(id));
    }

    @Operation(summary = "Create a new phone")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Phone created successfully",
                    content = @Content(schema = @Schema(implementation = PhoneEntity.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @PostMapping
    public PhoneEntity newPhone(@RequestBody PhoneEntity newPhone) {
        return phoneRepository.save(newPhone);
    }

    @Operation(summary = "Update or Replace a phone")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Phone updated successfully",
                    content = @Content(schema = @Schema(implementation = PhoneEntity.class))),
            @ApiResponse(responseCode = "201", description = "Phone created successfully",
                    content = @Content(schema = @Schema(implementation = PhoneEntity.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @PutMapping("/{id}")
    public PhoneEntity replacePhone(@RequestBody PhoneEntity newPhone, @PathVariable Long id) {
        return phoneRepository.findById(id)
                .map(phone -> {
                    phone.setCarrier(newPhone.getCarrier());
                    phone.setSerialNumber(newPhone.getSerialNumber());
                    phone.setQuantity(newPhone.getQuantity());
                    phone.setPrice(newPhone.getPrice());

                    return phoneRepository.save(phone);
                })
                .orElseGet(() -> {
                    newPhone.setId(id);
                    return phoneRepository.save(newPhone);
                });
    }

    @Operation(summary = "Delete a phone")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Phone deleted successfully",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Phone not found",
                    content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content)
    })
    @DeleteMapping("/{id}")
    public void deletePhone(@PathVariable Long id) {
        phoneRepository.deleteById(id);
    }
}