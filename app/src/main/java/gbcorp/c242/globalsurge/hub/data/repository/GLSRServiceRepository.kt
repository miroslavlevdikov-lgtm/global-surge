package gbcorp.c242.globalsurge.hub.data.repository

import gbcorp.c242.globalsurge.hub.R
import gbcorp.c242.globalsurge.hub.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GLSRServiceRepository {
    val services = listOf(
        ServiceModel(
            id = 1,
            name = "Strategic Planning",
            description = "Comprehensive strategic analysis and planning to align your business objectives with market opportunities and organizational capabilities. Our consultants evaluate internal resources and external market forces to build sustainable strategies. We also help define measurable milestones to track long-term success.",
            price = 3200.0,
            imageRes = R.drawable.strategic_planning
        ),
        ServiceModel(
            id = 2,
            name = "Operational Excellence",
            description = "Process optimization and operational restructuring to enhance efficiency, reduce costs, and improve overall business performance. We analyze workflows and identify bottlenecks that limit productivity. The result is a streamlined operational model focused on scalability and consistent quality.",
            price = 2800.0,
            imageRes = R.drawable.operational_excellence
        ),
        ServiceModel(
            id = 3,
            name = "Organizational Development",
            description = "Leadership development, team optimization, and cultural transformation to build resilient, high-performing organizations. Our approach focuses on empowering leadership and improving collaboration across departments. We implement practical frameworks that support continuous growth and adaptability.",
            price = 2500.0,
            imageRes = R.drawable.organizational_development
        ),
        ServiceModel(
            id = 4,
            name = "Market Expansion",
            description = "Strategic guidance for entering new markets, developing growth strategies, and establishing competitive advantages. We conduct market research and competitive analysis to identify the most promising opportunities. Our experts also help design entry strategies that minimize risk while maximizing impact.",
            price = 3400.0,
            imageRes = R.drawable.market_expansion
        ),
        ServiceModel(
            id = 5,
            name = "Digital Transformation",
            description = "Technology integration and digital strategy implementation to modernize operations and create new value streams. We assess existing systems and recommend scalable digital solutions tailored to your business. Our team also supports implementation to ensure smooth adoption across the organization.",
            price = 3700.0,
            imageRes = R.drawable.digital_transformation
        ),
        ServiceModel(
            id = 6,
            name = "Risk Management",
            description = "Comprehensive risk assessment and mitigation strategies to protect your business and ensure sustainable growth. We identify financial, operational, and strategic risks that may impact your organization. Based on this analysis, we design proactive frameworks to reduce uncertainty and strengthen resilience.",
            price = 2300.0,
            imageRes = R.drawable.risk_management
        )
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}