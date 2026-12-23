package org.fossify.commons.activities

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import org.fossify.commons.R
import org.fossify.commons.compose.extensions.enableEdgeToEdgeSimple
import org.fossify.commons.compose.screens.DonationScreen
import org.fossify.commons.compose.theme.AppThemeSurface
import org.fossify.commons.extensions.openWebsiteIntent
import org.fossify.commons.extensions.toast
import org.fossify.commons.models.Donation

class DonationActivity : BaseComposeActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        setContent {
            val clipboardManager = LocalClipboardManager.current
            AppThemeSurface {
                DonationScreen(
                    donationOptions = FossifyDonationPlatforms,
                    cryptoAddresses = FossifyCryptoAddresses,
                    goBack = ::finish,
                    openWebsite = ::openWebsiteIntent,
                    copyToClipboard = {
                        clipboardManager.setText(AnnotatedString(it))
                        toast(R.string.value_copied_to_clipboard)
                    },
                )
            }
        }
    }
}

internal val FossifyDonationPlatforms = listOf(
    Donation.Platform(
        fee = 0,
        link = "https://coffeete.ir/alirasoli?coffee=1&amount=500000",
        nameRes = R.string.coffeete,
        iconRes = R.drawable.ic_heart_vector
    ),
)

@Suppress("SpellCheckingInspection")
internal val FossifyCryptoAddresses = listOf(
    Donation.Crypto(
        address = "bc1qvz0e7tc42acl6cah82tf7s09g85zxxkj22s2vu",
        iconRes = R.drawable.ic_bitcoin_vector,
        nameRes = R.string.bitcoin_btc
    ),
    Donation.Crypto(
        address = "0x529512092AFB8c3D0099aDbC2F9D1BF2E7EF3574",
        iconRes = R.drawable.ic_ethereum_vector,
        nameRes = R.string.ethereum_eth
    ),
    Donation.Crypto(
        address = "UQCNb5L_m0gRfT5ELpc3vDzbJBXSoejFVV3UVBwhoMZQczse",
        iconRes = R.drawable.ic_telegram_vector,
        nameRes = R.string.gram_ton
    ),
    Donation.Crypto(
        address = "TFPFioHhjiX1Cw9dLLiDhSQpcvc2xygJFj",
        iconRes = R.drawable.ic_dollar_vector,
        nameRes = R.string.usdt_trc20
    ),
    Donation.Crypto(
        address = "0x529512092AFB8c3D0099aDbC2F9D1BF2E7EF3574",
        iconRes = R.drawable.ic_dollar_vector,
        nameRes = R.string.usdt_bsc
    ),
)
