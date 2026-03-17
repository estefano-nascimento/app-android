package com.auth0.android.provider;

import java.util.Date;

/* JADX INFO: loaded from: classes9.dex */
class IdTokenVerificationOptions {
    final String ColorUtils;
    Date ColorUtilsCompanion;
    Integer FlutterError;
    final String IsEnabledMessage;
    Integer IsEnabledMessageCompanion;
    String Messages_gKt;
    final SignatureVerifier ToggleMessageCompanion;
    String WakelockPlusApiCompanion;

    IdTokenVerificationOptions(String str, String str2, SignatureVerifier signatureVerifier) {
        this.IsEnabledMessage = str;
        this.ColorUtils = str2;
        this.ToggleMessageCompanion = signatureVerifier;
    }
}
