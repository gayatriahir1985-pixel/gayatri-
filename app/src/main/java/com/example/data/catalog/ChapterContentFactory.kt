package com.example.data.catalog

import com.example.data.model.ChapterFullContent
import com.example.data.model.ChapterMeta
import com.example.data.model.FlashcardItem
import com.example.data.model.MindMapNode
import com.example.data.model.NoteSlide
import com.example.data.model.QuizQuestionItem
import com.example.data.model.VideoScene
import com.example.ui.theme.BranchAmber
import com.example.ui.theme.BranchBlue
import com.example.ui.theme.BranchLavender
import com.example.ui.theme.BranchPeach
import com.example.ui.theme.BranchRose
import com.example.ui.theme.BranchSage
import com.example.ui.theme.BranchTeal
import com.example.ui.theme.NotesCyan
import com.example.ui.theme.NotesTeal
import com.example.ui.theme.QuizGold

object ChapterContentFactory {

    fun build(chapter: ChapterMeta): ChapterFullContent {
        return if (chapter.id == "c9_sci_1") {
            buildClass9ScienceChapter1(chapter)
        } else {
            buildGenericChapterContent(chapter)
        }
    }

    private fun buildClass9ScienceChapter1(chapter: ChapterMeta): ChapterFullContent {
        val videoScenes = listOf(
            VideoScene(
                titleHi = "क्रिकेट शॉट और वैज्ञानिक सोच",
                subtitleHi = "दृश्य 1 • वास्तविक दुनिया की जटिलता",
                visualTag = "अवलोकन",
                bulletsHi = listOf(
                    "जब बल्ला गेंद को छक्के के लिए मारता है तो सैकड़ों कारक काम करते हैं।",
                    "हवा का घर्षण, घास की लंबाई, गेंद का घिसाव और बल्ले का कोण।",
                    "विज्ञान इन सब में से केवल मुख्य 'संकेत' (Signal) चुनता है।"
                ),
                narrationHi = "कल्पना कीजिए कि जब एक क्रिकेट बल्ला गेंद को छक्के के लिए मारता है, तो कितने भौतिक बल एक साथ काम करते हैं। विज्ञान इस जटिलता से घबराता नहीं, बल्कि सरल मॉडल बनाकर सटीक उत्तर खोजता है।",
                accentHex = NotesCyan
            ),
            VideoScene(
                titleHi = "वैज्ञानिक मॉडलिंग: शोर हटाएं",
                subtitleHi = "दृश्य 2 • संज्ञानात्मक उपकरण 1",
                visualTag = "मॉडलिंग",
                bulletsHi = listOf(
                    "गैर-जरूरी विवरण (Noise): गेंद का रंग, खरोंच और हल्की हवा।",
                    "मुख्य कारक (Signal): गेंद का द्रव्यमान, प्रारंभिक वेग और दिशा।",
                    "सही मॉडल से हम सितारों का रंग और ग्रहों की गति भी समझ लेते हैं।"
                ),
                narrationHi = "मॉडलिंग की कला में हम गैर-जरूरी जानकारी को अलग करके केवल द्रव्यमान, गति और बल जैसे मुख्य कारकों को रखते हैं। इसी से वैज्ञानिक नियम जन्म लेते हैं।",
                accentHex = NotesTeal
            ),
            VideoScene(
                titleHi = "अनुवाद इंजन और SI मात्रक",
                subtitleHi = "दृश्य 3 • संज्ञानात्मक उपकरण 2",
                visualTag = "समीकरण",
                bulletsHi = listOf(
                    "सामान्य भाषा: 'गाड़ी बहुत तेज चल रही है।' → विज्ञान: v = d / t",
                    "SI मात्रक सभी देशों में एक समान मापन सुनिश्चित करते हैं।",
                    "इकाई परिवर्तन में गलती से विमान ईंधन कम पड़ने जैसी आपदाएं हो सकती हैं।"
                ),
                narrationHi = "गणित विज्ञान की भाषा है। जब हम कहते हैं कि वेग बराबर दूरी बटा समय, तो दुनिया का हर वैज्ञानिक इसे एक ही अर्थ में समझता है। इसलिए SI मात्रकों का पालन बेहद जरूरी है।",
                accentHex = QuizGold
            ),
            VideoScene(
                titleHi = "पूर्वानुमान और सुधार चक्र",
                subtitleHi = "दृश्य 4 • संज्ञानात्मक उपकरण 3",
                visualTag = "निष्कर्ष",
                bulletsHi = listOf(
                    "मॉडल से अनुमान लगाएं → प्रयोग से जांचें → परिणाम के अनुसार सुधार करें।",
                    "नियम बताता है 'क्या होता है'; सिद्धांत बताता है 'क्यों होता है'।",
                    "फर्मी अनुमान से हम बड़ी समस्याओं का तुरंत सटीक अंदाजा लगा सकते हैं।"
                ),
                narrationHi = "विज्ञान तथ्यों को रटने का विषय नहीं है। यह जिज्ञासा, परीक्षण, सहयोग और लगातार अपने मॉडल को बेहतर बनाने की जीवंत यात्रा है।",
                accentHex = NotesCyan
            )
        )

        val notes = listOf(
            NoteSlide(
                pageNumber = 1,
                titleHi = "माध्यमिक विज्ञान की खोज यात्रा",
                subtitleHi = "सामान्य जिज्ञासा से व्यवस्थित अन्वेषण तक",
                highlightBoxHi = "अन्वेषण का अर्थ भटकना नहीं, बल्कि उद्देश्य और प्रमाण के साथ दुनिया को समझना है।",
                bulletsHi = listOf(
                    "आवर्धक लेंस (🔍): सूक्ष्म अवलोकन और पैटर्न पहचानने का प्रतीक।",
                    "दिशासूचक (🧭): सही मार्ग पर सोचने और प्रयोग की योजना बनाने का संकेत।",
                    "मिडिल स्टेज: जिज्ञासा और दैनिक सवाल। सेकेंडरी स्टेज: गहन अन्वेषण व मॉडलिंग।"
                ),
                takeawayHi = "वैज्ञानिक दृष्टिकोण केवल प्रयोगशाला तक सीमित नहीं, यह हर दिन सही निर्णय लेने की कला है।"
            ),
            NoteSlide(
                pageNumber = 2,
                titleHi = "संज्ञानात्मक उपकरण 1: वैज्ञानिक मॉडलिंग",
                subtitleHi = "शोर (Noise) हटाकर संकेत (Signal) पर ध्यान दें",
                highlightBoxHi = "वास्तविक दुनिया अत्यंत जटिल है; मॉडल उसे सरल बनाकर समझने योग्य बनाते हैं।",
                bulletsHi = listOf(
                    "केस स्टडी (क्रिकेट शॉट): बल्ले का ब्रांड व गेंद का रंग छोड़कर द्रव्यमान, बल व दिशा रखते हैं।",
                    "केस स्टडी (तारों का अध्ययन): हर परमाणु को छोड़ तापमान, दबाव और आयतन का मॉडल बनाते हैं।",
                    "प्रत्येक मॉडल की अपनी सीमाएं होती हैं जिन्हें जानना आवश्यक है।"
                ),
                takeawayHi = "अच्छा मॉडल वह नहीं जो सब कुछ दिखाए, बल्कि वह है जो सबसे जरूरी बात स्पष्ट करे।"
            ),
            NoteSlide(
                pageNumber = 3,
                titleHi = "संज्ञानात्मक उपकरण 2: अनुवाद इंजन",
                subtitleHi = "दैनिक भाषा → गणितीय समीकरण (v = d / t)",
                highlightBoxHi = "समीकरण केवल गणना का यंत्र नहीं, यह प्रकृति के नियमों का संक्षिप्त कथन है।",
                bulletsHi = listOf(
                    "इनपुट: 'कार बहुत तेज जा रही है' (अस्पष्ट सामान्य भाषा)।",
                    "प्रोटेक्टर: SI मात्रक प्रणाली (मीटर, किलोग्राम, सेकंड) से वैश्विक समानता।",
                    "सावधानी: पाउंड और किलोग्राम जैसी इकाइयों की गड़बड़ी से बड़ी दुर्घटनाएं हो सकती हैं।"
                ),
                takeawayHi = "चाहे भारत में खरीदें या विदेश में, एक किलोग्राम हमेशा एक किलोग्राम ही रहेगा।"
            ),
            NoteSlide(
                pageNumber = 4,
                titleHi = "नियम, सिद्धांत और मौलिक आधार",
                subtitleHi = "वैज्ञानिक ढांचे की स्पष्ट तुलना",
                highlightBoxHi = "सावधान: वैज्ञानिक 'सिद्धांत' (Theory) कोई साधारण तुक्का नहीं, प्रमाण-आधारित व्याख्या है!",
                bulletsHi = listOf(
                    "हर ढांचा प्रयोगों और निरीक्षणों की कसौटी पर कसा जाता है।",
                    "नए साक्ष्य मिलने पर सिद्धांतों को और परिष्कृत किया जाता है।"
                ),
                tableRows = listOf(
                    Triple("नियम (Law)", "प्रकृति का नियमित पैटर्न बताता है", "न्यूटन का गति नियम"),
                    Triple("सिद्धांत (Theory)", "घटनाएं क्यों होती हैं, इसकी व्याख्या", "कोशिका या गुरुत्व व्याख्या"),
                    Triple("मूल सिद्धांत (Principle)", "आधारभूत मार्गदर्शक नियम", "ऊर्जा संरक्षण सिद्धांत")
                ),
                takeawayHi = "सच्चा विज्ञान साक्ष्यों का सम्मान करता है और प्रश्नों का स्वागत करता है।"
            ),
            NoteSlide(
                pageNumber = 5,
                titleHi = "संज्ञानात्मक उपकरण 3: पूर्वानुमान चक्र",
                subtitleHi = "अनुमान → अवलोकन → सुधार",
                highlightBoxHi = "अदृश्य श्वास अनुमान: 12-15 सांस/मिनट × 1440 मिनट ≈ 20,000 सांस प्रतिदिन!",
                bulletsHi = listOf(
                    "मौसम भविष्यवाणी की सीमाएं: छोटी त्रुटि समय के साथ बड़ी हो सकती है।",
                    "अनुमान (Estimation): बिना कठिन गणना के उत्तर की सत्यता जांचने का तरीका।",
                    "भौतिकी, रसायन, जीव विज्ञान और गणित आपस में जुड़े हुए हैं।"
                ),
                takeawayHi = "प्रकृति की कोई सीमा नहीं — असली समस्याएं सभी विषयों को जोड़कर हल होती हैं।"
            ),
            NoteSlide(
                pageNumber = 6,
                titleHi = "मुख्य निष्कर्ष (Final Takeaway)",
                subtitleHi = "एक खोजी वैज्ञानिक की तरह सोचें",
                highlightBoxHi = "विज्ञान तथ्यों का संग्रह नहीं, जिज्ञासा और सहयोग की मानवीय गतिविधि है।",
                bulletsHi = listOf(
                    "हमेशा पूछें: इस दावे के पीछे प्रमाण क्या है?",
                    "जटिल समस्या को छोटे और सरल मॉडल में तोड़ें।",
                    "हर माप के साथ सही SI मात्रक अवश्य लिखें।"
                ),
                takeawayHi = "अब फ्लैशकार्ड और क्विज़ से इस अध्याय की अपनी समझ को परखें!"
            )
        )

        val mindMap = MindMapNode(
            id = "root",
            titleHi = "अन्वेषण: माध्यमिक विज्ञान की दुनिया",
            subtitleHi = "छुएं और खोलें",
            color = BranchAmber,
            children = listOf(
                MindMapNode(
                    id = "mm_symbols", titleHi = "पाठ्यपुस्तक के प्रतीक", subtitleHi = "2 मुख्य विचार", color = BranchRose,
                    children = listOf(
                        MindMapNode("mm_s1", "आवर्धक लेंस", "बारीक अवलोकन और पैटर्न पहचानना", BranchRose),
                        MindMapNode("mm_s2", "दिशासूचक यंत्र", "अन्वेषण की सही दिशा व योजना", BranchRose)
                    )
                ),
                MindMapNode(
                    id = "mm_model", titleHi = "वैज्ञानिक मॉडलिंग", subtitleHi = "4 मुख्य विचार", color = BranchBlue,
                    children = listOf(
                        MindMapNode("mm_m1", "जटिलता का सरलीकरण", "मुख्य कारकों को चुनना", BranchBlue),
                        MindMapNode("mm_m2", "मान्यताएं बनाना", "शोर हटाना, संकेत रखना", BranchBlue),
                        MindMapNode("mm_m3", "सीमाओं की समझ", "मॉडल कहां काम करता है", BranchBlue),
                        MindMapNode("mm_m4", "क्रिकेट शॉट उदाहरण", "बल, द्रव्यमान व वेग विश्लेषण", BranchBlue)
                    )
                ),
                MindMapNode(
                    id = "mm_lang", titleHi = "विज्ञान की भाषा व उपकरण", subtitleHi = "3 मुख्य विचार", color = BranchSage,
                    children = listOf(
                        MindMapNode("mm_l1", "गणितीय अनुवाद", "v = d / t जैसे सटीक सूत्र", BranchSage),
                        MindMapNode("mm_l2", "SI मात्रक प्रणाली", "वैश्विक मापन समानता", BranchSage),
                        MindMapNode("mm_l3", "इकाई त्रुटि से बचाव", "परिवर्तन की सावधानी", BranchSage)
                    )
                ),
                MindMapNode(
                    id = "mm_concept", titleHi = "वैज्ञानिक अवधारणाएं", subtitleHi = "3 मुख्य विचार", color = BranchLavender,
                    children = listOf(
                        MindMapNode("mm_c1", "नियम (Law)", "क्या होता है का वर्णन", BranchLavender),
                        MindMapNode("mm_c2", "सिद्धांत (Theory)", "क्यों और कैसे की व्याख्या", BranchLavender),
                        MindMapNode("mm_c3", "मौलिक आधार", "सार्वभौमिक मार्गदर्शक नियम", BranchLavender)
                    )
                ),
                MindMapNode(
                    id = "mm_pred", titleHi = "पूर्वानुमान और प्रमाण", subtitleHi = "3 मुख्य विचार", color = BranchAmber,
                    children = listOf(
                        MindMapNode("mm_p1", "अनुमान लगाना", "मॉडल आधारित भविष्यवाणी", BranchAmber),
                        MindMapNode("mm_p2", "प्रयोग से जांच", "साक्ष्य एकत्र करना", BranchAmber),
                        MindMapNode("mm_p3", "लगातार सुधार", "परिणाम के अनुसार संशोधन", BranchAmber)
                    )
                ),
                MindMapNode(
                    id = "mm_think", titleHi = "वैज्ञानिक सोच कौशल", subtitleHi = "3 मुख्य विचार", color = BranchTeal,
                    children = listOf(
                        MindMapNode("mm_t1", "फर्मी अनुमान", "दैनिक 20,000 सांस गणना", BranchTeal),
                        MindMapNode("mm_t2", "तथ्य बनाम दावा", "संदिग्ध जानकारी जांचना", BranchTeal),
                        MindMapNode("mm_t3", "सही प्रश्न पूछना", "गहन समझ की शुरुआत", BranchTeal)
                    )
                ),
                MindMapNode(
                    id = "mm_inter", titleHi = "अंतर्विषयक विज्ञान", subtitleHi = "4 मुख्य विचार", color = BranchPeach,
                    children = listOf(
                        MindMapNode("mm_i1", "भौतिक विज्ञान", "कण गति और बल", BranchPeach),
                        MindMapNode("mm_i2", "रसायन विज्ञान", "पॉलिमर व अणु संरचना", BranchPeach),
                        MindMapNode("mm_i3", "जीव विज्ञान", "श्वसन व जीवन चक्र", BranchPeach),
                        MindMapNode("mm_i4", "गणित", "अनुपात व सांख्यिकीय अनुमान", BranchPeach)
                    )
                )
            )
        )

        val podcastSegments = listOf(
            "आज के हिंदी विज्ञान पॉडकास्ट में आपका स्वागत है। इस अध्याय का नाम है: अन्वेषण, माध्यमिक विज्ञान की दुनिया में प्रवेश।",
            "किताब की शुरुआत दो दिलचस्प प्रतीकों से होती है: आवर्धक लेंस जो हमें बारीक अवलोकन करना सिखाता है, और दिशासूचक जो हमें सही वैज्ञानिक दिशा दिखाता है।",
            "पहला उपकरण है वैज्ञानिक मॉडलिंग। जब विराट कोहली या कोई भी खिलाड़ी छक्का मारता है, तो हवा की नमी और गेंद का रंग छोड़ कर हम केवल द्रव्यमान, बल और दिशा देखते हैं। इसी को शोर हटाकर संकेत चुनना कहते हैं।",
            "दूसरा उपकरण है अनुवाद इंजन। गणित विज्ञान की सार्वभौमिक भाषा है। v बराबर d बटा t केवल एक सूत्र नहीं, बल्कि गति की सटीक परिभाषा है। SI मात्रक प्रणाली हमें दुनिया भर में इकाई की गलतियों से बचाती है।",
            "याद रखें, विज्ञान का 'सिद्धांत' कोई तुक्का नहीं होता। नियम बताता है कि प्रकृति में क्या होता है, जबकि सिद्धांत प्रमाणों के साथ समझाता है कि ऐसा क्यों होता है।",
            "और अंत में, फर्मी अनुमान के जरिये आप जान सकते हैं कि एक सामान्य इंसान दिन में लगभग 20,000 बार सांस लेता है। यही जिज्ञासा आपको एक सच्चा अन्वेषक बनाती है। सुनने के लिए धन्यवाद!"
        )

        val flashcards = listOf(
            FlashcardItem(
                "fc_1",
                "कक्षा 9 विज्ञान पाठ्यपुस्तक में आवर्धक लेंस (Magnifying Glass) का प्रतीक क्या दर्शाता है?",
                "यह सूक्ष्म अवलोकन, पैटर्न पहचानने और बारीक विवरणों पर ध्यान देने को दर्शाता है।"
            ),
            FlashcardItem(
                "fc_2",
                "वैज्ञानिक मॉडलिंग में 'संकेत' (Signal) और 'शोर' (Noise) का क्या अर्थ है?",
                "मुख्य आवश्यक कारकों को संकेत और गैर-जरूरी विवरणों (जैसे गेंद का रंग) को शोर कहते हैं।"
            ),
            FlashcardItem(
                "fc_3",
                "वैज्ञानिक 'नियम' (Law) और 'सिद्धांत' (Theory) में मुख्य अंतर क्या है?",
                "नियम नियमित पैटर्न का वर्णन करता है (क्या होता है), जबकि सिद्धांत साक्ष्यों के आधार पर कारण बताता है (क्यों होता है)।"
            ),
            FlashcardItem(
                "fc_4",
                "SI मात्रक प्रणाली पूरी दुनिया में क्यों आवश्यक है?",
                "ताकि सभी देश एक ही मापन इकाई (मीटर, किलोग्राम, सेकंड) का उपयोग करें और इकाई रूपांतरण की घातक त्रुटियां न हों।"
            ),
            FlashcardItem(
                "fc_5",
                "अनुमान (Estimation) विधि से मनुष्य एक दिन में लगभग कितनी बार सांस लेता है?",
                "12-15 सांस प्रति मिनट × 1440 मिनट ≈ लगभग 20,000 सांस प्रतिदिन।"
            ),
            FlashcardItem(
                "fc_6",
                "दिशासूचक (Compass) प्रतीक हमें किस बात की प्रेरणा देता है?",
                "उद्देश्यपूर्ण अन्वेषण, प्रयोग की सही दिशा और प्रमाणित मार्ग पर आगे बढ़ने की।"
            )
        )

        val quiz = listOf(
            QuizQuestionItem(
                "q_1",
                "कक्षा 9 विज्ञान पाठ्यपुस्तक 'अन्वेषण' में पेज नंबर के आसपास आवर्धक लेंस (Magnifying Glass) का प्रतीक क्या दर्शाता है?",
                "यह सूक्ष्म रूप से देखने और छिपे पैटर्न खोजने से जुड़ा है।",
                listOf(
                    "हर गणना में केवल कठिन संख्याओं की आवश्यकता",
                    "सूक्ष्म अवलोकन, पैटर्न पहचानना और बारीक विवरणों पर ध्यान देना",
                    "विज्ञान की भौगोलिक सीमाएं तय करना",
                    "केवल रटने की विधि को बढ़ावा देना"
                ),
                1,
                "आवर्धक लेंस बारीकी से अवलोकन करने और प्रकृति में नियमित पैटर्न पहचानने का प्रतीक है।"
            ),
            QuizQuestionItem(
                "q_2",
                "क्रिकेट शॉट का वैज्ञानिक मॉडल बनाते समय किसे 'शोर' (Noise) मानकर छोड़ा जा सकता है?",
                "वह जानकारी जो गेंद की उड़ान का पथ नहीं बदलती।",
                listOf(
                    "बल्ले से लगा बल",
                    "गेंद की प्रारंभिक गति",
                    "गेंद का रंग और उस पर लगे खरोंच के निशान",
                    "प्रहार की दिशा"
                ),
                2,
                "गेंद का रंग व खरोंच मुख्य गति मॉडल को प्रभावित नहीं करते, इसलिए उन्हें सरल मॉडल में छोड़ देते हैं।"
            ),
            QuizQuestionItem(
                "q_3",
                "निम्न में से कौन-सा कथन 'सिद्धांत' (Theory) को सही रूप में परिभाषित करता है?",
                "याद रखें: वैज्ञानिक सिद्धांत कोई सामान्य अनुमान या तुक्का नहीं होता।",
                listOf(
                    "एक बिना जांचा हुआ विचार",
                    "प्रयोगों और प्रमाणों पर आधारित व्याख्या कि घटनाएं क्यों होती हैं",
                    "केवल एक गणितीय संख्या",
                    "एक पुरानी कहानी"
                ),
                1,
                "सिद्धांत ठोस प्रमाणों व प्रयोगों के आधार पर प्राकृतिक घटनाओं के पीछे का कारण समझाता है।"
            ),
            QuizQuestionItem(
                "q_4",
                "वैज्ञानिक सूत्र v = d / t में 'v' किस भौतिक राशि को दर्शाता है?",
                "यह दूरी में समय के साथ परिवर्तन की दर है।",
                listOf("द्रव्यमान", "ऊर्जा", "वेग/चाल", "त्वरण"),
                2,
                "वेग (v) = दूरी (d) बटा समय (t) — यह गति को गणितीय रूप से व्यक्त करता है।"
            ),
            QuizQuestionItem(
                "q_5",
                "यदि एक व्यक्ति 1 मिनट में लगभग 14 बार सांस लेता है, तो 1 दिन (1440 मिनट) में अनुमानित कितनी बार सांस लेगा?",
                "14 को लगभग 1440 से गुणा करें।",
                listOf("लगभग 2,000 बार", "लगभग 20,000 बार", "लगभग 200 बार", "लगभग 2,00,000 बार"),
                1,
                "14 × 1440 = 20,160 — अर्थात प्रतिदिन लगभग 20,000 बार श्वास!"
            )
        )

        return ChapterFullContent(chapter, videoScenes, notes, mindMap, podcastSegments, flashcards, quiz)
    }

