package br.com.xp.selectionfilter;

import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerDialogFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SelectionView_MembersInjector implements MembersInjector<SelectionView> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessageCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion((SelectionView) obj);
        int i4 = IsEnabledMessage + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion(SelectionView selectionView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DaggerDialogFragment_MembersInjector.ColorUtils(selectionView, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
