package com.sidhant.wallet.ui.components

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.sidhant.wallet.crypto.CryptoManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

/**
 * Brand card faces. Stored in WalletCard.color as "face:<id>" so no schema change is needed;
 * older builds simply fall back to the default dark surface.
 *
 * Colours are flat approximations of each brand's public primary colour. Wordmarks are
 * rendered as text (no logo assets are bundled).
 */
@Immutable
data class CardFace(
    val id: String,
    /** Name shown in the picker and filled into the issuer field. */
    val issuerName: String,
    /** Text drawn on the card's top-left corner. */
    val wordmark: String,
    /** Optional second line under the wordmark (e.g. Chinese brand name). */
    val subtitle: String? = null,
    val background: Color,
    val ink: Color,
    val wordmarkColor: Color = ink,
    val wordmarkWeight: FontWeight = FontWeight.Bold,
    /** Extra keywords that match the issuer field to this face. */
    val aliases: List<String> = emptyList()
) {
    val storageKey: String get() = FACE_PREFIX + id
}

const val FACE_PREFIX = "face:"

val CardFaces: List<CardFace> = listOf(
    CardFace(id = "bybit", issuerName = "Bybit", wordmark = "bybit", background = Color(0xFF121214), ink = Color(0xFFF5F5F5), wordmarkColor = Color(0xFFF7A600), wordmarkWeight = FontWeight.Black),
    CardFace(id = "krak", issuerName = "Krak", wordmark = "krak", background = Color(0xFF7132F5), ink = Color(0xFFFFFFFF), wordmarkWeight = FontWeight.Black, aliases = listOf("kraken")),
    CardFace(id = "binance", issuerName = "Binance", wordmark = "BINANCE", background = Color(0xFF1E2026), ink = Color(0xFFEAECEF), wordmarkColor = Color(0xFFF0B90B), aliases = listOf("币安")),
    CardFace(id = "okx", issuerName = "OKX", wordmark = "OKX", background = Color(0xFF000000), ink = Color(0xFFFFFFFF), wordmarkWeight = FontWeight.Black, aliases = listOf("欧易")),
    CardFace(id = "bitget", issuerName = "Bitget", wordmark = "Bitget", background = Color(0xFF0B1014), ink = Color(0xFFF2F4F5), wordmarkColor = Color(0xFF00E3F0)),
    CardFace(id = "gate", issuerName = "Gate", wordmark = "Gate", background = Color(0xFF0A0B0D), ink = Color(0xFFF2F2F2), wordmarkColor = Color(0xFF2354E6), wordmarkWeight = FontWeight.Black, aliases = listOf("gate.io", "gateio")),
    CardFace(id = "kucoin", issuerName = "KuCoin", wordmark = "KuCoin", background = Color(0xFF0B1A14), ink = Color(0xFFF2F2F2), wordmarkColor = Color(0xFF23AF91)),
    CardFace(id = "mexc", issuerName = "MEXC", wordmark = "MEXC", background = Color(0xFF0B0E17), ink = Color(0xFFF2F2F2), wordmarkColor = Color(0xFF3773F5), wordmarkWeight = FontWeight.Black),
    CardFace(id = "cryptocom", issuerName = "Crypto.com", wordmark = "crypto.com", background = Color(0xFF0A1E42), ink = Color(0xFFFFFFFF), aliases = listOf("crypto com", "cro")),
    CardFace(id = "coinbase", issuerName = "Coinbase", wordmark = "coinbase", background = Color(0xFF0052FF), ink = Color(0xFFFFFFFF)),
    CardFace(id = "redotpay", issuerName = "RedotPay", wordmark = "RedotPay", background = Color(0xFFD7262E), ink = Color(0xFFFFFFFF)),
    CardFace(id = "infini", issuerName = "Infini", wordmark = "INFINI", background = Color(0xFF0E0E10), ink = Color(0xFFF4F4F4), wordmarkWeight = FontWeight.Black),
    CardFace(id = "etherfi", issuerName = "ether.fi", wordmark = "ether.fi", background = Color(0xFF1C1B2E), ink = Color(0xFFF4F2FF), aliases = listOf("etherfi", "e卡")),
    CardFace(id = "kast", issuerName = "KAST", wordmark = "KAST", background = Color(0xFF101010), ink = Color(0xFFF4F4F4), wordmarkWeight = FontWeight.Black),
    CardFace(id = "neverless", issuerName = "Neverless", wordmark = "neverless", background = Color(0xFF141414), ink = Color(0xFFF2F2F2)),
    CardFace(id = "wise", issuerName = "Wise", wordmark = "wise", background = Color(0xFF9FE870), ink = Color(0xFF163300), wordmarkWeight = FontWeight.Black, aliases = listOf("transferwise")),
    CardFace(id = "revolut", issuerName = "Revolut", wordmark = "Revolut", background = Color(0xFF191C1F), ink = Color(0xFFFFFFFF)),
    CardFace(id = "worldfirst", issuerName = "WorldFirst", wordmark = "WorldFirst", subtitle = "万里汇", background = Color(0xFFE4312B), ink = Color(0xFFFFFFFF), aliases = listOf("万里汇", "world first")),
    CardFace(id = "airwallex", issuerName = "Airwallex", wordmark = "Airwallex", subtitle = "空中云汇", background = Color(0xFFFF5B1F), ink = Color(0xFFFFFFFF), aliases = listOf("空中云汇")),
    CardFace(id = "payoneer", issuerName = "Payoneer", wordmark = "Payoneer", subtitle = "派安盈", background = Color(0xFFFF4800), ink = Color(0xFFFFFFFF), aliases = listOf("派安盈")),
    CardFace(id = "paypal", issuerName = "PayPal", wordmark = "PayPal", background = Color(0xFF003087), ink = Color(0xFFFFFFFF), wordmarkColor = Color(0xFF8FD3FF)),
    CardFace(id = "n26", issuerName = "N26", wordmark = "N26", background = Color(0xFF2D2D2D), ink = Color(0xFFFFFFFF), wordmarkColor = Color(0xFF48AC98), wordmarkWeight = FontWeight.Black),
    CardFace(id = "monzo", issuerName = "Monzo", wordmark = "monzo", background = Color(0xFFFF5A4E), ink = Color(0xFFFFFFFF), wordmarkWeight = FontWeight.Black),
    CardFace(id = "ifast", issuerName = "iFAST Global Bank", wordmark = "iFAST", subtitle = "Global Bank", background = Color(0xFF0B2A55), ink = Color(0xFFFFFFFF), aliases = listOf("ifast", "ifast gb", "奕丰")),
    CardFace(id = "zabank", issuerName = "ZA Bank", wordmark = "ZA Bank", subtitle = "众安银行", background = Color(0xFF00A99D), ink = Color(0xFFFFFFFF), aliases = listOf("众安", "za")),
    CardFace(id = "hsbc", issuerName = "HSBC", wordmark = "HSBC", background = Color(0xFFF7F7F7), ink = Color(0xFF1A1A1A), wordmarkColor = Color(0xFFDB0011), wordmarkWeight = FontWeight.Black, aliases = listOf("汇丰", "滙豐")),
    CardFace(id = "bochk", issuerName = "BOCHK", wordmark = "中国银行（香港）", background = Color(0xFF9E1B32), ink = Color(0xFFFFFFFF), aliases = listOf("中银香港", "中銀香港", "boc hk")),
    CardFace(id = "hangseng", issuerName = "Hang Seng", wordmark = "恒生银行", subtitle = "Hang Seng Bank", background = Color(0xFF00847F), ink = Color(0xFFFFFFFF), aliases = listOf("恒生", "恒生銀行")),
    CardFace(id = "sc", issuerName = "Standard Chartered", wordmark = "Standard Chartered", subtitle = "渣打银行", background = Color(0xFF0473EA), ink = Color(0xFFFFFFFF), aliases = listOf("渣打", "sc")),
    CardFace(id = "mox", issuerName = "Mox", wordmark = "mox", background = Color(0xFF101010), ink = Color(0xFFF4F4F4), wordmarkColor = Color(0xFF3DE0C0), wordmarkWeight = FontWeight.Black),
    CardFace(id = "welab", issuerName = "WeLab Bank", wordmark = "WeLab", background = Color(0xFF1A1446), ink = Color(0xFFFFFFFF), wordmarkColor = Color(0xFF34E0A1), aliases = listOf("welab", "汇立")),
    CardFace(id = "airstar", issuerName = "Airstar Bank", wordmark = "Airstar", subtitle = "天星银行", background = Color(0xFF0B1F3A), ink = Color(0xFFFFFFFF), aliases = listOf("天星", "airstar")),
    CardFace(id = "futu", issuerName = "Futu", wordmark = "moomoo", subtitle = "富途", background = Color(0xFFFF6A13), ink = Color(0xFFFFFFFF), aliases = listOf("富途", "moomoo"))
)

/** Special face: use the card's encrypted front photo as the whole card surface. */
const val PHOTO_FACE_KEY = FACE_PREFIX + "photo"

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
        face.issuerName.lowercase() == q || face.id == q ||
            face.aliases.any { it.lowercase() == q }
    }
}

/** Provides the CryptoManager to card surfaces that need to decrypt a photo face. */
val LocalCardCrypto = staticCompositionLocalOf<CryptoManager?> { null }
