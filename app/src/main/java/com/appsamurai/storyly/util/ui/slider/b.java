package com.appsamurai.storyly.util.ui.slider;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.emoji2.text.EmojiCompat;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static final d a(Context context, String str, float f, Float f2) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        d dVar = new d(context, context.getResources().getDisplayMetrics().widthPixels);
        SpannableString spannableString = new SpannableString(EmojiCompat.IsEnabledMessageCompanion().ColorUtilsCompanion(str));
        Intrinsics.checkNotNullParameter(spannableString, "");
        Spannable spannable = dVar.c;
        if (spannable == null || !Intrinsics.areEqual(spannable, spannableString)) {
            dVar.c = spannableString;
            dVar.a();
            dVar.invalidateSelf();
        }
        dVar.b.setTextSize(f);
        dVar.a();
        dVar.invalidateSelf();
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            if (fFloatValue > -30.0f && fFloatValue < 30.0f) {
                dVar.j = fFloatValue;
                dVar.a();
                dVar.invalidateSelf();
            }
        }
        return dVar;
    }
}
