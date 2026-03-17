package br.com.xp.productoperations.flow.valueSelector.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ValuePickerFragment_MembersInjector implements MembersInjector<ValuePickerFragment> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<DispatchingAndroidInjector<Object>> FlutterError;
    private final Provider<DaggerViewModelFactory> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((ValuePickerFragment) obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessageCompanion(ValuePickerFragment valuePickerFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            DaggerFragment_MembersInjector.FlutterError(valuePickerFragment, this.FlutterError.get());
            BaseMvvmFragment_MembersInjector.ColorUtils(valuePickerFragment, this.IsEnabledMessage.get());
            obj.hashCode();
            throw null;
        }
        DaggerFragment_MembersInjector.FlutterError(valuePickerFragment, this.FlutterError.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(valuePickerFragment, this.IsEnabledMessage.get());
        int i3 = ColorUtils + 105;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
