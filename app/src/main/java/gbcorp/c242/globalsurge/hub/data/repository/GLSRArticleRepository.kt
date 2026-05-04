package gbcorp.c242.globalsurge.hub.data.repository

import gbcorp.c242.globalsurge.hub.data.model.ArticleModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GLSRArticleRepository {
    private val articles = listOf(
        ArticleModel(
            id = 1,
            title = "Why Purpose-Led Strategy Outperforms in Turbulent Markets",
            description = """Businesses with a clearly articulated purpose consistently outperform their peers during periods of economic disruption. This is not coincidence — it is the result of coherent decision-making, aligned stakeholders, and a workforce that understands what it is working toward. Purpose-led strategy provides an anchor when market signals become contradictory and leadership teams face pressure to pivot indiscriminately.

The most resilient organisations treat purpose not as a marketing statement but as an operational compass. Every major resource allocation decision — whether to enter a new market, invest in technology, or restructure a business unit — is evaluated against the strategic purpose. This discipline reduces the cognitive load on leadership teams and prevents the kind of strategic drift that afflicts organisations reacting to short-term pressures.

Stakeholder alignment is another critical advantage. Investors, employees, customers, and partners increasingly select the organisations they work with based on perceived clarity and integrity of purpose. A consulting engagement that lacks a clear articulation of where the client is going is fundamentally limited in its impact. Purpose provides the context that makes all tactical decisions meaningful.

Operationalising purpose requires more than a communications campaign. It demands that values are embedded into performance management systems, talent acquisition criteria, product design processes, and client relationship models. Organisations that achieve this integration find that purpose becomes self-reinforcing — attracting talent and clients who deepen the culture, which in turn makes the strategy more defensible.

The commercial case is also increasingly clear. Multiple longitudinal studies now demonstrate that purpose-led firms generate stronger long-run total shareholder returns, lower employee attrition, and higher net promoter scores. For leadership teams facing pressure to justify investment in intangible capabilities, these empirical links provide a compelling business case for purpose as a strategic asset.""",
            readingTime = "~6 min",
            imageUrl = "https://images.unsplash.com/photo-1552664730-d307ca884978?w=800"
        ),
        ArticleModel(
            id = 2,
            title = "The New Anatomy of Competitive Advantage",
            description = """Competitive advantage in the 2020s looks fundamentally different from the frameworks that dominated strategic thinking for the previous four decades. The structural barriers to entry that once protected incumbents — scale, proprietary distribution, brand moats — are eroding faster than most leadership teams appreciate. Understanding what is replacing them is essential for any organisation seeking to sustain above-market performance.

Data asymmetry has emerged as one of the most powerful sources of durable advantage. Organisations that accumulate proprietary, high-quality data sets — and build the analytical capability to extract insight from them — create compounding intelligence advantages that competitors cannot easily replicate. Unlike physical assets, data appreciates in value the more it is used. The strategic implication is that the decisions organisations make today about data governance, platform architecture, and analytical talent will determine competitive positioning for the next decade.

Ecosystem orchestration represents a second category of advantage that is structurally different from traditional competitive moats. Firms that succeed in building and governing partner ecosystems — creating rules, interfaces, and incentives that attract complementary players — gain access to capabilities and distribution at a fraction of the cost of building them internally. Platform businesses have demonstrated this model at scale, but the same logic applies across sectors.

Speed and adaptability have always mattered, but they now function as threshold capabilities rather than differentiators. Organisations that cannot reconfigure their operating models in response to market shifts within months rather than years are structurally disadvantaged. Building this adaptability requires investment in modular organisational design, scenario-based strategic planning, and leadership capabilities that are comfortable operating under uncertainty.

The implication for strategic advisors is significant. Traditional frameworks that focus on industry structure and relative market position must be supplemented with a dynamic view of how advantage is built, maintained, and renewed. The question is no longer simply where to compete, but how the organisation will continually renew its basis for winning.""",
            readingTime = "~7 min",
            imageUrl = "https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=800"
        ),
        ArticleModel(
            id = 3,
            title = "Unlocking Value Through Post-Merger Integration",
            description = """Mergers and acquisitions continue to destroy value at an alarming rate. Research consistently finds that the majority of M&A transactions fail to deliver the financial returns anticipated at announcement. The reasons are well understood — cultural misalignment, integration complexity, talent attrition, and customer disruption — yet organisations continue to underinvest in the post-merger integration capability that determines whether deal logic is realised.

The fundamental error most acquirers make is treating integration as an execution task rather than a strategic priority. Integration decisions — which systems to standardise, which teams to retain, which operating models to adopt — are among the most consequential strategic choices an organisation makes. Delegating them to project management offices without senior executive ownership is a structural flaw that produces predictable failure.

Day-one readiness is the first critical milestone. Organisations that arrive at close without clear governance structures, leadership appointments, and customer-facing communication plans immediately lose momentum. The uncertainty created in the first weeks following a transaction has a disproportionate impact on employee and customer confidence. Speed of clarity — not speed of action — is the most important variable in this phase.

Cultural integration is the most consistently underestimated challenge. The tendency to assume that the acquirer's culture will naturally prevail is both empirically wrong and strategically counterproductive. The most successful integrations begin with a rigorous diagnostic of both cultural profiles and deliberately design the target culture as a synthesis. This requires explicit leadership modelling, rituals, and recognition systems — not aspirational language in an integration deck.

Value capture must be actively managed. Synergy targets identified in the due diligence phase must be converted into operational targets with clear ownership, timelines, and governance. Organisations that allow synergy tracking to become a finance exercise rather than an operational priority consistently leave significant value on the table. Integration management offices with genuine authority and CEO-level sponsorship are a prerequisite for consistent delivery.""",
            readingTime = "~7 min",
            imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=800"
        ),
        ArticleModel(
            id = 4,
            title = "Building Organisations That Learn Faster Than the Market",
            description = """The capacity to learn faster than competitors has become a primary determinant of strategic durability. In sectors characterised by rapid technological change and shifting customer expectations, organisations that institutionalise learning as a core capability consistently outpace those that rely on periodic strategic review cycles. Understanding how to build this capability is one of the most important challenges facing leadership teams today.

Organisational learning is distinct from individual development. While individual capability matters, the critical differentiator is the organisation's ability to capture, distribute, and apply knowledge at scale. Firms that achieve this create feedback loops between frontline observations and strategic decision-making that generate continuous insight. The mechanisms that enable this — structured after-action reviews, cross-functional knowledge networks, and systematic experimentation — are operational disciplines, not cultural attitudes.

Experimentation infrastructure is the most consistently underdeveloped element of organisational learning. Most firms have cultural support for innovation in the abstract but lack the processes, funding mechanisms, and governance structures to run experiments at meaningful velocity. Building this infrastructure requires explicit decisions about where the organisation is willing to accept short-term performance variability in exchange for long-term learning. These are strategic choices, not operational ones.

Leadership behaviours are the most powerful driver of organisational learning culture. Executives who model intellectual curiosity, openly discuss failure without attribution, and reward the surfacing of difficult information create conditions where the organisation's collective intelligence is accessible and actionable. Conversely, leadership cultures that penalise bad news or protect existing mental models systematically suppress learning and accelerate strategic obsolescence.

The payoff from high organisational learning velocity is compounding. As firms accumulate experience and refine their models faster than competitors, the gap in strategic insight widens over time. This creates a self-reinforcing dynamic that becomes increasingly difficult for slower-learning competitors to close. The practical implication is that investment in learning infrastructure today yields returns that multiply over time — making it one of the highest-return strategic investments available.""",
            readingTime = "~6 min",
            imageUrl = "https://images.unsplash.com/photo-1524178232363-1fb2b075b655?w=800"
        )
    )

    fun observeAll(): Flow<List<ArticleModel>> = flowOf(articles)

    fun getById(id: Int): ArticleModel? = articles.find { it.id == id }
}
