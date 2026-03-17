package br.com.xp.productoperations.suitability.presentation;

import br.com.xp.productoperations.suitability.domain.SuitabilityChangeContract;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.DaggerFragment_MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SuitabilityFragment_MembersInjector implements MembersInjector<SuitabilityFragment> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<DispatchingAndroidInjector<Object>> ColorUtils;
    private final Provider<SuitabilityChangeContract.IPresenter> IsEnabledMessage;

    public final /* synthetic */ void injectMembers(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion((SuitabilityFragment) obj);
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessageCompanion(SuitabilityFragment suitabilityFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DaggerFragment_MembersInjector.FlutterError(suitabilityFragment, this.ColorUtils.get());
        IsEnabledMessage(suitabilityFragment, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static void IsEnabledMessage(SuitabilityFragment suitabilityFragment, SuitabilityChangeContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        suitabilityFragment.presenter = iPresenter;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
    }
}
