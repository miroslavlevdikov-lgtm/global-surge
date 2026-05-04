package gbcorp.c242.globalsurge.hub.data.repository

import gbcorp.c242.globalsurge.hub.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GLSRServiceRepository {
    val services = listOf(
        ServiceModel(
            id = 1,
            name = "Growth Strategy",
            description = "We design and execute comprehensive growth strategies that identify untapped market opportunities and build durable competitive moats. Our advisors map your capabilities against market realities, define precise strategic objectives, and craft a phased roadmap with measurable milestones. The outcome is a coherent plan that aligns leadership ambition with operational capability and drives sustained top-line expansion.",
            price = 3500.0,
            imageUrl = "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=800"
        ),
        ServiceModel(
            id = 2,
            name = "Performance Transformation",
            description = "Unlock the full potential of your organisation through rigorous process redesign and cost optimisation. We assess every operational layer — from procurement to delivery — to eliminate inefficiencies and redirect resources toward high-value activities. Our performance transformation engagements deliver lean, scalable operating models that improve margins without compromising quality or agility.",
            price = 2900.0,
            imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=800"
        ),
        ServiceModel(
            id = 3,
            name = "Executive Leadership Advisory",
            description = "Equip your leadership team with the frameworks, mindsets, and capabilities needed to navigate complexity and drive transformation. Our advisory combines individual coaching, team alignment workshops, and culture diagnostics to build a high-performing leadership ecosystem. We work alongside executives to foster decisive leadership, cross-functional collaboration, and a culture of accountability.",
            price = 2600.0,
            imageUrl = "https://images.unsplash.com/photo-1522202176988-66273c2fd55f?w=800"
        ),
        ServiceModel(
            id = 4,
            name = "Market Entry & Expansion",
            description = "Enter new geographies and verticals with confidence through our structured market entry framework. We conduct deep market intelligence, competitive landscape analysis, and regulatory due diligence to identify the most viable pathways. Our team designs tailored go-to-market strategies — from partner ecosystem mapping to channel development — that accelerate time to revenue and reduce expansion risk.",
            price = 3800.0,
            imageUrl = "https://images.unsplash.com/photo-1486406146926-c627a92ad1ab?w=800"
        ),
        ServiceModel(
            id = 5,
            name = "Digital & AI Enablement",
            description = "Harness the power of digital technologies and artificial intelligence to reinvent how your organisation creates and delivers value. We assess your current technology landscape, define a future-state digital architecture, and prioritise investments that deliver measurable ROI. Our advisors bridge strategy and execution — partnering with your teams to embed AI-driven capabilities that automate decisions and enhance customer outcomes.",
            price = 4200.0,
            imageUrl = "https://images.unsplash.com/photo-1518770660439-4636190af475?w=800"
        ),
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
