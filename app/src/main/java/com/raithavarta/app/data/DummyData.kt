package com.raithavarta.app.data

import com.raithavarta.app.R
import com.raithavarta.app.model.CropCategory
import com.raithavarta.app.model.FarmingTip
import com.raithavarta.app.model.SuccessStory

object DummyData {
    val tips = listOf(
        FarmingTip(1, CropCategory.PADDY, "Paddy", "Brown Plant Hopper", "Spray Neem Oil 5ml/L during evening hours.\nAvoid excess nitrogen fertilizer.", "ಸಂಜೆ ವೇಳೆ ನೀಂ ಎಣ್ಣೆ 5ml/L ಸಿಂಪಡಿಸಿ.\nಅತಿಯಾದ ಯೂರಿಯಾ ಬಳಕೆ ತಪ್ಪಿಸಿ.", "Evening", "Mandya", "Clay loam", R.drawable.ic_leaf),
        FarmingTip(2, CropCategory.PADDY, "Paddy", "Leaf Blast", "Use Tricyclazole as per label within 48 hours.\nKeep field bunds clean.", "48 ಗಂಟೆಯೊಳಗೆ ಟ್ರೈಸೈಕ್ಲಜೋಲ್ ಬಳಸಿ.\nಗದ್ದೆ ಬದುಗಳನ್ನು ಸ್ವಚ್ಛವಾಗಿಡಿ.", "Morning", "Raichur", "Red loam", R.drawable.ic_leaf),
        FarmingTip(3, CropCategory.PADDY, "Paddy", "Stem Borer", "Install pheromone traps at field corners.\nRemove dead heart tillers early.", "ಹೊಲದ ಮೂಲೆಗಳಲ್ಲಿ ಫೆರೊಮೋನ್ ಬಲೆಗಳನ್ನು ಇಡಿ.\nಒಣಗಿದ ಕಡ್ಡಿಗಳನ್ನು ಬೇಗ ತೆಗೆದುಹಾಕಿ.", "Early morning", "Koppal", "Black soil", R.drawable.ic_leaf),
        FarmingTip(4, CropCategory.PADDY, "Paddy", "Sheath Blight", "Drain stagnant water for one day.\nApply potash after expert advice.", "ಒಂದು ದಿನ ನಿಂತ ನೀರನ್ನು ಬಿಡಿಸಿ.\nತಜ್ಞರ ಸಲಹೆಯಂತೆ ಪೊಟಾಶ್ ನೀಡಿ.", "Cloudy morning", "Mysuru", "Clay", R.drawable.ic_leaf),
        FarmingTip(5, CropCategory.PADDY, "Paddy", "Zinc Deficiency", "Apply zinc sulphate in wet nursery beds.\nAvoid repeated flooding.", "ನರ್ಸರಿಯಲ್ಲಿ ಜಿಂಕ್ ಸಲ್ಫೇಟ್ ಬಳಸಿ.\nಮತ್ತೆ ಮತ್ತೆ ನೀರು ತುಂಬಿಸಬೇಡಿ.", "Before transplanting", "Hassan", "Sandy clay", R.drawable.ic_leaf),
        FarmingTip(6, CropCategory.COCONUT, "Coconut", "Rhinoceros Beetle", "Place neem cake and sand mix in crown.\nUse pheromone traps near palms.", "ಕಿರೀಟ ಭಾಗದಲ್ಲಿ ನೀಂ ಪಿಂಡಿ ಮಿಶ್ರಣ ಹಾಕಿ.\nಮರಗಳ ಬಳಿಯಲ್ಲಿ ಬಲೆಗಳನ್ನು ಇಡಿ.", "After light rain", "Udupi", "Laterite", R.drawable.ic_leaf),
        FarmingTip(7, CropCategory.COCONUT, "Coconut", "Root Wilt", "Improve drainage and apply organic manure.\nRemove severely affected fronds.", "ನೀರಿನ ಹರಿವು ಸುಧಾರಿಸಿ ಸಾವಯವ ಗೊಬ್ಬರ ನೀಡಿ.\nಹಾನಿಗೊಂಡ ಎಲೆಗಳನ್ನು ಕತ್ತರಿಸಿ.", "Morning", "Dakshina Kannada", "Coastal sandy", R.drawable.ic_leaf),
        FarmingTip(8, CropCategory.COCONUT, "Coconut", "Red Palm Weevil", "Seal trunk wounds with mud paste.\nUse traps with attractant.", "ಕಾಂಡದ ಗಾಯಗಳನ್ನು ಮಣ್ಣು ಲೇಪದಿಂದ ಮುಚ್ಚಿ.\nಆಕರ್ಷಕ ಬಲೆಗಳನ್ನು ಬಳಸಿ.", "Evening", "Tumakuru", "Red soil", R.drawable.ic_leaf),
        FarmingTip(9, CropCategory.COCONUT, "Coconut", "Potassium Deficiency", "Apply recommended potash in split dose.\nMulch with coconut leaves.", "ಶಿಫಾರಸು ಮಾಡಿದ ಪೊಟಾಶ್ ಹಂತ ಹಂತವಾಗಿ ನೀಡಿ.\nತೆಂಗಿನ ಎಲೆಗಳಿಂದ ಮಲ್ಚ್ ಮಾಡಿ.", "After irrigation", "Chikkamagaluru", "Loamy", R.drawable.ic_leaf),
        FarmingTip(10, CropCategory.COCONUT, "Coconut", "Bud Rot", "Remove rotten crown tissue carefully.\nApply copper fungicide after rain stops.", "ಕುಲುಷಿತ ಕಿರೀಟ ಭಾಗ ತೆಗೆದುಹಾಕಿ.\nಮಳೆ ನಿಂತ ನಂತರ ಕಾಪರ್ ಔಷಧ ಬಳಸಿ.", "Dry morning", "Shivamogga", "Laterite loam", R.drawable.ic_leaf),
        FarmingTip(11, CropCategory.TOMATO, "Tomato", "Early Blight", "Remove lower infected leaves.\nSpray mancozeb during dry weather.", "ಕೆಳಗಿನ ಸೋಂಕಿತ ಎಲೆ ತೆಗೆದುಹಾಕಿ.\nಒಣ ಹವಾಮಾನದಲ್ಲಿ ಮ್ಯಾಂಕೋಜೆಬ್ ಸಿಂಪಡಿಸಿ.", "Morning", "Kolar", "Red sandy", R.drawable.ic_leaf),
        FarmingTip(12, CropCategory.TOMATO, "Tomato", "Fruit Borer", "Install bird perches and pheromone traps.\nDestroy damaged fruits.", "ಪಕ್ಷಿ ಕುಳಿತುಕೊಳ್ಳುವ ಕಂಬಗಳು ಮತ್ತು ಬಲೆಗಳನ್ನು ಇಡಿ.\nಹಾನಿಯಾದ ಹಣ್ಣುಗಳನ್ನು ನಾಶಮಾಡಿ.", "Evening", "Chikkaballapur", "Sandy loam", R.drawable.ic_leaf),
        FarmingTip(13, CropCategory.TOMATO, "Tomato", "Leaf Curl Virus", "Control whiteflies with yellow sticky traps.\nRemove infected plants early.", "ಹಳದಿ ಅಂಟು ಬಲೆಗಳಿಂದ ಬಿಳಿ ನೊಣ ನಿಯಂತ್ರಿಸಿ.\nಸೋಂಕಿತ ಗಿಡಗಳನ್ನು ಬೇಗ ತೆಗೆದುಹಾಕಿ.", "Any dry day", "Bengaluru Rural", "Red loam", R.drawable.ic_leaf),
        FarmingTip(14, CropCategory.TOMATO, "Tomato", "Bacterial Wilt", "Avoid water stagnation near roots.\nRotate with non-solanaceous crops.", "ಬೇರು ಬಳಿಯಲ್ಲಿ ನೀರು ನಿಲ್ಲದಂತೆ ನೋಡಿ.\nಬೇರೆ ಕುಟುಂಬದ ಬೆಳೆಗಳೊಂದಿಗೆ ಪರಿವರ್ತನೆ ಮಾಡಿ.", "Before planting", "Belagavi", "Black cotton", R.drawable.ic_leaf),
        FarmingTip(15, CropCategory.TOMATO, "Tomato", "Calcium Deficiency", "Keep soil moisture even.\nApply calcium nitrate through drip.", "ಮಣ್ಣಿನ ತೇವ ಸಮವಾಗಿರಲಿ.\nಡ್ರಿಪ್ ಮೂಲಕ ಕ್ಯಾಲ್ಸಿಯಂ ನೈಟ್ರೇಟ್ ನೀಡಿ.", "Cool morning", "Dharwad", "Medium black", R.drawable.ic_leaf),
        FarmingTip(16, CropCategory.ARECA_NUT, "Areca Nut", "Koleroga", "Remove fallen infected nuts quickly.\nSpray Bordeaux mixture before heavy rain.", "ಬಿದ್ದ ಸೋಂಕಿತ ಅಡಿಕೆ ಬೇಗ ತೆಗೆದುಹಾಕಿ.\nಭಾರಿ ಮಳೆಯ ಮೊದಲು ಬೋರ್ಡೋ ಮಿಶ್ರಣ ಸಿಂಪಡಿಸಿ.", "Pre-monsoon", "Sirsi", "Laterite", R.drawable.ic_leaf),
        FarmingTip(17, CropCategory.ARECA_NUT, "Areca Nut", "Yellow Leaf Disease", "Improve drainage and balanced nutrition.\nAdd organic matter around basin.", "ನೀರಿನ ಹರಿವು ಮತ್ತು ಸಮತೋಲನ ಪೋಷಣೆ ಸುಧಾರಿಸಿ.\nಮರದ ಸುತ್ತ ಸಾವಯವ ಪದಾರ್ಥ ಹಾಕಿ.", "After pruning", "Uttara Kannada", "Forest loam", R.drawable.ic_leaf),
        FarmingTip(18, CropCategory.ARECA_NUT, "Areca Nut", "Mites", "Spray wettable sulphur if infestation spreads.\nMaintain basin hygiene.", "ಆಕ್ರಮಣ ಹೆಚ್ಚಾದರೆ ಸಲ್ಫರ್ ಸಿಂಪಡಿಸಿ.\nಮರದ ಸುತ್ತ ಸ್ವಚ್ಛತೆ ಇರಲಿ.", "Dry evening", "Sagara", "Red loam", R.drawable.ic_leaf),
        FarmingTip(19, CropCategory.ARECA_NUT, "Areca Nut", "Stem Bleeding", "Scrape affected bark gently.\nApply copper paste and improve drainage.", "ಹಾನಿಗೊಂಡ ತೊಗಟೆ ಮೃದುವಾಗಿ ತೆಗೆದುಹಾಕಿ.\nಕಾಪರ್ ಲೇಪಿಸಿ ನೀರಿನ ಹರಿವು ಸುಧಾರಿಸಿ.", "Dry morning", "Haveri", "Lateritic", R.drawable.ic_leaf),
        FarmingTip(20, CropCategory.ARECA_NUT, "Areca Nut", "Nutrient Stress", "Apply magnesium and boron as recommended.\nMulch basins before summer.", "ಶಿಫಾರಸು ಮಾಡಿದ ಮ್ಯಾಗ್ನೀಷಿಯಂ ಮತ್ತು ಬೋರಾನ್ ನೀಡಿ.\nಬೇಸಿಗೆ ಮೊದಲು ಮಲ್ಚ್ ಮಾಡಿ.", "After irrigation", "Davangere", "Sandy loam", R.drawable.ic_leaf)
    )

