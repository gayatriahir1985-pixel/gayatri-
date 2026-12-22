package com.example.data.catalog

import androidx.compose.ui.graphics.Color
import com.example.data.model.ChapterMeta
import com.example.data.model.NcertBook
import com.example.data.model.YouTubeLessonItem

object OtherClassesCatalog {

    val allClasses: List<Int> = listOf(6, 7, 8, 9, 10, 11, 12)

    val booksByClass: Map<Int, List<NcertBook>> = mapOf(
        6 to listOf(
            NcertBook(
                id = "c6_sci",
                classNumber = 6,
                subjectHi = "विज्ञान",
                titleHi = "जिज्ञासा (विज्ञान)",
                subtitleHi = "कक्षा 6 की NCERT विज्ञान पुस्तक",
                coverPrimary = Color(0xFF4B8E8D),
                coverSecondary = Color(0xFF285958),
                coverAccent = Color(0xFFF3C669),
                chapters = listOf(
                    ChapterMeta(
                        id = "c6_sci_1", bookId = "c6_sci", classNumber = 6, subjectHi = "विज्ञान",
                        number = 1, titleHi = "विज्ञान की अद्भुत दुनिया",
                        summaryHi = "कौतूहल से प्रश्न पूछने और आसपास की प्रकृति को खोजने की शुरुआत।",
                        keyTerms = listOf("अवलोकन" to "ध्यानपूर्वक देखना और नोट करना।", "प्रयोग" to "विचार को जांचने की प्रक्रिया।"),
                        keyRuleOrFormula = "प्रश्न → अवलोकन → अनुमान → जांच",
                        keyRuleExplainHi = "वैज्ञानिक खोज हर उस बच्चे से शुरू होती है जो 'क्यों?' पूछता है।",
                        realLifeExampleHi = "बरसात में इंद्रधनुष के सात रंग देखकर उसके कारण की खोज करना।"
                    ),
                    ChapterMeta(
                        id = "c6_sci_2", bookId = "c6_sci", classNumber = 6, subjectHi = "विज्ञान",
                        number = 2, titleHi = "सजीव जगत में विविधता",
                        summaryHi = "पौधों, जंतुओं और उनके आवासों की अद्भुत भिन्नता का परिचय।",
                        keyTerms = listOf("आवास" to "जीव के रहने का प्राकृतिक स्थान।", "अनुकूलन" to "वातावरण के अनुरूप विशेष गुण।"),
                        keyRuleOrFormula = "पर्यावरण + अनुकूलन = जीवित रहना",
                        keyRuleExplainHi = "रेगिस्तान के ऊंट और पहाड़ के याक दोनों अपने-अपने आवास के लिए अनुकूलित हैं।",
                        realLifeExampleHi = "नागफनी की मोटी पत्तियां रेगिस्तान में पानी बचाती हैं।"
                    )
                )
            ),
            NcertBook(
                id = "c6_math",
                classNumber = 6,
                subjectHi = "गणित",
                titleHi = "गणित प्रकाश",
                subtitleHi = "कक्षा 6 की NCERT गणित पुस्तक",
                coverPrimary = Color(0xFF7B6EA8),
                coverSecondary = Color(0xFF4B3E75),
                coverAccent = Color(0xFFF6D98B),
                chapters = listOf(
                    ChapterMeta(
                        id = "c6_math_1", bookId = "c6_math", classNumber = 6, subjectHi = "गणित",
                        number = 1, titleHi = "गणित में पैटर्न",
                        summaryHi = "प्राकृत, सम, विषम, वर्ग और त्रिभुजाकार संख्याओं में छिपे सुंदर पैटर्न।",
                        keyTerms = listOf("वर्ग संख्या" to "1, 4, 9, 16, 25…", "सम संख्या" to "2 से पूरी तरह विभाजित होने वाली संख्याएं।"),
                        keyRuleOrFormula = "1 + 3 + 5 + … (n पद) = n²",
                        keyRuleExplainHi = "लगातार विषम संख्याओं को जोड़ने पर हमेशा एक पूर्ण वर्ग मिलता है।",
                        realLifeExampleHi = "प्रकृति में सूरजमुखी के बीजों और पत्ते की बनावट में पैटर्न दिखते हैं।"
                    )
                )
            )
        ),
        7 to listOf(
            NcertBook(
                id = "c7_sci",
                classNumber = 7,
                subjectHi = "विज्ञान",
                titleHi = "विज्ञान",
                subtitleHi = "कक्षा 7 की NCERT विज्ञान पुस्तक",
                coverPrimary = Color(0xFF4F9D75),
                coverSecondary = Color(0xFF2B6145),
                coverAccent = Color(0xFFF3C669),
                chapters = listOf(
                    ChapterMeta(
                        id = "c7_sci_1", bookId = "c7_sci", classNumber = 7, subjectHi = "विज्ञान",
                        number = 1, titleHi = "पादपों में पोषण",
                        summaryHi = "स्वपोषी और विषमपोषी पोषण तथा प्रकाश संश्लेषण की प्रक्रिया।",
                        keyTerms = listOf("क्लोरोफिल" to "पत्तियों का हरा वर्णक जो सौर ऊर्जा सोखता है।", "रंध्र" to "पत्तियों के सूक्ष्म छिद्र जो गैसों का आदान-प्रदान करते हैं।"),
                        keyRuleOrFormula = "CO₂ + जल + सूर्य प्रकाश → ग्लूकोज़ + O₂",
                        keyRuleExplainHi = "पौधे अपना भोजन स्वयं बनाकर सभी जीवों के लिए ऑक्सीजन भी देते हैं।",
                        realLifeExampleHi = "अमरबेल एक परजीवी पौधा है जो दूसरे पौधों से भोजन लेता है।"
                    )
                )
            ),
            NcertBook(
                id = "c7_sst",
                classNumber = 7,
                subjectHi = "सामाजिक विज्ञान",
                titleHi = "हमारा पर्यावरण",
                subtitleHi = "भूगोल एवं समाज",
                coverPrimary = Color(0xFF56749E),
                coverSecondary = Color(0xFF2E486B),
                coverAccent = Color(0xFFE7A95A),
                chapters = listOf(
                    ChapterMeta(
                        id = "c7_sst_1", bookId = "c7_sst", classNumber = 7, subjectHi = "सामाजिक विज्ञान",
                        number = 1, titleHi = "पर्यावरण के घटक",
                        summaryHi = "स्थलमंडल, जलमंडल, वायुमंडल और जैवमंडल का संतुलित संबंध।",
                        keyTerms = listOf("पारितंत्र" to "सजीव और निर्जीव घटकों की परस्पर निर्भर प्रणाली।", "वायुमंडल" to "पृथ्वी के चारों ओर फैली गैसों की परत।"),
                        keyRuleOrFormula = "प्राकृतिक + मानव निर्मित + मानव = पर्यावरण",
                        keyRuleExplainHi = "प्रकृति के संरक्षण से ही भावी पीढ़ियों का जीवन सुरक्षित रह सकता है।",
                        realLifeExampleHi = "तालाब, वन और घास का मैदान सभी जीवंत पारितंत्र के उदाहरण हैं।"
                    )
                )
            )
        ),
        8 to listOf(
            NcertBook(
                id = "c8_sci",
                classNumber = 8,
                subjectHi = "विज्ञान",
                titleHi = "विज्ञान",
                subtitleHi = "कक्षा 8 की NCERT विज्ञान पुस्तक",
                coverPrimary = Color(0xFF3E8E7E),
                coverSecondary = Color(0xFF215A4F),
                coverAccent = Color(0xFFF3C669),
                chapters = listOf(
                    ChapterMeta(
                        id = "c8_sci_1", bookId = "c8_sci", classNumber = 8, subjectHi = "विज्ञान",
                        number = 1, titleHi = "फसल उत्पादन एवं प्रबंध",
                        summaryHi = "मिट्टी की तैयारी, बुवाई, सिंचाई, खाद, खरपतवार नियंत्रण और भंडारण।",
                        keyTerms = listOf("ड्रिप सिंचाई" to "बूंद-बूंद पानी सीधे जड़ों तक पहुंचाने की तकनीक।", "खाद व उर्वरक" to "मिट्टी के पोषक तत्व बढ़ाने वाले पदार्थ।"),
                        keyRuleOrFormula = "तैयारी → बुवाई → सिंचाई → सुरक्षा → कटाई → भंडारण",
                        keyRuleExplainHi = "वैज्ञानिक कृषि पद्धतियों से पानी की बचत और अधिक उत्पादन संभव है।",
                        realLifeExampleHi = "भंडारण से पहले अनाज सुखाने से कीड़े और फफूंद नहीं लगते।"
                    )
                )
            ),
            NcertBook(
                id = "c8_math",
                classNumber = 8,
                subjectHi = "गणित",
                titleHi = "गणित",
                subtitleHi = "कक्षा 8 की NCERT गणित पुस्तक",
                coverPrimary = Color(0xFF8E63A6),
                coverSecondary = Color(0xFF533466),
                coverAccent = Color(0xFFF6D98B),
                chapters = listOf(
                    ChapterMeta(
                        id = "c8_math_1", bookId = "c8_math", classNumber = 8, subjectHi = "गणित",
                        number = 1, titleHi = "परिमेय संख्याएं",
                        summaryHi = "परिमेय संख्याओं पर संवृत, क्रमविनिमेय और साहचर्य गुणधर्म।",
                        keyTerms = listOf("योज्य तत्समक" to "0 किसी संख्या में जोड़ने पर मान नहीं बदलता।", "गुणात्मक प्रतिलोम" to "a/b का व्युत्क्रम b/a होता है।"),
                        keyRuleOrFormula = "a × (b + c) = a×b + a×c",
                        keyRuleExplainHi = "वितरण गुणधर्म बड़ी गणनाओं को सरल और तेज बनाता है।",
                        realLifeExampleHi = "बैंकिंग ब्याज और शेयर अनुपात में परिमेय संख्याओं का निरंतर उपयोग होता है।"
                    )
                )
            )
        ),
        9 to Class9Catalog.allBooks,
        10 to listOf(
            NcertBook(
                id = "c10_sci",
                classNumber = 10,
                subjectHi = "विज्ञान",
                titleHi = "विज्ञान (बोर्ड)",
                subtitleHi = "कक्षा 10 की NCERT विज्ञान पुस्तक",
                coverPrimary = Color(0xFF2F6D80),
                coverSecondary = Color(0xFF1A4352),
                coverAccent = Color(0xFFF2C95A),
                chapters = listOf(
                    ChapterMeta(
                        id = "c10_sci_1", bookId = "c10_sci", classNumber = 10, subjectHi = "विज्ञान",
                        number = 1, titleHi = "रासायनिक अभिक्रियाएं एवं समीकरण",
                        summaryHi = "संतुलित समीकरण, संयोजन, वियोजन, विस्थापन और रेडॉक्स अभिक्रियाएं।",
                        keyTerms = listOf("उपचयन (Oxidation)" to "ऑक्सीजन का जुड़ना या हाइड्रोजन का हटना।", "संक्षारण" to "लोहे पर जंग लगने जैसी धीमी रासायनिक क्रिया।"),
                        keyRuleOrFormula = "2Mg + O₂ → 2MgO",
                        keyRuleExplainHi = "रासायनिक समीकरण को संतुलित करना द्रव्यमान संरक्षण के नियम का पालन है।",
                        realLifeExampleHi = "चिप्स के पैकेट में नाइट्रोजन गैस भरना विकृतगंधिता को रोकता है।"
                    ),
                    ChapterMeta(
                        id = "c10_sci_2", bookId = "c10_sci", classNumber = 10, subjectHi = "विज्ञान",
                        number = 2, titleHi = "अम्ल, क्षारक एवं लवण",
                        summaryHi = "pH स्केल, सूचक, उदासीनीकरण और दैनिक जीवन में उपयोगी रसायन।",
                        keyTerms = listOf("pH स्केल" to "0 से 14 का पैमाना; 7 उदासीन, <7 अम्लीय, >7 क्षारीय।", "विरंजक चूर्ण" to "जल कीटाणुनाशन में उपयोगी CaOCl₂।"),
                        keyRuleOrFormula = "अम्ल + क्षारक → लवण + जल",
                        keyRuleExplainHi = "उदासीनीकरण अभिक्रिया से पेट की अम्लता और मिट्टी के pH को संतुलित किया जाता है।",
                        realLifeExampleHi = "चींटी के डंक में फॉर्मिक अम्ल होता है जिसे बेकिंग सोडा से शांत करते हैं।"
                    )
                )
            ),
            NcertBook(
                id = "c10_math",
                classNumber = 10,
                subjectHi = "गणित",
                titleHi = "गणित (बोर्ड)",
                subtitleHi = "कक्षा 10 की NCERT गणित पुस्तक",
                coverPrimary = Color(0xFF8C5368),
                coverSecondary = Color(0xFF562C3C),
                coverAccent = Color(0xFFF6D98B),
                chapters = listOf(
                    ChapterMeta(
                        id = "c10_math_1", bookId = "c10_math", classNumber = 10, subjectHi = "गणित",
                        number = 1, titleHi = "त्रिकोणमिति का परिचय",
                        summaryHi = "समकोण त्रिभुज के त्रिकोणमितीय अनुपात और मुख्य सर्वसमिकाएं।",
                        keyTerms = listOf("sin θ" to "लम्ब / कर्ण", "cos θ" to "आधार / कर्ण", "tan θ" to "लम्ब / आधार"),
                        keyRuleOrFormula = "sin²θ + cos²θ = 1",
                        keyRuleExplainHi = "यह सर्वसमिका ऊँचाई, दूरी और खगोल विज्ञान की गणनाओं की नींव है।",
                        realLifeExampleHi = "ऊंचे पर्वत या भवन की छाया के कोण से उसकी ऊँचाई मापी जाती है।"
                    )
                )
            )
        ),
        11 to listOf(
            NcertBook(
                id = "c11_phy",
                classNumber = 11,
                subjectHi = "भौतिक विज्ञान",
                titleHi = "भौतिकी भाग-1",
                subtitleHi = "JEE / NEET आधार पाठ्यपुस्तक",
                coverPrimary = Color(0xFF3A5A8C),
                coverSecondary = Color(0xFF1F3456),
                coverAccent = Color(0xFF7CD4E2),
                chapters = listOf(
                    ChapterMeta(
                        id = "c11_phy_1", bookId = "c11_phy", classNumber = 11, subjectHi = "भौतिक विज्ञान",
                        number = 1, titleHi = "मात्रक एवं मापन",
                        summaryHi = "मूल व व्युत्पन्न मात्रक, सार्थक अंक और विमीय विश्लेषण।",
                        keyTerms = listOf("विमीय सूत्र" to "[M^a L^b T^c] द्वारा भौतिक राशि की प्रकृति।", "सार्थक अंक" to "मापन में विश्वसनीय अंकों की संख्या।"),
                        keyRuleOrFormula = "मूल SI राशियां = 7",
                        keyRuleExplainHi = "विमीय विश्लेषण से किसी भौतिक समीकरण की शुद्धता जांची जाती है।",
                        realLifeExampleHi = "वर्नियर कैलिपर्स और स्क्रू गेज से मिलीमीटर से भी छोटा मापन लिया जाता है।"
                    )
                )
            )
        ),
        12 to listOf(
            NcertBook(
                id = "c12_chem",
                classNumber = 12,
                subjectHi = "रसायन विज्ञान",
                titleHi = "रसायन भाग-1",
                subtitleHi = "कक्षा 12 व प्रतियोगी परीक्षा",
                coverPrimary = Color(0xFF477867),
                coverSecondary = Color(0xFF26473B),
                coverAccent = Color(0xFFF3C669),
                chapters = listOf(
                    ChapterMeta(
                        id = "c12_chem_1", bookId = "c12_chem", classNumber = 12, subjectHi = "रसायन विज्ञान",
                        number = 1, titleHi = "विलयन (Solutions)",
                        summaryHi = "मोलरता, मोललता, राउल्ट का नियम और अणुसंख्य गुणधर्म।",
                        keyTerms = listOf("मोलरता (M)" to "प्रति लीटर विलयन में घुले विलेय के मोल।", "परासरण दाब" to "अर्धपारगम्य झिल्ली पर लगने वाला न्यूनतम दाब।"),
                        keyRuleOrFormula = "π = C × R × T",
                        keyRuleExplainHi = "अणुसंख्य गुणधर्म विलेय की प्रकृति नहीं बल्कि केवल उसके कणों की संख्या पर निर्भर करते हैं।",
                        realLifeExampleHi = "बर्फीले रास्तों पर नमक छिड़ककर हिमांक घटाया जाता है ताकि बर्फ पिघले।"
                    )
                )
            )
        )
    )