    private fun buildGenericChapterContent(chapter: ChapterMeta): ChapterFullContent {
        val terms = chapter.keyTerms.ifEmpty {
            listOf("मुख्य अवधारणा" to chapter.summaryHi)
        }
        val videoScenes = listOf(
            VideoScene(
                titleHi = chapter.titleHi,
                subtitleHi = "दृश्य 1 • अध्याय का परिचय",
                visualTag = "परिचय",
                bulletsHi = listOf(
                    "कक्षा ${chapter.classNumber} • ${chapter.subjectHi} • अध्याय ${chapter.number}",
                    chapter.summaryHi
                ),
                narrationHi = "नमस्ते विद्यार्थियों! आज हम कक्षा ${chapter.classNumber} के विषय ${chapter.subjectHi} का अध्याय ${chapter.number}, ${chapter.titleHi} समझेंगे। ${chapter.summaryHi}",
                accentHex = NotesCyan
            ),
            VideoScene(
                titleHi = "प्रमुख शब्दावली और बिंदु",
                subtitleHi = "दृश्य 2 • मुख्य अवधारणाएं",
                visualTag = "शब्दावली",
                bulletsHi = terms.take(4).map { "${it.first}: ${it.second}" },
                narrationHi = "इस अध्याय के मुख्य शब्द हैं: ${terms.joinToString(". ") { "${it.first} यानी ${it.second}" }}",
                accentHex = NotesTeal
            ),
            VideoScene(
                titleHi = "मुख्य नियम एवं सूत्र",
                subtitleHi = "दृश्य 3 • परीक्षा के लिए आवश्यक",
                visualTag = "सूत्र",
                bulletsHi = listOf(chapter.keyRuleOrFormula, chapter.keyRuleExplainHi),
                narrationHi = "अब सबसे जरूरी नियम याद रखें: ${chapter.keyRuleOrFormula}. ${chapter.keyRuleExplainHi}",
                accentHex = QuizGold
            ),
            VideoScene(
                titleHi = "दैनिक जीवन में उपयोग",
                subtitleHi = "दृश्य 4 • वास्तविक उदाहरण",
                visualTag = "उदाहरण",
                bulletsHi = listOf(chapter.realLifeExampleHi, "अब फ्लैशकार्ड और क्विज़ से तुरंत अभ्यास करें!"),
                narrationHi = "आइए इसे रोजमर्रा की जिंदगी से जोड़ते हैं। ${chapter.realLifeExampleHi} अध्याय को पक्का करने के लिए क्विज़ और फ्लैशकार्ड जरूर हल करें।",
                accentHex = NotesCyan
            )
        )

        val noteSlides = listOf(
            NoteSlide(
                pageNumber = 1,
                titleHi = chapter.titleHi,
                subtitleHi = "कक्षा ${chapter.classNumber} • ${chapter.subjectHi} • मुख्य सारांश",
                highlightBoxHi = chapter.summaryHi,
                bulletsHi = terms.take(3).map { "${it.first} — ${it.second}" },
                takeawayHi = "इस अध्याय की मूल अवधारणा को अपने शब्दों में दोहराएं।"
            ),
            NoteSlide(
                pageNumber = 2,
                titleHi = "महत्वपूर्ण नियम एवं सूत्र",
                subtitleHi = "परीक्षा में सीधे पूछे जाने वाले बिंदु",
                highlightBoxHi = chapter.keyRuleOrFormula,
                bulletsHi = listOf(
                    chapter.keyRuleExplainHi,
                    "नियम लिखते समय सही मात्रक व शर्तों का ध्यान रखें।"
                ),
                takeawayHi = "मुख्य सूत्र को लिखकर अभ्यास करने से लंबे समय तक याद रहता है।"
            ),
            NoteSlide(
                pageNumber = 3,
                titleHi = "प्रमुख शब्दों की तालिका",
                subtitleHi = "त्वरित पुनरावृत्ति तालिका",
                highlightBoxHi = "हर शब्द की परिभाषा और उपयोग एक ही नजर में:",
                bulletsHi = emptyList(),
                tableRows = terms.map { Triple(it.first, it.second, "महत्वपूर्ण") },
                takeawayHi = "तालिका से परीक्षा से पहले 2 मिनट में दोहराव आसान होता है।"
            ),
            NoteSlide(
                pageNumber = 4,
                titleHi = "वास्तविक जीवन उदाहरण एवं निष्कर्ष",
                subtitleHi = "अवधारणा का व्यावहारिक पक्ष",
                highlightBoxHi = chapter.realLifeExampleHi,
                bulletsHi = listOf(
                    "इस उदाहरण को अन्य समान परिस्थितियों पर लागू करके देखें।",
                    "माइंड मैप से सभी बिंदुओं का परस्पर संबंध जांचें।"
                ),
                takeawayHi = "जब आप विषय को जीवन से जोड़ते हैं, तो रटने की जरूरत नहीं पड़ती।"
            )
        )

        val palette = listOf(BranchRose, BranchBlue, BranchSage, BranchLavender, BranchAmber, BranchTeal, BranchPeach)
        val termNodes = terms.mapIndexed { idx, pair ->
            val col = palette[idx % palette.size]
            MindMapNode(
                id = "${chapter.id}_t$idx",
                titleHi = pair.first,
                subtitleHi = "1 मुख्य बिंदु",
                color = col,
                children = listOf(
                    MindMapNode("${chapter.id}_td$idx", "अर्थ / उपयोग", pair.second, col)
                )
            )
        }
        val extraNodes = listOf(
            MindMapNode(
                id = "${chapter.id}_rule",
                titleHi = "मुख्य सूत्र / नियम",
                subtitleHi = "2 मुख्य बिंदु",
                color = BranchAmber,
                children = listOf(
                    MindMapNode("${chapter.id}_r1", chapter.keyRuleOrFormula, "प्रमुख सूत्र", BranchAmber),
                    MindMapNode("${chapter.id}_r2", "व्याख्या", chapter.keyRuleExplainHi, BranchAmber)
                )
            ),
            MindMapNode(
                id = "${chapter.id}_ex",
                titleHi = "वास्तविक उदाहरण",
                subtitleHi = "1 मुख्य बिंदु",
                color = BranchPeach,
                children = listOf(
                    MindMapNode("${chapter.id}_e1", "व्यावहारिक प्रयोग", chapter.realLifeExampleHi, BranchPeach)
                )
            )
        )
        val root = MindMapNode(
            id = "root",
            titleHi = chapter.titleHi,
            subtitleHi = "छुएं और खोलें",
            color = BranchAmber,
            children = termNodes + extraNodes
        )

        val podcastSegments = listOf(
            "नमस्ते! आज के हिंदी अध्ययन पॉडकास्ट में हम कक्षा ${chapter.classNumber} के विषय ${chapter.subjectHi} के अध्याय ${chapter.number}, ${chapter.titleHi} पर चर्चा कर रहे हैं।",
            "सरल शब्दों में समझें तो: ${chapter.summaryHi}",
            "आइए मुख्य शब्दावली को दोहराते हैं। ${terms.joinToString(" ") { "${it.first}: ${it.second}" }}",
            "परीक्षा के लिहाज से सबसे महत्वपूर्ण नियम है: ${chapter.keyRuleOrFormula}. ${chapter.keyRuleExplainHi}",
            "दैनिक जीवन में इसका उदाहरण देखिए: ${chapter.realLifeExampleHi}",
            "बहुत बढ़िया! अब अपनी तैयारी जांचने के लिए फ्लैशकार्ड और टॉपिक वाइज क्विज़ जरूर आजमाएं।"
        )

        val flashcards = buildList {
            terms.forEachIndexed { idx, pair ->
                add(
                    FlashcardItem(
                        id = "${chapter.id}_fc_$idx",
                        questionHi = "${chapter.titleHi} के संदर्भ में '${pair.first}' से आप क्या समझते हैं?",
                        answerHi = pair.second
                    )
                )
            }
            add(
                FlashcardItem(
                    id = "${chapter.id}_fc_rule",
                    questionHi = "अध्याय '${chapter.titleHi}' का मुख्य नियम या सूत्र क्या है?",
                    answerHi = "${chapter.keyRuleOrFormula}\n${chapter.keyRuleExplainHi}"
                )
            )
            add(
                FlashcardItem(
                    id = "${chapter.id}_fc_ex",
                    questionHi = "इस अध्याय का एक वास्तविक जीवन उदाहरण बताइए।",
                    answerHi = chapter.realLifeExampleHi
                )
            )
        }

        val quiz = buildList {
            terms.forEachIndexed { idx, pair ->
                val wrongPool = terms.filterIndexed { i, _ -> i != idx }.map { it.second }
                val fillers = listOf(
                    "यह केवल भाषा व्याकरण से संबंधित है।",
                    "इसका इस अध्याय के मुख्य सिद्धांत से कोई संबंध नहीं है।",
                    "यह एक अपवाद स्वरूप पुरानी मान्यता है।"
                )
                val distractors = (wrongPool + fillers).distinct().take(3)
                val options = mutableListOf(pair.second)
                options.addAll(distractors)
                val rotated = options.mapIndexed { i, _ -> options[(i + idx) % options.size] }
                val correctIdx = rotated.indexOf(pair.second)
                add(
                    QuizQuestionItem(
                        id = "${chapter.id}_q_$idx",
                        questionHi = "'${pair.first}' का सही अर्थ या कार्य क्या है?",
                        hintHi = "यह अवधारणा '${chapter.titleHi}' से सीधे जुड़ी है।",
                        optionsHi = rotated,
                        correctIndex = correctIdx,
                        explanationHi = "${pair.first}: ${pair.second}"
                    )
                )
            }
            add(
                QuizQuestionItem(
                    id = "${chapter.id}_q_rule",
                    questionHi = "निम्न में से कौन-सा इस अध्याय का प्रमुख नियम/सूत्र है?",
                    hintHi = chapter.keyRuleExplainHi,
                    optionsHi = listOf(
                        chapter.keyRuleOrFormula,
                        "ऊर्जा का पूर्ण विनाश संभव है",
                        "बिना कारण के परिणाम बदलता है",
                        "इनमें से कोई नहीं"
                    ),
                    correctIndex = 0,
                    explanationHi = "${chapter.keyRuleOrFormula} — ${chapter.keyRuleExplainHi}"
                )
            )
        }

        return ChapterFullContent(chapter, videoScenes, noteSlides, root, podcastSegments, flashcards, quiz)
    }
}
