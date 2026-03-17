package br.com.xp.shared.legacy.extensions;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.microsoft.appcenter.utils.HandlerUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a(\u0010\t\u001a\u00028\u0000\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u0006*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\r\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000bj\b\u0012\u0004\u0012\u00028\u0000`\f\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u0006*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0010\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0013"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "p0", "p1", "ColorUtils", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Parcelable;", "T", Constants.KEY, "requireParcelable", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroid/os/Parcelable;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "requireParcelableArrayList", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/util/ArrayList;", "", "ColorUtilsCompanion", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;I)I", "", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;D)D"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentExtensionsKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    private static final void ColorUtils(final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        HandlerUtils.ColorUtils(new Runnable() { // from class: br.com.xp.shared.legacy.extensions.FragmentExtensionsKt$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FragmentExtensionsKt.m417$r8$lambda$vaKOtbqTJGdcMALIae2Zx9FQPo(function0);
                int i5 = FlutterError + 5;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } else {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 92 / 0;
        }
        return unit2;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ String ColorUtils$default(Fragment fragment, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 2) != 0) {
            int i6 = i3 + 29;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 89;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            str2 = "";
        }
        return ColorUtils(fragment, str, str2);
    }

    private static String ColorUtils(Fragment fragment, String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Bundle arguments = fragment.getArguments();
        Object obj = null;
        if (arguments != null) {
            String strIsEnabledMessage = BundleExtensionsKt.IsEnabledMessage(arguments, str);
            if (strIsEnabledMessage == null) {
                int i2 = ColorUtilsCompanion + 63;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
            } else {
                str2 = strIsEnabledMessage;
            }
        }
        int i3 = ColorUtilsCompanion + 15;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return str2;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ int ColorUtilsCompanion$default(Fragment fragment, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int iColorUtilsCompanion = ColorUtilsCompanion(fragment, str, i);
        int i6 = ColorUtilsCompanion + 93;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 33 / 0;
        }
        return iColorUtilsCompanion;
    }

    private static int ColorUtilsCompanion(Fragment fragment, String str, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            return i;
        }
        int i5 = ColorUtils + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return BundleExtensionsKt.ColorUtilsCompanion(arguments, str, i);
        }
        BundleExtensionsKt.ColorUtilsCompanion(arguments, str, i);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ double ColorUtilsCompanion$default(Fragment fragment, String str, double d, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        double dColorUtilsCompanion = ColorUtilsCompanion(fragment, str, d);
        int i5 = ColorUtilsCompanion + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return dColorUtilsCompanion;
    }

    private static double ColorUtilsCompanion(Fragment fragment, String str, double d) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fragment, "");
            Intrinsics.checkNotNullParameter(str, "");
            fragment.getArguments();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            return d;
        }
        double d2 = arguments.getDouble(str, d);
        int i3 = ColorUtils + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return d2;
    }

    public static final /* synthetic */ <T extends Parcelable> T requireParcelable(Fragment fragment, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fragment, "");
            Intrinsics.checkNotNullParameter(str, "");
            Bundle bundleRequireArguments = fragment.requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
            Intrinsics.checkNotNull(bundleRequireArguments.getParcelable(str));
            throw null;
        }
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle bundleRequireArguments2 = fragment.requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments2, "");
        T t = (T) bundleRequireArguments2.getParcelable(str);
        Intrinsics.checkNotNull(t);
        int i3 = ColorUtilsCompanion + 43;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 42 / 0;
        }
        return t;
    }

    public static final /* synthetic */ <T extends Parcelable> ArrayList<T> requireParcelableArrayList(Fragment fragment, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle bundleRequireArguments = fragment.requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
        ArrayList<T> parcelableArrayList = bundleRequireArguments.getParcelableArrayList(str);
        Intrinsics.checkNotNull(parcelableArrayList);
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return parcelableArrayList;
    }

    /* JADX INFO: renamed from: $r8$lambda$vaK-OtbqTJGdcMALIae2Zx9FQPo, reason: not valid java name */
    public static /* synthetic */ void m417$r8$lambda$vaKOtbqTJGdcMALIae2Zx9FQPo(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function0);
        int i4 = ColorUtilsCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$cMidS_IgDt51bE3q0c881pGwdAQ() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void $r8$lambda$Ny7gvYpvYwDj7m012_gdBmNIOcg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$A66o7AIkf0D7ktx9qry5AoBem5g(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0);
        if (i3 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$7z1zjUU-cyikuzCM9Kwmr7I6Oak, reason: not valid java name */
    public static /* synthetic */ Unit m416$r8$lambda$7z1zjUUcyikuzCM9Kwmr7I6Oak(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils();
        int i4 = ColorUtils + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return unitColorUtils;
    }
}
