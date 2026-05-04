package gbcorp.c242.globalsurge.hub.data.repository

import gbcorp.c242.globalsurge.hub.data.model.PortfolioModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GLSRPortfolioRepository {
    private val cases = listOf(
        PortfolioModel(
            id = 1,
            title = "AI-Powered Supply Chain Overhaul",
            companyName = "Nexvera Logistics Group",
            description = "End-to-end reinvention of a global logistics network using predictive AI and real-time data orchestration.",
            fullText = "Nexvera Logistics Group faced mounting pressure from rising fuel costs, unpredictable demand surges, and increasingly fragmented supplier relationships. We embedded a cross-functional team of strategy advisors and data scientists directly within their operations leadership. Together we designed a machine-learning demand forecasting engine, re-architected the supplier tiering model, and introduced dynamic routing algorithms. Implementation spanned fourteen months across six regional hubs. Beyond the technology, we redesigned governance structures and trained over 300 operational staff. The transformation positioned Nexvera as a benchmark for intelligent logistics in its sector.",
            keyIndicators = listOf(
                "Delivery Accuracy" to "98.4%",
                "Cost per Unit" to "-31%",
                "Inventory Waste" to "-44%"
            ),
            imageUrl = "https://images.unsplash.com/photo-1566576912321-d58ddd7a6088?w=800"
        ),
        PortfolioModel(
            id = 2,
            title = "Revenue Turnaround for Mid-Market Retailer",
            companyName = "Harwick & Sons PLC",
            description = "Rapid commercial reset and pricing strategy overhaul to restore profitability in a declining UK retail environment.",
            fullText = "Harwick & Sons had experienced three consecutive years of declining margins driven by outdated category management, a fragmented pricing architecture, and over-reliance on promotional discounting. Our team conducted a deep commercial diagnostic, uncovering £18M in recoverable margin through smarter pricing, range rationalisation, and supplier renegotiation. We introduced a customer cohort model that enabled targeted promotions with measurable ROI. A new commercial operations rhythm — weekly trading reviews, rolling four-week forecasts, and a real-time gross margin dashboard — was embedded within ninety days. Within eighteen months, EBITDA had grown by 22%.",
            keyIndicators = listOf(
                "EBITDA Growth" to "+22%",
                "Margin Recovery" to "£18M",
                "Promo ROI" to "+3.1x"
            ),
            imageUrl = "https://images.unsplash.com/photo-1441986300917-64674bd600d8?w=800"
        ),
        PortfolioModel(
            id = 3,
            title = "Regulatory Compliance at Scale",
            companyName = "Cardex Financial Services",
            description = "Designing and implementing a firm-wide compliance architecture ahead of FCA Consumer Duty obligations.",
            fullText = "With the FCA's Consumer Duty regulation approaching, Cardex Financial Services faced an enormous compliance transformation spanning its product, risk, and customer service divisions. We led a firm-wide readiness assessment, identifying 47 distinct gaps across product design, vulnerable customer identification, and outcome monitoring. Our advisory team designed the target compliance architecture, wrote the core policy suite, and built a Consumer Duty outcomes dashboard integrated into the firm's existing risk reporting infrastructure. Training programmes were deployed across 1,200 employees in eight weeks. Cardex became one of the first mid-tier firms to receive regulatory confirmation of compliance readiness.",
            keyIndicators = listOf(
                "Gaps Resolved" to "47 / 47",
                "Staff Trained" to "1,200+",
                "Time to Readiness" to "16 weeks"
            ),
            imageUrl = "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?w=800"
        ),
        PortfolioModel(
            id = 4,
            title = "International Expansion into Southeast Asia",
            companyName = "Lumenera Technologies",
            description = "Designing a staged market entry strategy for a B2B SaaS company targeting Singapore, Malaysia, and Indonesia.",
            fullText = "Lumenera Technologies had strong traction in Europe but faced limited knowledge of Southeast Asian enterprise buying behaviour, regulatory nuances, and partner ecosystems. We conducted primary research across 80 enterprise prospects in three markets, benchmarked six regional competitors, and mapped the partner landscape. Based on our findings, we recommended a Singapore-first model with a hub-and-spoke expansion into Malaysia and Indonesia in years two and three. We also designed a localisation framework covering pricing, contract structure, and customer success delivery. Within twelve months of launch, Lumenera had secured 14 enterprise clients and exceeded Year 1 ARR targets by 35%.",
            keyIndicators = listOf(
                "Year 1 ARR" to "+35% vs target",
                "Enterprise Clients" to "14",
                "Markets Entered" to "3"
            ),
            imageUrl = "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?w=800"
        )
    )

    fun observeAll(): Flow<List<PortfolioModel>> = flowOf(cases)

    fun getById(id: Int): PortfolioModel? = cases.find { it.id == id }
}