    val allBooksFlat: List<NcertBook> = booksByClass.values.flatten()

    fun findBook(bookId: String): NcertBook =
        allBooksFlat.firstOrNull { it.id == bookId } ?: Class9Catalog.scienceBook

    fun findChapter(chapterId: String): ChapterMeta =
        allBooksFlat.flatMap { it.chapters }.firstOrNull { it.id == chapterId }
            ?: Class9Catalog.scienceBook.chapters.first()

    val youtubeLessons: List<YouTubeLessonItem> = listOf(
        YouTubeLessonItem(
            id = "yt_1", subjectHi = "विज्ञान", channelHi = "NCERT हिंदी गुरु",
            titleHi = "अन्वेषण: माध्यमिक विज्ञान की दुनिया — संपूर्ण व्याख्या",
            classLabelHi = "कक्षा 9 • अध्याय 1", durationLabel = "05:06",
            linkedBookId = "c9_science", linkedChapterId = "c9_sci_1",
            accentColor = Color(0xFF4CA3A8)
        ),
        YouTubeLessonItem(
            id = "yt_2", subjectHi = "विज्ञान", channelHi = "जीव विज्ञान सरल",
            titleHi = "कोशिका की संरचना और माइटोकॉन्ड्रिया के कार्य",
            classLabelHi = "कक्षा 9 • अध्याय 2", durationLabel = "06:15",
            linkedBookId = "c9_science", linkedChapterId = "c9_sci_2",
            accentColor = Color(0xFF4F9D75)
        ),
        YouTubeLessonItem(
            id = "yt_3", subjectHi = "गणित", channelHi = "गणित मित्र हिंदी",
            titleHi = "संख्या पद्धति: परिमेय व अपरिमेय संख्याएं ट्रिक",
            classLabelHi = "कक्षा 9 • अध्याय 1", durationLabel = "07:20",
            linkedBookId = "c9_math", linkedChapterId = "c9_math_1",
            accentColor = Color(0xFF7B5EA7)
        ),
        YouTubeLessonItem(
            id = "yt_4", subjectHi = "भौतिक विज्ञान", channelHi = "JEE हिंदी पाठशाला",
            titleHi = "गति के समीकरण: ग्राफ और संख्यात्मक प्रश्न",
            classLabelHi = "कक्षा 9 • अध्याय 4", durationLabel = "08:40",
            linkedBookId = "c9_science", linkedChapterId = "c9_sci_4",
            accentColor = Color(0xFF3A5A8C)
        ),
        YouTubeLessonItem(
            id = "yt_5", subjectHi = "रसायन विज्ञान", channelHi = "रसायन संसार",
            titleHi = "रासायनिक समीकरण संतुलित करने की सबसे आसान विधि",
            classLabelHi = "कक्षा 10 • अध्याय 1", durationLabel = "06:50",
            linkedBookId = "c10_sci", linkedChapterId = "c10_sci_1",
            accentColor = Color(0xFF2F6D80)
        ),
        YouTubeLessonItem(
            id = "yt_6", subjectHi = "सामाजिक विज्ञान", channelHi = "इतिहास धारा",
            titleHi = "फ्रांसीसी क्रांति के कारण और परिणाम",
            classLabelHi = "कक्षा 9 • अध्याय 1", durationLabel = "09:10",
            linkedBookId = "c9_sst", linkedChapterId = "c9_sst_1",
            accentColor = Color(0xFF476996)
        )
    )
}
