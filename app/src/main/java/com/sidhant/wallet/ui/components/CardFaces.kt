package com.sidhant.wallet.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.sidhant.wallet.R
import com.sidhant.wallet.crypto.CryptoManager

/** Picker tabs. */
enum class FaceCategory(val title: String) {
    CRYPTO("U卡"),
    CROSS_BORDER("跨境与数字银行"),
    HONG_KONG("香港银行"),
    MAINLAND("内地银行")
}

/**
 * Built-in card art. Stored in WalletCard.color as "face:<id>" so no schema change
 * is needed. Images are bundled (the app has no network permission).
 */
@Immutable
data class CardFace(
    val id: String,
    val category: FaceCategory,
    /** Brand section title in the picker; faces of one brand are listed together. */
    val brand: String,
    /** Filled into the issuer field when the face is picked. */
    val issuerName: String,
    /** Variant name under the thumbnail. */
    val variant: String,
    @DrawableRes val imageRes: Int,
    /** True when the art is light, so overlay text should be dark. */
    val lightArt: Boolean = false,
    /** Extra keywords that match the issuer field to this face. */
    val aliases: List<String> = emptyList()
) {
    val storageKey: String get() = FACE_PREFIX + id
    val label: String get() = "$brand · $variant"
}

const val FACE_PREFIX = "face:"

/** Special face: the card's own encrypted front photo. Only used when picked per card. */
const val PHOTO_FACE_KEY = FACE_PREFIX + "photo"

