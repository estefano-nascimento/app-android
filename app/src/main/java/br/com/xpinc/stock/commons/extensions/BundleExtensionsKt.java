package br.com.xpinc.stock.commons.extensions;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroid/os/Bundle;", "", "p0", "IsEnabledMessageCompanion", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "", "FlutterError", "(Landroid/os/Bundle;Ljava/lang/String;)Z", "", "p1", "IsEnabledMessage", "(Landroid/os/Bundle;Ljava/lang/String;I)I"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BundleExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final String IsEnabledMessageCompanion(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        String string = bundle.getString(str);
        Intrinsics.checkNotNull(string);
        int i4 = ColorUtilsCompanion + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public static final boolean FlutterError(Bundle bundle, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        boolean z = bundle.getBoolean(str);
        int i4 = FlutterError + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public static final int IsEnabledMessage(Bundle bundle, String str, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(bundle, "");
        Intrinsics.checkNotNullParameter(str, "");
        int i5 = bundle.getInt(str, 0);
        int i6 = FlutterError + 83;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }
}
