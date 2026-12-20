package soia.flower.domain.service.studio

import org.springframework.stereotype.Service
import soia.flower.domain.service.application.values.*
import soia.flower.domain.service.studio.values.ApplicationCreation
import soia.flower.infra.database.dolphin.application.enums.ImagePullPolicy
import soia.flower.infra.database.dolphin.application.enums.ProtocolType
import soia.flower.infra.database.dolphin.application.enums.ServiceType

@Service
class ApplicationArgumentServiceImpl : ApplicationArgumentService {

    override fun makeDefaultCreation(
        name: String,
        namespace: String,
        comment: String,
        version: String,
        replicaCount: Int,
        internalPort: Short,
        externalPort: Short,
        projectName: String,
        projectOwner: String,
        projectBranch: String,
        dockerfilePath: String,
        entrypoints: List<String>,
        args: List<String>,
    ): ApplicationCreation {
        val nameParts = name.split("-")
        val component: String = if (nameParts.size > 1) nameParts.last() else ""
        val instance = "$name-production"
        val image = "oimd/$name"

        val labels: List<LabelSave> = listOf(
            LabelSave.ofDeployment(field = "app.kubernetes.io/name", value = name),
            LabelSave.ofDeployment(field = "app.kubernetes.io/version", value = version),
            LabelSave.ofDeployment(field = "app.kubernetes.io/instance", value = instance),
            LabelSave.ofDeployment(field = "app.kubernetes.io/component", value = component),
            LabelSave.ofSelector(field = "app.kubernetes.io/name", value = name),
            LabelSave.ofSelector(field = "app.kubernetes.io/instance", value = instance),
            LabelSave.ofSelector(field = "app.kubernetes.io/component", value = component),
            LabelSave.ofTemplate(field = "app.kubernetes.io/name", value = name),
            LabelSave.ofTemplate(field = "app.kubernetes.io/version", value = version),
            LabelSave.ofTemplate(field = "app.kubernetes.io/instance", value = instance),
            LabelSave.ofTemplate(field = "app.kubernetes.io/component", value = component),
            LabelSave.ofService(field = "app.kubernetes.io/name", value = name),
            LabelSave.ofService(field = "app.kubernetes.io/instance", value = instance),
            LabelSave.ofService(field = "app.kubernetes.io/component", value = component),
        )

        val deployment = DeploymentSave(
            replicas = replicaCount,
            terminationGracePeriodSeconds = 60
        )
        val containers = listOf(
            ContainerSave(
                name = name,
                image = image,
                imagePullPolicy = ImagePullPolicy.IF_NOT_PRESENT,
                entrypoints = entrypoints,
                args = args,
                resourceMap = mapOf(),
                probeMap = mapOf(),
                etcMap = mapOf()
            )
        )
        val services = listOf(
            ServiceSave(
                name = name,
                serviceType = ServiceType.LOAD_BALANCER,
                protocolType = ProtocolType.TCP,
                port = internalPort,
                targetPort = externalPort,
                nodePort = null
            )
        )
        val project = ProjectSave(
            name = projectName,
            owner = projectOwner,
            branch = projectBranch,
            dockerfilePath = dockerfilePath
        )

        return ApplicationCreation(
            name = name,
            namespace = namespace,
            comment = comment,
            version = version,
            labels = labels,
            deployment = deployment,
            containers = containers,
            volumes = emptyList(),
            volumeMounts = emptyList(),
            services = services,
            environments = emptyList(),
            project = project
        )
    }

}