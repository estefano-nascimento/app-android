package com.auth0.android.provider;

import android.content.Intent;

/* JADX INFO: loaded from: classes9.dex */
class AuthorizeResult {
    final Intent ColorUtilsCompanion;
    final int FlutterError;
    final int IsEnabledMessage = -100;

    public AuthorizeResult(Intent intent) {
        this.ColorUtilsCompanion = intent;
        this.FlutterError = (intent == null ? null : intent.getData()) != null ? -1 : 0;
    }

    public final boolean IsEnabledMessageCompanion() {
        Intent intent;
        if (this.FlutterError == 0 && (intent = this.ColorUtilsCompanion) != null) {
            if ((intent == null ? null : intent.getData()) == null) {
                return true;
            }
        }
        return false;
    }
}
