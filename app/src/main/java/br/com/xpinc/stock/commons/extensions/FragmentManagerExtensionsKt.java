package br.com.xpinc.stock.commons.extensions;

import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.stock.commons.extensions.TransitionAnimation;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aF\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\nH\u0007\u001a:\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f¨\u0006\u000f"}, d2 = {"replace", "", "Landroidx/fragment/app/FragmentManager;", "id", "", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "", "addStack", "", "transitionAnimation", "Lbr/com/xpinc/stock/commons/extensions/TransitionAnimation;", "commitAllow", ProductAction.ACTION_ADD, "commons_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentManagerExtensionsKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static /* synthetic */ void FlutterError(FragmentManager fragmentManager, int i, Fragment fragment, String str, TransitionAnimation transitionAnimation, int i2) {
        int i3 = 2 % 2;
        int i4 = ColorUtils;
        int i5 = i4 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0 ? (i2 & 4) != 0 : (i2 & 4) != 0) {
            int i6 = i4 + 61;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 5 % 3;
            }
            str = null;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            int i8 = ColorUtilsCompanion + 73;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            transitionAnimation = TransitionAnimation.NoAnim.INSTANCE;
        }
        ColorUtils(fragmentManager, i, fragment, str2, false, transitionAnimation, false);
    }

    @Deprecated(message = "Use extensions from Commons Lib")
    private static void ColorUtils(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, boolean z2) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        int iColorUtils = transitionAnimation.ColorUtils();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessageCompanion;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iFlutterError;
        backStackRecord.ICustomTabsCallback = iColorUtilsCompanion;
        backStackRecord._BOUNDARY = iColorUtils;
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        int i3 = ColorUtilsCompanion + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            backStackRecord.ColorUtils(i, fragment, str, 3);
        } else {
            backStackRecord.ColorUtils(i, fragment, str, 2);
        }
        int i4 = ColorUtilsCompanion + 97;
        int i5 = i4 % 128;
        ColorUtils = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 67;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        backStackRecord.FlutterError();
        if (i8 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final void IsEnabledMessageCompanion(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        int iColorUtilsCompanion = transitionAnimation.ColorUtilsCompanion();
        int iColorUtils = transitionAnimation.ColorUtils();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iIsEnabledMessageCompanion;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iFlutterError;
        backStackRecord.ICustomTabsCallback = iColorUtilsCompanion;
        backStackRecord._BOUNDARY = iColorUtils;
        backStackRecord.ColorUtils(i, fragment, str, 1);
        if (z) {
            if (!backStackRecord.ToggleMessage) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            int i3 = ColorUtils + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            backStackRecord.ColorUtils = true;
            backStackRecord.ArtificialStackFrames = str;
            int i5 = ColorUtilsCompanion + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        backStackRecord.FlutterError();
    }
}
