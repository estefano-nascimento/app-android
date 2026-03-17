package br.com.xpinc.acquisition.base.presentation;

import br.com.xpinc.mobile.commons.base.BaseMvvmFragment_MembersInjector;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionBaseStateHandleFragment_Factory implements Factory<AcquisitionBaseStateHandleFragment> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<DispatchingAndroidInjector<Object>> IsEnabledMessage;
    private final Provider<DaggerViewModelFactory> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        AcquisitionBaseStateHandleFragment acquisitionBaseStateHandleFragmentFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 1 / 0;
        }
        return acquisitionBaseStateHandleFragmentFlutterError;
    }

    private AcquisitionBaseStateHandleFragment FlutterError() {
        int i = 2 % 2;
        AcquisitionBaseStateHandleFragment acquisitionBaseStateHandleFragment = new AcquisitionBaseStateHandleFragment();
        DaggerFragment_MembersInjector.FlutterError(acquisitionBaseStateHandleFragment, this.IsEnabledMessage.get());
        BaseMvvmFragment_MembersInjector.ColorUtils(acquisitionBaseStateHandleFragment, this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionBaseStateHandleFragment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
