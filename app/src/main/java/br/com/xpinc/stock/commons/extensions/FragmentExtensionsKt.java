package br.com.xpinc.stock.commons.extensions;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001c\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u001a'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00040\tj\b\u0012\u0004\u0012\u00020\u0004`\b*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\n\u001a\u0012\u0010\u000b\u001a\u00020\f*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u001c\u0010\r\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u000e\u001a\u001c\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"getViewSize", "Landroid/graphics/Point;", "Landroidx/fragment/app/Fragment;", "requireString", "", Constants.KEY, "default", "requireStringArrayList", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/util/ArrayList;", "requireBoolean", "", "requireInt", "", "requireDouble", "", "commons_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentExtensionsKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ String FlutterError(Fragment fragment, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(fragment, str, "");
        int i4 = ColorUtils + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private static String IsEnabledMessage(Fragment fragment, String str, String str2) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            return str2;
        }
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            String strIsEnabledMessageCompanion = BundleExtensionsKt.IsEnabledMessageCompanion(arguments, str);
            return strIsEnabledMessageCompanion == null ? str2 : strIsEnabledMessageCompanion;
        }
        BundleExtensionsKt.IsEnabledMessageCompanion(arguments, str);
        throw null;
    }

    public static final ArrayList<String> IsEnabledMessageCompanion(Fragment fragment, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        ArrayList<String> stringArrayList = fragment.requireArguments().getStringArrayList(str);
        Intrinsics.checkNotNull(stringArrayList);
        int i4 = FlutterError + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stringArrayList;
    }

    public static final boolean IsEnabledMessage(Fragment fragment, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            int i2 = FlutterError + 35;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return BundleExtensionsKt.FlutterError(arguments, str);
        }
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[PHI: r4
      0x002a: PHI (r4v2 android.os.Bundle) = (r4v1 android.os.Bundle), (r4v6 android.os.Bundle) binds: [B:8:0x0028, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int ColorUtils(androidx.fragment.app.Fragment r4, java.lang.String r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt.ColorUtils
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.os.Bundle r4 = r4.getArguments()
            if (r4 == 0) goto L37
            goto L2a
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.os.Bundle r4 = r4.getArguments()
            if (r4 == 0) goto L37
        L2a:
            int r1 = br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt.ColorUtils
            int r1 = r1 + 123
            int r3 = r1 % 128
            br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt.FlutterError = r3
            int r1 = r1 % r0
            int r2 = br.com.xpinc.stock.commons.extensions.BundleExtensionsKt.IsEnabledMessage(r4, r5, r2)
        L37:
            int r4 = br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt.FlutterError
            int r4 = r4 + 73
            int r5 = r4 % 128
            br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt.ColorUtils = r5
            int r4 = r4 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt.ColorUtils(androidx.fragment.app.Fragment, java.lang.String):int");
    }

    public static /* synthetic */ double ColorUtilsCompanion(Fragment fragment, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        double dIsEnabledMessage = IsEnabledMessage(fragment, str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
        return dIsEnabledMessage;
    }

    public static final double IsEnabledMessage(Fragment fragment, String str, double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i4 = ColorUtils + 87;
        FlutterError = i4 % 128;
        return i4 % 2 == 0 ? arguments.getDouble(str, 1.0d) : arguments.getDouble(str, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }
}
