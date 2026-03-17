package br.com.xp.shared.extensions;

import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import br.com.xp.shared.extensions.TransitionAnimation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aK\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u000f\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0011"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "", "p0", "Landroidx/fragment/app/Fragment;", "p1", "", "p2", "", "p3", "Lbr/com/xp/shared/extensions/TransitionAnimation;", "p4", "p5", "", "ColorUtilsCompanion", "(Landroidx/fragment/app/FragmentManager;ILandroidx/fragment/app/Fragment;Ljava/lang/String;ZLbr/com/xp/shared/extensions/TransitionAnimation;Z)V", "IsEnabledMessageCompanion", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lbr/com/xp/shared/extensions/TransitionAnimation;)V", "(Landroidx/fragment/app/FragmentManager;ILandroidx/fragment/app/Fragment;Ljava/lang/String;ZLbr/com/xp/shared/extensions/TransitionAnimation;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentManagerExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ void ColorUtilsCompanion$default(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, boolean z2, int i2, Object obj) {
        boolean z3;
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 4) != 0) {
            int i7 = i4 + 9;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str = null;
        }
        String str2 = str;
        boolean z4 = (i2 & 8) != 0 ? false : z;
        if ((i2 & 16) != 0) {
            transitionAnimation = TransitionAnimation.NoAnim.INSTANCE;
        }
        TransitionAnimation transitionAnimation2 = transitionAnimation;
        if ((i2 & 32) != 0) {
            int i9 = FlutterError + 55;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            z3 = false;
        } else {
            z3 = z2;
        }
        ColorUtilsCompanion(fragmentManager, i, fragment, str2, z4, transitionAnimation2, z3);
    }

    private static void ColorUtilsCompanion(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, boolean z2) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iColorUtils = transitionAnimation.ColorUtils();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iColorUtils;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iColorUtilsCompanion;
        backStackRecord.ICustomTabsCallback = iIsEnabledMessageCompanion;
        backStackRecord._BOUNDARY = iFlutterError;
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        backStackRecord.ColorUtils(i, fragment, str, 2);
        int i3 = FlutterError + 71;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (z) {
            if (!backStackRecord.ToggleMessage) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            int i4 = IsEnabledMessageCompanion + 21;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            backStackRecord.ColorUtils = true;
            backStackRecord.ArtificialStackFrames = str;
        }
        if (z2) {
            backStackRecord.IsEnabledMessageCompanion();
        } else {
            backStackRecord.FlutterError();
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion$default(FragmentManager fragmentManager, String str, TransitionAnimation transitionAnimation, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 65;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 2) != 0 : (i & 2) != 0) {
            int i5 = i3 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                TransitionAnimation.NoAnim noAnim = TransitionAnimation.NoAnim.INSTANCE;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            transitionAnimation = TransitionAnimation.NoAnim.INSTANCE;
        }
        IsEnabledMessageCompanion(fragmentManager, str, transitionAnimation);
    }

    private static void IsEnabledMessageCompanion(FragmentManager fragmentManager, String str, TransitionAnimation transitionAnimation) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iColorUtils = transitionAnimation.ColorUtils();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iColorUtils;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iColorUtilsCompanion;
        backStackRecord.ICustomTabsCallback = iIsEnabledMessageCompanion;
        backStackRecord._BOUNDARY = iFlutterError;
        if (fragmentFindFragmentByTag != null) {
            int i2 = FlutterError + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            backStackRecord.ColorUtils(fragmentFindFragmentByTag).FlutterError();
            int i4 = IsEnabledMessageCompanion + 57;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion$default(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, int i2, Object obj) {
        String str2;
        int i3 = 2 % 2;
        if ((i2 & 4) != 0) {
            int i4 = FlutterError + 87;
            IsEnabledMessageCompanion = i4 % 128;
            Object obj2 = null;
            if (i4 % 2 == 0) {
                obj2.hashCode();
                throw null;
            }
            str2 = null;
        } else {
            str2 = str;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            int i5 = FlutterError + 117;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            transitionAnimation = TransitionAnimation.NoAnim.INSTANCE;
        }
        IsEnabledMessageCompanion(fragmentManager, i, fragment, str2, z2, transitionAnimation);
        int i7 = FlutterError + 71;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    private static void IsEnabledMessageCompanion(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iColorUtils = transitionAnimation.ColorUtils();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iColorUtils;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iColorUtilsCompanion;
        backStackRecord.ICustomTabsCallback = iIsEnabledMessageCompanion;
        backStackRecord._BOUNDARY = iFlutterError;
        backStackRecord.ColorUtils(i, fragment, str, 1);
        if (z) {
            if (!backStackRecord.ToggleMessage) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            int i3 = FlutterError + 85;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                backStackRecord.ColorUtils = false;
                backStackRecord.ArtificialStackFrames = str;
            } else {
                backStackRecord.ColorUtils = true;
                backStackRecord.ArtificialStackFrames = str;
            }
        }
        backStackRecord.FlutterError();
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
