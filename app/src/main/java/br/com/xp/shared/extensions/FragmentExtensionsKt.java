package br.com.xp.shared.extensions;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a(\u0010\t\u001a\u00028\u0000\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u0006*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a8\u0010\r\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000bj\b\u0012\u0004\u0012\u00028\u0000`\f\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u0006*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "p0", "p1", "IsEnabledMessage", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Parcelable;", "T", Constants.KEY, "requireParcelable", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Landroid/os/Parcelable;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "requireParcelableArrayList", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/util/ArrayList;", "", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;I)I", "", "ColorUtils", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;D)D"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentExtensionsKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private static final void ColorUtils(final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        HandlerUtils.ColorUtils(new Runnable() { // from class: br.com.xp.shared.extensions.FragmentExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FragmentExtensionsKt.$r8$lambda$Lc6PJq6bLWSmyKrZvlERzkkBrcA(function0);
                int i5 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
    }

    private static final Unit ColorUtils() {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unit = Unit.INSTANCE;
            int i3 = 25 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 25 / 0;
        }
    }

    public static /* synthetic */ String IsEnabledMessage$default(Fragment fragment, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 ? (i & 2) != 0 : (i & 2) != 0) {
            int i5 = i3 + 45;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 43 / 0;
            }
            str2 = "";
        }
        String strIsEnabledMessage = IsEnabledMessage(fragment, str, str2);
        int i7 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return strIsEnabledMessage;
    }

    private static String IsEnabledMessage(Fragment fragment, String str, String str2) {
        Bundle arguments;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fragment, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            arguments = fragment.getArguments();
            int i3 = 3 / 0;
            if (arguments == null) {
                return str2;
            }
        } else {
            Intrinsics.checkNotNullParameter(fragment, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            arguments = fragment.getArguments();
            if (arguments == null) {
                return str2;
            }
        }
        String strColorUtilsCompanion = BundleExtensionsKt.ColorUtilsCompanion(arguments, str);
        if (strColorUtilsCompanion != null) {
            return strColorUtilsCompanion;
        }
        int i4 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ int IsEnabledMessageCompanion$default(Fragment fragment, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 2) != 0) {
            int i7 = i4 + 93;
            int i8 = i7 % 128;
            IsEnabledMessage = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 91;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            i = 0;
        }
        return IsEnabledMessageCompanion(fragment, str, i);
    }

    private static int IsEnabledMessageCompanion(Fragment fragment, String str, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            i = BundleExtensionsKt.ColorUtilsCompanion(arguments, str, i);
            int i3 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i;
    }

    public static /* synthetic */ double ColorUtils$default(Fragment fragment, String str, double d, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 ? (i & 2) != 0 : (i & 3) != 0) {
            int i5 = i3 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        return ColorUtils(fragment, str, d);
    }

    private static double ColorUtils(Fragment fragment, String str, double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            return d;
        }
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return arguments.getDouble(str, d);
        }
        arguments.getDouble(str, d);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ <T extends Parcelable> T requireParcelable(Fragment fragment, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle bundleRequireArguments = fragment.requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
        T t = (T) bundleRequireArguments.getParcelable(str);
        Intrinsics.checkNotNull(t);
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return t;
    }

    public static final /* synthetic */ <T extends Parcelable> ArrayList<T> requireParcelableArrayList(Fragment fragment, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        Bundle bundleRequireArguments = fragment.requireArguments();
        Intrinsics.checkNotNullExpressionValue(bundleRequireArguments, "");
        ArrayList<T> parcelableArrayList = bundleRequireArguments.getParcelableArrayList(str);
        Intrinsics.checkNotNull(parcelableArrayList);
        int i4 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return parcelableArrayList;
    }

    public static /* synthetic */ void $r8$lambda$rAfozL1qZAGU4WU9dfBty2AMnok() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$gFzh4XdATWmhNHfBDZ3F6gX9SAY(Throwable th) {
        Unit unitColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unitColorUtils = ColorUtils();
            int i3 = 82 / 0;
        } else {
            unitColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    /* JADX INFO: renamed from: $r8$lambda$Vwbxj2-fYG38OOc1TDHk8mm9oIQ, reason: not valid java name */
    public static /* synthetic */ void m408$r8$lambda$Vwbxj2fYG38OOc1TDHk8mm9oIQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$MWnCNkehjxYznmgeIR_JoyGwwFo(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$Lc6PJq6bLWSmyKrZvlERzkkBrcA(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0);
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
