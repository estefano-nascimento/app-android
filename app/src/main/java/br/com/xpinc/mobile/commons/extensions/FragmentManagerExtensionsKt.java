package br.com.xpinc.mobile.commons.extensions;

import android.view.View;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.commons.extensions.TransitionAnimation;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aD\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n\u001a\u001c\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a:\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f\u001a\n\u0010\u0010\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0011\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0012"}, d2 = {"replace", "", "Landroidx/fragment/app/FragmentManager;", "id", "", "fragment", "Landroidx/fragment/app/Fragment;", "tag", "", "addStack", "", "transitionAnimation", "Lbr/com/xpinc/mobile/commons/extensions/TransitionAnimation;", "commitAllow", "removeCurrent", ProductAction.ACTION_ADD, "clearBackStack", "setupFragmentForAccessibility", "extensions_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FragmentManagerExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ void ColorUtilsCompanion(FragmentManager fragmentManager, int i, Fragment fragment, String str) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion(fragmentManager, i, fragment, str, false, TransitionAnimation.NoAnim.INSTANCE, false);
        int i5 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static void ColorUtilsCompanion(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation, boolean z2) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iColorUtils = transitionAnimation.ColorUtils();
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        int iIsEnabledMessage = transitionAnimation.IsEnabledMessage();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iColorUtils;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iIsEnabledMessageCompanion;
        backStackRecord.ICustomTabsCallback = iFlutterError;
        backStackRecord._BOUNDARY = iIsEnabledMessage;
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        int i3 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        backStackRecord.ColorUtils(i, fragment, str, 2);
        int i5 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        backStackRecord.FlutterError();
    }

    public static /* synthetic */ void IsEnabledMessage(FragmentManager fragmentManager, int i, Fragment fragment, String str) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage(fragmentManager, i, fragment, str, false, TransitionAnimation.NoAnim.INSTANCE);
        int i5 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static void IsEnabledMessage(FragmentManager fragmentManager, int i, Fragment fragment, String str, boolean z, TransitionAnimation transitionAnimation) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(transitionAnimation, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        int iColorUtils = transitionAnimation.ColorUtils();
        int iIsEnabledMessageCompanion = transitionAnimation.IsEnabledMessageCompanion();
        int iFlutterError = transitionAnimation.FlutterError();
        int iIsEnabledMessage = transitionAnimation.IsEnabledMessage();
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = iColorUtils;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = iIsEnabledMessageCompanion;
        backStackRecord.ICustomTabsCallback = iFlutterError;
        backStackRecord._BOUNDARY = iIsEnabledMessage;
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag == null) {
            int i3 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i3 % 128;
            backStackRecord.ColorUtils(i, fragment, str, i3 % 2 == 0 ? 0 : 1);
        } else {
            backStackRecord.ColorUtilsCompanion(fragmentFindFragmentByTag);
        }
        backStackRecord.FlutterError();
    }

    private static final void ColorUtilsCompanion(FragmentManager fragmentManager) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        List<Fragment> listColorUtilsCompanion = fragmentManager.ToggleMessage.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(listColorUtilsCompanion, "");
        ListIterator<Fragment> listIterator = listColorUtilsCompanion.listIterator(listColorUtilsCompanion.size());
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        while (listIterator.hasPrevious()) {
            Fragment fragmentPrevious = listIterator.previous();
            if (fragmentPrevious.getView() != null) {
                int i4 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                for (Fragment fragment : fragmentManager.ToggleMessage.ColorUtilsCompanion()) {
                    int i6 = ColorUtilsCompanion + 37;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    if (Intrinsics.areEqual(fragment, fragmentPrevious)) {
                        int i8 = ColorUtilsCompanion + 3;
                        IsEnabledMessage = i8 % 128;
                        int i9 = i8 % 2;
                        View view = fragment.getView();
                        if (view != null) {
                            int i10 = IsEnabledMessage + 35;
                            ColorUtilsCompanion = i10 % 128;
                            int i11 = i10 % 2;
                            view.setImportantForAccessibility(1);
                        }
                    } else {
                        View view2 = fragment.getView();
                        if (view2 != null) {
                            view2.setImportantForAccessibility(4);
                        }
                    }
                }
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public static /* synthetic */ void ColorUtils(FragmentManager fragmentManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(fragmentManager);
        if (i3 != 0) {
            throw null;
        }
    }
}
