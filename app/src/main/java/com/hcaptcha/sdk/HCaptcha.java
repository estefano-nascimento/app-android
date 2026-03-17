package com.hcaptcha.sdk;

import com.hcaptcha.sdk.tasks.Task;

/* JADX INFO: loaded from: classes10.dex */
public class HCaptcha extends Task<HCaptchaTokenResponse> {

    /* JADX INFO: renamed from: com.hcaptcha.sdk.HCaptcha$1, reason: invalid class name */
    public class AnonymousClass1 extends HCaptchaDialogListener {
        @Override // com.hcaptcha.sdk.HCaptchaDialogListener
        public final void IsEnabledMessage(HCaptchaTokenResponse hCaptchaTokenResponse) {
            HCaptcha.this.IsEnabledMessage(hCaptchaTokenResponse);
        }

        @Override // com.hcaptcha.sdk.HCaptchaDialogListener
        public final void ColorUtilsCompanion(HCaptchaException hCaptchaException) {
            HCaptcha.this.ColorUtils(hCaptchaException);
        }

        public AnonymousClass1() {
        }
    }
}
