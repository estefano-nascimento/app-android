package com.xpinc.soma.utils;

import android.widget.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/widget/TextView;", "", "p0", "", "IsEnabledMessageCompanion", "(Landroid/widget/TextView;Ljava/lang/CharSequence;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextViewExtensionKt {
    public static final void IsEnabledMessageCompanion(final TextView textView, final CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "");
        ViewExtentionKt.FlutterError(textView, true ^ (charSequence == null || StringsKt.isBlank(charSequence)), new Function0() { // from class: com.xpinc.soma.utils.TextViewExtensionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextViewExtensionKt.ColorUtilsCompanion(textView, charSequence);
            }
        }, 4);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "");
        textView.setText(charSequence);
        return Unit.INSTANCE;
    }
}