    val stories = listOf(
        SuccessStory(1, "Ramesh Gowda", "Mandya", "Paddy", "Brown plant hopper reduced tillers.", "Used neem oil and nitrogen control.", 18, R.drawable.ic_leaf),
        SuccessStory(2, "Lakshmi Hegde", "Sirsi", "Areca Nut", "Koleroga during monsoon.", "Sanitation and Bordeaux spray schedule.", 24, R.drawable.ic_leaf),
        SuccessStory(3, "Manjunath", "Kolar", "Tomato", "Fruit borer losses.", "Pheromone traps and damaged fruit removal.", 31, R.drawable.ic_leaf),
        SuccessStory(4, "Asha Shetty", "Udupi", "Coconut", "Rhinoceros beetle damage.", "Neem cake crown treatment and traps.", 16, R.drawable.ic_leaf),
        SuccessStory(5, "Shankar Patil", "Belagavi", "Tomato", "Bacterial wilt patches.", "Drainage correction and crop rotation.", 22, R.drawable.ic_leaf),
        SuccessStory(6, "Nagaraj", "Raichur", "Paddy", "Leaf blast after cloudy week.", "Early fungicide action and field hygiene.", 20, R.drawable.ic_leaf),
        SuccessStory(7, "Meena Rai", "Dakshina Kannada", "Coconut", "Root wilt symptoms.", "Organic manure and drainage improvement.", 14, R.drawable.ic_leaf),
        SuccessStory(8, "Savitri Naik", "Uttara Kannada", "Areca Nut", "Yellowing leaves.", "Balanced nutrition and basin mulching.", 19, R.drawable.ic_leaf),
        SuccessStory(9, "Prakash", "Chikkaballapur", "Tomato", "Leaf curl spread.", "Yellow sticky traps and rogueing.", 27, R.drawable.ic_leaf),
        SuccessStory(10, "Geetha", "Mysuru", "Paddy", "Sheath blight in wet field.", "Temporary drainage and potash correction.", 17, R.drawable.ic_leaf)
    )
}
