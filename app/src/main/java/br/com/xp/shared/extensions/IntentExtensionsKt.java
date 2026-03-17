package br.com.xp.shared.extensions;

import android.content.Intent;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroid/os/Parcelable;", "T", "Landroid/content/Intent;", "", Constants.KEY, "requireParcelable", "(Landroid/content/Intent;Ljava/lang/String;)Landroid/os/Parcelable;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class IntentExtensionsKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static final /* synthetic */ <T extends Parcelable> T requireParcelable(Intent intent, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        Intrinsics.checkNotNullParameter(str, "");
        T t = (T) intent.getParcelableExtra(str);
        Intrinsics.checkNotNull(t);
        int i4 = FlutterError + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return t;
    }
}
