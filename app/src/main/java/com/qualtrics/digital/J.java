package com.qualtrics.digital;

import android.content.Context;
import android.webkit.JavascriptInterface;

/* JADX INFO: loaded from: classes10.dex */
class J {
    Context a;
    QualtricsSurveyFragment b;
    boolean c;

    J(Context context, QualtricsSurveyFragment qualtricsSurveyFragment, boolean z) {
        this.a = context;
        this.b = qualtricsSurveyFragment;
        this.c = z;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        if (str == null || !str.startsWith("SV_")) {
            return;
        }
        Qualtrics.instance().properties.c(str);
        if (this.c) {
            this.b.getActivity().finish();
        }
    }

    @JavascriptInterface
    public void recordPayload(String str, String str2, String str3) {
        this.b.webRequestBody = str3;
    }
}
