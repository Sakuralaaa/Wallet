package com.sidhant.wallet.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.sidhant.wallet.R
import com.sidhant.wallet.crypto.CryptoManager

/**
 * Built-in brand card art. Stored in WalletCard.color as "face:<id>" so no schema change
 * is needed. Images are bundled (the app has no network permission).
 */
@Immutable
data class CardFace(
    val id: String,
    /** Filled into the issuer field when the face is picked. */
    val issuerName: String,
    /** Short label under the thumbnail in the picker. */
    val label: String,
    @DrawableRes val imageRes: Int,
    /** True when the art is light, so overlay text should be dark. */
    val lightArt: Boolean = false,
    /** Extra keywords that match the issuer field to this face. */
    val aliases: List<String> = emptyList()
) {
    val storageKey: String get() = FACE_PREFIX + id
}

const val FACE_PREFIX = "face:"

/** Special face: the card's own encrypted front photo. Only used when picked per card. */
const val PHOTO_FACE_KEY = FACE_PREFIX + "photo"

val CardFaces: List<CardFace> = listOf(
    CardFace("wise", "Wise", "Wise", R.drawable.face_wise, lightArt = true, aliases = listOf("transferwise")),
    CardFace("krak", "Krak", "Krak", R.drawable.face_krak, lightArt = false, aliases = listOf("kraken krak")),
    CardFace("krak_uk", "Krak", "Krak UK", R.drawable.face_krak_uk, lightArt = false, aliases = listOf("krak uk")),
    CardFace("kraken", "Kraken", "Kraken", R.drawable.face_kraken, lightArt = false, aliases = listOf("kraken")),
    CardFace("bybit", "Bybit", "Bybit", R.drawable.face_bybit, lightArt = true, aliases = emptyList()),
    CardFace("binance", "Binance", "Binance", R.drawable.face_binance, lightArt = false, aliases = listOf("币安")),
    CardFace("okx", "OKX", "OKX", R.drawable.face_okx, lightArt = false, aliases = listOf("欧易")),
    CardFace("bitget", "Bitget", "Bitget", R.drawable.face_bitget, lightArt = false, aliases = emptyList()),
    CardFace("bitget_wallet", "Bitget Wallet", "Bitget Wallet", R.drawable.face_bitget_wallet, lightArt = false, aliases = listOf("bitget wallet")),
    CardFace("gate", "Gate", "Gate", R.drawable.face_gate, lightArt = false, aliases = listOf("gate.io", "gateio")),
    CardFace("cryptocom", "Crypto.com", "Crypto.com", R.drawable.face_cryptocom, lightArt = false, aliases = listOf("crypto com", "cryptocom")),
    CardFace("redotpay", "RedotPay", "RedotPay", R.drawable.face_redotpay, lightArt = false, aliases = emptyList()),
    CardFace("etherfi", "ether.fi", "ether.fi", R.drawable.face_etherfi, lightArt = false, aliases = listOf("etherfi", "e卡")),
    CardFace("kast", "KAST", "KAST", R.drawable.face_kast, lightArt = false, aliases = emptyList()),
    CardFace("revolut", "Revolut", "Revolut", R.drawable.face_revolut, lightArt = false, aliases = emptyList()),
    CardFace("monzo", "Monzo", "Monzo", R.drawable.face_monzo, lightArt = false, aliases = emptyList()),
    CardFace("payoneer", "Payoneer", "Payoneer", R.drawable.face_payoneer, lightArt = false, aliases = listOf("派安盈")),
    CardFace("paypal", "PayPal", "PayPal", R.drawable.face_paypal, lightArt = false, aliases = emptyList()),
    CardFace("worldfirst", "WorldFirst", "万里汇", R.drawable.face_worldfirst, lightArt = false, aliases = listOf("万里汇", "world first", "万里付")),
    CardFace("zabank", "ZA Bank", "众安银行", R.drawable.face_zabank, lightArt = false, aliases = listOf("众安", "众安银行", "za")),
    CardFace("hsbc", "HSBC", "汇丰", R.drawable.face_hsbc, lightArt = true, aliases = listOf("汇丰", "滙豐", "hsbc hk")),
    CardFace("bochk", "BOCHK", "中银香港", R.drawable.face_bochk, lightArt = true, aliases = listOf("中银香港", "中銀香港", "中国银行（香港）", "boc hk")),
    CardFace("hangseng", "Hang Seng", "恒生", R.drawable.face_hangseng, lightArt = false, aliases = listOf("恒生", "恒生银行", "恒生銀行")),
    CardFace("mox", "Mox", "Mox", R.drawable.face_mox, lightArt = true, aliases = listOf("mox bank"))
)

/** Returns the brand face stored in a card's colour field, or null for plain colours. */
fun cardFaceFor(colorCode: String?): CardFace? {
    if (colorCode.isNullOrEmpty() || !colorCode.startsWith(FACE_PREFIX)) return null
    val id = colorCode.removePrefix(FACE_PREFIX)
    return CardFaces.firstOrNull { it.id == id }
}

/** Finds a face whose name or alias matches the issuer text the user typed. */
fun cardFaceForIssuer(issuer: String): CardFace? {
    val q = issuer.trim().lowercase()
    if (q.length < 2) return null
    return CardFaces.firstOrNull { face ->
        face.issuerName.lowercase() == q || face.id == q || face.label.lowercase() == q ||
            face.aliases.any { it.lowercase() == q }
    }
}

/** Provides the CryptoManager to card surfaces that need to decrypt a photo face. */
val LocalCardCrypto = staticCompositionLocalOf<CryptoManager?> { null }
