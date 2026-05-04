package gbcorp.c242.globalsurge.hub.data.repository

import gbcorp.c242.globalsurge.hub.R
import gbcorp.c242.globalsurge.hub.data.model.PortfolioModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GLSRPortfolioRepository {
    private val cases = listOf(
        PortfolioModel(
            id = 1,
            title = "Digital Transformation for Retail Leader",
            companyName = "Global Retail Corp",
            description = "Transformation of legacy operations into a cloud-based omnichannel system.",
            fullText = "Detailed description of the digital transformation project. We implemented a new ERP system integrated with a customer data platform, enabling real-time inventory tracking and personalized marketing across all channels. The transition involved training for over 500 employees and total restructuring of the supply chain management processes.",
            keyIndicators = listOf(
                "Efficiency Increase" to "40%",
                "Cost Reduction" to "25%",
                "Revenue Growth" to "15%"
            ),
            imageRes = R.drawable.portfolio_1,
        ),
        PortfolioModel(
            id = 2,
            title = "Operational Excellence in Manufacturing",
            companyName = "InterIndus Ltd",
            description = "Lean manufacturing implementation to reduce waste and improve throughput.",
            fullText = "We applied lean methodologies to the production floor of a major automotive parts manufacturer. This included Six Sigma training, automated quality control integration, and reorganized floor layouts. The goal was to eliminate non-value-added activities and create a culture of continuous improvement.",
            keyIndicators = listOf(
                "Production Speed" to "+30%",
                "Defect Rate" to "-50%",
                "ROI" to "200%"
            ),
            imageRes = R.drawable.portfolio_2,
        ),
        PortfolioModel(
            id = 3,
            title = "Strategic Roadmap for Fintech Scale-up",
            companyName = "PayMove Innovations",
            description = "Defining market entry strategy and scaling the organizational structure.",
            fullText = "A strategy project to guide a rapidly growing fintech company into the European market. We conducted extensive market analysis, defined the competitive positioning, and developed a hiring roadmap for local leadership. The project also included regulatory compliance assessment and partner ecosystem mapping.",
            keyIndicators = listOf(
                "Market Entry Time" to "-4 months",
                "User Base" to "2x",
                "New Markets" to "3"
            ),
            imageRes = R.drawable.portfolio_3,
        ),
        PortfolioModel(
            id = 4,
            title = "Organizational Redesign for Global Charity",
            companyName = "EarthCare Alliance",
            description = "Restructuring a non-profit organization for faster response and impact.",
            fullText = "Our team redesigned the organizational structure of a global environmental charity to enable decentralized decision-making. By creating project-based agile cells, we reduced bureaucracy and allowed field teams to respond to crises more effectively. We also integrated new digital donation systems for transparency.",
            keyIndicators = listOf(
                "Response Time" to "-60%",
                "Fundraising Growth" to "20%",
                "Impact Scope" to "+45%"
            ),
            imageRes = R.drawable.portfolio_4,
        )
    )

    fun observeAll(): Flow<List<PortfolioModel>> = flowOf(cases)

    fun getById(id: Int): PortfolioModel? = cases.find { it.id == id }
}
