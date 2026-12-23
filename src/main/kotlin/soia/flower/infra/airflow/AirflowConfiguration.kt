package soia.flower.infra.airflow

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.MediaType
import org.springframework.http.client.SimpleClientHttpRequestFactory
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter
import org.springframework.web.client.RestClient
import tools.jackson.databind.DeserializationFeature
import tools.jackson.databind.PropertyNamingStrategies
import tools.jackson.databind.json.JsonMapper

@Configuration
@EnableConfigurationProperties(value = [AirflowProperties::class])
class AirflowConfiguration {

    @Bean
    fun airflowRestClient(airflowProperties: AirflowProperties): RestClient {
        val snakeCaseMapper = JsonMapper.builder()
            .propertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .build()
        val requestFactory = SimpleClientHttpRequestFactory().apply {
            setConnectTimeout(3000)
            setReadTimeout(10000)
        }

        return RestClient.builder()
            .requestFactory(requestFactory)
            .baseUrl(airflowProperties.url)
            .defaultHeader("Accept", MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
            .configureMessageConverters { converters ->
                converters.registerDefaults()
                converters.withJsonConverter(JacksonJsonHttpMessageConverter(snakeCaseMapper))
            }
            .build()
    }
}
