package com.xpinc.soma.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "Landroid/text/Spanned;", "IsEnabledMessage", "(Ljava/lang/String;)Landroid/text/Spanned;", "Landroid/view/View;", "p0", "p1", "", "FlutterError", "(Ljava/lang/String;Landroid/view/View;Ljava/lang/String;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtentionKt {
    public static final Spanned IsEnabledMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        if (Build.VERSION.SDK_INT < 24) {
            Spanned spannedFromHtml = Html.fromHtml(str);
            Intrinsics.checkNotNull(spannedFromHtml);
            return spannedFromHtml;
        }
        Spanned spannedFromHtml2 = Html.fromHtml(str, 63);
        Intrinsics.checkNotNull(spannedFromHtml2);
        return spannedFromHtml2;
    }

    public static final void FlutterError(String str, View view, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ClipboardManager clipboardManager = (ClipboardManager) view.getContext().getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText(str2, str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
        }
        view.performHapticFeedback(1, 2);
    }
}
