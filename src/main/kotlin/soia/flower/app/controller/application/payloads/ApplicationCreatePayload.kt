package soia.flower.app.controller.application.payloads

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class ApplicationCreatePayload(
    @field:Schema(description = "Application name", example = "flower-api")
    @field:NotBlank
    val name: String,

    @field:Schema(description = "Namespace", example = "soia")
    @field:NotBlank
    val namespace: String,

    @field:Schema(description = "Comment for the application", example = "Flower API application")
    val comment: String,

    @field:Schema(description = "Version of the application", example = "1.0.0")
    @field:NotBlank
    val version: String,

    @field:Schema(description = "Number of replicas", example = "1")
    @field:Min(1)
    val replicaCount: Int,

    @field:Schema(description = "Internal port of the container", example = "8080")
    @field:Max(33000)
    val internalPort: Short,

    @field:Schema(description = "External port to expose", example = "80")
    @field:Max(33000)
    val externalPort: Short,

    @field:Schema(description = "Project name", example = "flower")
    @field:NotBlank
    val projectName: String,

    @field:Schema(description = "Project owner (Git)", example = "soia-org")
    @field:NotBlank
    val projectOwner: String,

    @field:Schema(description = "Project branch (Git)", example = "main")
    @field:NotBlank
    val projectBranch: String,

    @field:Schema(description = "Path to the Dockerfile", example = "./Dockerfile")
    @field:NotBlank
    val dockerfilePath: String,

    @field:Schema(description = "Environment variables", example = "[\"java\"]")
    val entrypoints: List<String> = emptyList(),

    @field:Schema(description = "Arguments", example = "[\"-jar\", \"app.jar\"]")
    val args: List<String> = emptyList(),
)