package br.com.xpinc.mobile.commons.extensions;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/appcompat/app/AppCompatActivity;", "", "p0", "", "FlutterError", "(Landroidx/appcompat/app/AppCompatActivity;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ActivityExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final void FlutterError(AppCompatActivity appCompatActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        appCompatActivity.startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), 1277);
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }
}
