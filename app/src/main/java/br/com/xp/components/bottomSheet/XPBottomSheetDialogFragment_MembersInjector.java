package br.com.xp.components.bottomSheet;

import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerDialogFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class XPBottomSheetDialogFragment_MembersInjector implements MembersInjector<XPBottomSheetDialogFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ColorUtils((XPBottomSheetDialogFragment) obj);
        if (i3 == 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private void ColorUtils(XPBottomSheetDialogFragment xPBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            DaggerDialogFragment_MembersInjector.ColorUtils(xPBottomSheetDialogFragment, this.ColorUtils.get());
        } else {
            DaggerDialogFragment_MembersInjector.ColorUtils(xPBottomSheetDialogFragment, this.ColorUtils.get());
            int i3 = 57 / 0;
        }
    }
}
