package br.com.xp.shared.legacy.extensions;

import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import br.com.xp.shared.legacy.extensions.TransitionAnimation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aK\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00052\b\b\u0002\u0010\u0004\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u000f\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0011"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "", "p0", "Landroidx/fragment/app/Fragment;", "p1", "", "p2", "", "p3", "Lbr/com/xp/shared/legacy/extensions/TransitionAnimation;", "p4", "p5", "", "FlutterError", "(Landroidx/fragment/app/FragmentManager;ILandroidx/fragment/app/Fragment;Ljava/lang/String;ZLbr/com/xp/shared/legacy/extensions/TransitionAnimation;Z)V", "ColorUtilsCompanion", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lbr/com/xp/shared/legacy/extensions/TransitionAnimation;)V", "(Landroidx/fragment/app/FragmentManager;ILandroidx/fragment/app/Fragment;Ljava/lang/String;ZLbr/com/xp/shared/legacy/extensions/TransitionAnimation;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentManagerExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static /* synthetic */ void FlutterError$default(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, boolean z2, int i2, Object obj) {
        TransitionAnimation transitionAnimation2;
        boolean z3;
        int i3 = 2 % 2;
        String str2 = (i2 & 4) != 0 ? null : str;
        boolean z4 = (i2 & 8) != 0 ? false : z;
        if ((i2 & 16) != 0) {
            int i4 = ColorUtilsCompanion + 41;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                TransitionAnimation.NoAnim noAnim = TransitionAnimation.NoAnim.INSTANCE;
                throw null;
            }
            transitionAnimation2 = TransitionAnimation.NoAnim.INSTANCE;
        } else {
            transitionAnimation2 = transitionAnimation;
        }
        if ((i2 & 32) != 0) {
            int i5 = ColorUtilsCompanion + 1;
            FlutterError = i5 % 128;
            z3 = i5 % 2 != 0;
        } else {
            z3 = z2;
        }
        FlutterError(fragmentManager, i, fragment, str2, z4, transitionAnimation2, z3);
    }

    private static void FlutterError(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, boolean z2) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        int iColorUtils = transitionAnimation.ColorUtils();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessageCompanion;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iFlutterError;
        backStackRecord.ICustomTabsCallback = iColorUtils;
        backStackRecord._BOUNDARY = iColorUtilsCompanion;
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        backStackRecord.ColorUtils(i, fragment, str, 2);
        if (z) {
            int i3 = FlutterError + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (!backStackRecord.ToggleMessage) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            backStackRecord.ColorUtils = true;
            backStackRecord.ArtificialStackFrames = str;
            int i5 = FlutterError + 85;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if (z2) {
            backStackRecord.IsEnabledMessageCompanion();
        } else {
            backStackRecord.FlutterError();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion$default(FragmentManager fragmentManager, String str, TransitionAnimation transitionAnimation, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 63;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 2) != 0) {
            int i6 = i4 + 53;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                transitionAnimation = TransitionAnimation.NoAnim.INSTANCE;
                int i7 = 50 / 0;
            } else {
                transitionAnimation = TransitionAnimation.NoAnim.INSTANCE;
            }
            int i8 = ColorUtilsCompanion + 11;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        ColorUtilsCompanion(fragmentManager, str, transitionAnimation);
    }

    private static void ColorUtilsCompanion(FragmentManager fragmentManager, String str, TransitionAnimation transitionAnimation) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        int iColorUtils = transitionAnimation.ColorUtils();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessageCompanion;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iFlutterError;
        backStackRecord.ICustomTabsCallback = iColorUtils;
        backStackRecord._BOUNDARY = iColorUtilsCompanion;
        if (fragmentFindFragmentByTag != null) {
            int i2 = FlutterError + 9;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                backStackRecord.ColorUtils(fragmentFindFragmentByTag).FlutterError();
                int i3 = 17 / 0;
            } else {
                backStackRecord.ColorUtils(fragmentFindFragmentByTag).FlutterError();
            }
        }
        int i4 = FlutterError + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion$default(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 4) != 0) {
            int i4 = FlutterError + 23;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = null;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            int i6 = FlutterError + 93;
            ColorUtilsCompanion = i6 % 128;
            z = i6 % 2 == 0;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            transitionAnimation = TransitionAnimation.NoAnim.INSTANCE;
        }
        ColorUtilsCompanion(fragmentManager, i, fragment, str2, z2, transitionAnimation);
    }

    private static void ColorUtilsCompanion(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        int iColorUtils = transitionAnimation.ColorUtils();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessageCompanion;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iFlutterError;
        backStackRecord.ICustomTabsCallback = iColorUtils;
        backStackRecord._BOUNDARY = iColorUtilsCompanion;
        backStackRecord.ColorUtils(i, fragment, str, 1);
        if (z) {
            int i3 = FlutterError + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (!backStackRecord.ToggleMessage) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            int i5 = FlutterError + 113;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            backStackRecord.ColorUtils = true;
            backStackRecord.ArtificialStackFrames = str;
        }
        backStackRecord.FlutterError();
    }
}
