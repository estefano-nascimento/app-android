package br.com.xp.shared.extensions;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.microsoft.appcenter.utils.HandlerUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a(\u0010\u0005\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroid/os/Parcelable;", "T", "Landroid/app/Activity;", "", Constants.KEY, "requireParcelable", "(Landroid/app/Activity;Ljava/lang/String;)Landroid/os/Parcelable;", "Landroidx/fragment/app/FragmentActivity;", "", "ColorUtilsCompanion", "(Landroidx/fragment/app/FragmentActivity;)Z"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ActivityExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    private static final void FlutterError(Activity activity, final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(function0, "");
        activity.runOnUiThread(new Runnable() { // from class: br.com.xp.shared.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ActivityExtensionsKt.$r8$lambda$GxmdOYQbFw_OFnLvr8MQTnpZ2TQ(function0);
                int i5 = IsEnabledMessageCompanion + 45;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessage(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } else {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            int i3 = 20 / 0;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 93 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        HandlerUtils.ColorUtils(new Runnable() { // from class: br.com.xp.shared.extensions.ActivityExtensionsKt$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 59;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ActivityExtensionsKt.$r8$lambda$YR6usZDEJVbDulfP5NYlNxLpBoY(function0);
                int i5 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void FlutterError(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = FlutterError + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
    }

    private static final Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = FlutterError + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 67 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
    }

    public static final boolean ColorUtilsCompanion(FragmentActivity fragmentActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentActivity, "");
        if (!fragmentActivity.isFinishing()) {
            int i2 = ColorUtilsCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (!fragmentActivity.getSupportFragmentManager().WakelockPlusApiCompanion) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                if (!supportFragmentManager.ICustomTabsCallbackStub && !supportFragmentManager.ICustomTabsCallbackStubProxy) {
                    int i4 = ColorUtilsCompanion + 97;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return true;
                }
            }
        }
        int i6 = FlutterError + 47;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 5 % 4;
        }
        return false;
    }

    public static final /* synthetic */ <T extends Parcelable> T requireParcelable(Activity activity, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "");
            Intrinsics.checkNotNull(intent.getParcelableExtra(str));
            throw null;
        }
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intent intent2 = activity.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "");
        T t = (T) intent2.getParcelableExtra(str);
        Intrinsics.checkNotNull(t);
        int i3 = FlutterError + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 98 / 0;
        }
        return t;
    }

    public static /* synthetic */ void $r8$lambda$pdTAirn63ZWY3nGTCTnKmT5_Yzk(Activity activity, Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(activity, function0);
        int i4 = FlutterError + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$dAceOGD2jMaYXSTRhTUgmJfW6GI() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void $r8$lambda$YR6usZDEJVbDulfP5NYlNxLpBoY(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0);
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        int i5 = FlutterError + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$TeVGjyGOqR6L0Tc_-N90q2S-2iY, reason: not valid java name */
    public static /* synthetic */ Unit m407$r8$lambda$TeVGjyGOqR6L0Tc_N90q2S2iY(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$SOiAtXcTN0cUe9TYVDpKR6LI_ZI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        int i5 = ColorUtilsCompanion + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void $r8$lambda$S2pgzyWHV4udXSzIcqTAdv0zuog(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$LFEZwgk0l1RltwShJMf01pAGMnw() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$GxmdOYQbFw_OFnLvr8MQTnpZ2TQ(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function0);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$CMfcU1b9Otl9Ossz9M5zdH-NOxA, reason: not valid java name */
    public static /* synthetic */ void m406$r8$lambda$CMfcU1b9Otl9Ossz9M5zdHNOxA(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0);
        int i4 = ColorUtilsCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$1kCtiLNISO1vBCoTB32jjZv5hsc(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
