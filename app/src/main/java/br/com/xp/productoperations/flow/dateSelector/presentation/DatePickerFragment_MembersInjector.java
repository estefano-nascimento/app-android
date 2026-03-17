package br.com.xp.productoperations.flow.dateSelector.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DatePickerFragment_MembersInjector implements MembersInjector<DatePickerFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<DaggerViewModelFactory> ColorUtilsCompanion;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((DatePickerFragment) obj);
        if (i3 == 0) {
            int i4 = 98 / 0;
        }
        int i5 = IsEnabledMessage + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private void IsEnabledMessageCompanion(DatePickerFragment datePickerFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            DaggerFragment_MembersInjector.FlutterError(datePickerFragment, this.ColorUtils.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(datePickerFragment, this.ColorUtilsCompanion.get());
        } else {
            DaggerFragment_MembersInjector.FlutterError(datePickerFragment, this.ColorUtils.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(datePickerFragment, this.ColorUtilsCompanion.get());
            int i3 = 81 / 0;
        }
    }
}
