package com.hcaptcha.sdk.tasks;

import com.hcaptcha.sdk.HCaptchaException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Task<TResult> {
    private TResult ColorUtils;
    private HCaptchaException FlutterError;
    private boolean IsEnabledMessage = false;
    private boolean ToggleMessageCompanion = false;
    private final List<OnSuccessListener<TResult>> ColorUtilsCompanion = new ArrayList();
    private final List<OnFailureListener> IsEnabledMessageCompanion = new ArrayList();

    private void IsEnabledMessage() {
        if (this.ColorUtils != null) {
            Iterator<OnSuccessListener<TResult>> it = this.ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                it.next().ColorUtilsCompanion(this.ColorUtils);
                it.remove();
            }
        }
        if (this.FlutterError != null) {
            Iterator<OnFailureListener> it2 = this.IsEnabledMessageCompanion.iterator();
            while (it2.hasNext()) {
                it2.next().ColorUtils(this.FlutterError);
                it2.remove();
            }
        }
    }

    public final void IsEnabledMessage(TResult tresult) {
        this.ColorUtils = tresult;
        this.ToggleMessageCompanion = true;
        this.IsEnabledMessage = true;
        IsEnabledMessage();
    }

    public final void ColorUtils(HCaptchaException hCaptchaException) {
        this.FlutterError = hCaptchaException;
        this.ToggleMessageCompanion = false;
        this.IsEnabledMessage = true;
        IsEnabledMessage();
    }
}