val CardFaces: List<CardFace> = listOf(
    CardFace("bybit", FaceCategory.CRYPTO, "Bybit", "Bybit", "借记卡", R.drawable.face_bybit, lightArt = true, aliases = emptyList()),
    CardFace("krak", FaceCategory.CRYPTO, "Krak", "Krak", "红色", R.drawable.face_krak, lightArt = false, aliases = emptyList()),
    CardFace("kraken", FaceCategory.CRYPTO, "Krak", "Krak", "黑色 Kraken", R.drawable.face_kraken, lightArt = false, aliases = listOf("kraken")),
    CardFace("krak_uk", FaceCategory.CRYPTO, "Krak", "Krak", "UK 紫色", R.drawable.face_krak_uk, lightArt = false, aliases = listOf("krak uk")),
    CardFace("binance", FaceCategory.CRYPTO, "Binance", "Binance", "借记卡", R.drawable.face_binance, lightArt = false, aliases = listOf("币安")),
    CardFace("okx", FaceCategory.CRYPTO, "OKX", "OKX", "借记卡", R.drawable.face_okx, lightArt = false, aliases = listOf("欧易")),
    CardFace("bitget", FaceCategory.CRYPTO, "Bitget", "Bitget", "Bitget Card", R.drawable.face_bitget, lightArt = false, aliases = emptyList()),
    CardFace("bitget_wallet", FaceCategory.CRYPTO, "Bitget", "Bitget Wallet", "Bitget Wallet", R.drawable.face_bitget_wallet, lightArt = false, aliases = listOf("bitget wallet")),
    CardFace("gate", FaceCategory.CRYPTO, "Gate", "Gate", "Gate Card", R.drawable.face_gate, lightArt = false, aliases = listOf("gate.io", "gateio")),
    CardFace("cryptocom", FaceCategory.CRYPTO, "Crypto.com", "Crypto.com", "Visa", R.drawable.face_cryptocom, lightArt = false, aliases = listOf("crypto com", "cryptocom")),
    CardFace("redotpay", FaceCategory.CRYPTO, "RedotPay", "RedotPay", "实体卡", R.drawable.face_redotpay, lightArt = false, aliases = emptyList()),
    CardFace("etherfi", FaceCategory.CRYPTO, "ether.fi", "ether.fi", "Cash Core", R.drawable.face_etherfi, lightArt = false, aliases = listOf("etherfi", "e卡")),
    CardFace("kast", FaceCategory.CRYPTO, "KAST", "KAST", "KAST Card", R.drawable.face_kast, lightArt = false, aliases = emptyList()),
    CardFace("wise", FaceCategory.CROSS_BORDER, "Wise", "Wise", "实体卡 绿色", R.drawable.face_wise, lightArt = true, aliases = listOf("transferwise")),
    CardFace("wise_virtual_green", FaceCategory.CROSS_BORDER, "Wise", "Wise", "虚拟卡 绿色", R.drawable.face_wise_virtual_green, lightArt = false, aliases = emptyList()),
    CardFace("wise_red", FaceCategory.CROSS_BORDER, "Wise", "Wise", "虚拟卡 红色", R.drawable.face_wise_red, lightArt = false, aliases = emptyList()),
    CardFace("wise_coral", FaceCategory.CROSS_BORDER, "Wise", "Wise", "虚拟卡 珊瑚", R.drawable.face_wise_coral, lightArt = false, aliases = emptyList()),
    CardFace("wise_blue", FaceCategory.CROSS_BORDER, "Wise", "Wise", "虚拟卡 蓝色", R.drawable.face_wise_blue, lightArt = false, aliases = emptyList()),
    CardFace("wise_teal", FaceCategory.CROSS_BORDER, "Wise", "Wise", "虚拟卡 青绿", R.drawable.face_wise_teal, lightArt = false, aliases = emptyList()),
    CardFace("wise_origin", FaceCategory.CROSS_BORDER, "Wise", "Wise", "虚拟卡 Origin", R.drawable.face_wise_origin, lightArt = false, aliases = emptyList()),
    CardFace("wise_fifa", FaceCategory.CROSS_BORDER, "Wise", "Wise", "虚拟卡 FIFA", R.drawable.face_wise_fifa, lightArt = false, aliases = emptyList()),
    CardFace("wise_white", FaceCategory.CROSS_BORDER, "Wise", "Wise", "白色", R.drawable.face_wise_white, lightArt = true, aliases = emptyList()),
    CardFace("wise_black", FaceCategory.CROSS_BORDER, "Wise", "Wise", "黑色", R.drawable.face_wise_black, lightArt = false, aliases = emptyList()),
    CardFace("worldfirst", FaceCategory.CROSS_BORDER, "万里汇 WorldFirst", "WorldFirst", "World Card", R.drawable.face_worldfirst, lightArt = false, aliases = listOf("万里汇", "world first", "万里付")),
    CardFace("revolut", FaceCategory.CROSS_BORDER, "Revolut", "Revolut", "黑色", R.drawable.face_revolut, lightArt = false, aliases = emptyList()),
    CardFace("monzo", FaceCategory.CROSS_BORDER, "Monzo", "Monzo", "Hot Coral", R.drawable.face_monzo, lightArt = false, aliases = emptyList()),
    CardFace("payoneer", FaceCategory.CROSS_BORDER, "Payoneer", "Payoneer", "借记卡", R.drawable.face_payoneer, lightArt = false, aliases = listOf("派安盈")),
    CardFace("paypal", FaceCategory.CROSS_BORDER, "PayPal", "PayPal", "借记卡", R.drawable.face_paypal, lightArt = false, aliases = emptyList()),
    CardFace("zabank", FaceCategory.HONG_KONG, "众安银行 ZA Bank", "ZA Bank", "ZA Card", R.drawable.face_zabank, lightArt = false, aliases = listOf("众安", "众安银行", "za")),
    CardFace("hsbc", FaceCategory.HONG_KONG, "汇丰 HSBC", "HSBC", "借记卡", R.drawable.face_hsbc, lightArt = true, aliases = listOf("汇丰", "滙豐", "hsbc hk")),
    CardFace("bochk", FaceCategory.HONG_KONG, "中银香港", "BOCHK", "中银卡", R.drawable.face_bochk, lightArt = true, aliases = listOf("中银香港", "中銀香港", "中国银行（香港）", "boc hk")),
    CardFace("hangseng", FaceCategory.HONG_KONG, "恒生银行", "Hang Seng", "enJoy", R.drawable.face_hangseng, lightArt = false, aliases = listOf("恒生", "恒生银行", "恒生銀行")),
    CardFace("mox", FaceCategory.HONG_KONG, "Mox", "Mox", "Mastercard", R.drawable.face_mox, lightArt = true, aliases = listOf("mox bank")),
    CardFace("icbc_aries", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 白羊座", R.drawable.face_icbc_aries, lightArt = false, aliases = listOf("工行", "工商银行", "icbc", "工行星座卡")),
    CardFace("icbc_taurus", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 金牛座", R.drawable.face_icbc_taurus, lightArt = false, aliases = emptyList()),
    CardFace("icbc_gemini", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 双子座", R.drawable.face_icbc_gemini, lightArt = false, aliases = emptyList()),
    CardFace("icbc_cancer", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 巨蟹座", R.drawable.face_icbc_cancer, lightArt = false, aliases = emptyList()),
    CardFace("icbc_leo", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 狮子座", R.drawable.face_icbc_leo, lightArt = false, aliases = emptyList()),
    CardFace("icbc_virgo", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 处女座", R.drawable.face_icbc_virgo, lightArt = false, aliases = emptyList()),
    CardFace("icbc_libra", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 天秤座", R.drawable.face_icbc_libra, lightArt = false, aliases = emptyList()),
    CardFace("icbc_scorpio", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 天蝎座", R.drawable.face_icbc_scorpio, lightArt = false, aliases = emptyList()),
    CardFace("icbc_sagittarius", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 射手座", R.drawable.face_icbc_sagittarius, lightArt = false, aliases = emptyList()),
    CardFace("icbc_capricorn", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 摩羯座", R.drawable.face_icbc_capricorn, lightArt = false, aliases = emptyList()),
    CardFace("icbc_aquarius", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 水瓶座", R.drawable.face_icbc_aquarius, lightArt = false, aliases = emptyList()),
    CardFace("icbc_pisces", FaceCategory.MAINLAND, "工商银行 星座卡", "工商银行", "星座卡 双鱼座", R.drawable.face_icbc_pisces, lightArt = false, aliases = emptyList())
)

/** Returns the brand face stored in a card's colour field, or null for plain colours. */
fun cardFaceFor(colorCode: String?): CardFace? {
    if (colorCode.isNullOrEmpty() || !colorCode.startsWith(FACE_PREFIX)) return null
    val id = colorCode.removePrefix(FACE_PREFIX)
    return CardFaces.firstOrNull { it.id == id }
}

/** Finds the first face whose issuer, brand or alias matches the issuer text the user typed. */
fun cardFaceForIssuer(issuer: String): CardFace? {
    val q = issuer.trim().lowercase()
    if (q.length < 2) return null
    return CardFaces.firstOrNull { face ->
        face.issuerName.lowercase() == q || face.id == q || face.brand.lowercase() == q ||
            face.aliases.any { it.lowercase() == q }
    }
}

/** Provides the CryptoManager to card surfaces that need to decrypt a photo face. */
val LocalCardCrypto = staticCompositionLocalOf<CryptoManager?> { null }
