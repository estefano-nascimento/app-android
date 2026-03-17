package br.com.xp.carteira.di;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.activation.advertisement.presentation.di.StartUsingDigitalAccountNowModuleBuilder_ContributesFragment$advertisement_release;
import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingTheDigitalAccountNowPageFragment;
import dagger.android.AndroidInjector;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDANMB_CF$__StartUsingTheDigitalAccountNowPageFragmentSubcomponentFactory implements StartUsingDigitalAccountNowModuleBuilder_ContributesFragment$advertisement_release.StartUsingTheDigitalAccountNowPageFragmentSubcomponent.Factory {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    final /* synthetic */ DaggerAppComponent.DigitalAccountAdvertisementActivitySubcomponentImpl FlutterError;

    private DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDANMB_CF$__StartUsingTheDigitalAccountNowPageFragmentSubcomponentFactory(DaggerAppComponent.DigitalAccountAdvertisementActivitySubcomponentImpl digitalAccountAdvertisementActivitySubcomponentImpl) {
        this.FlutterError = digitalAccountAdvertisementActivitySubcomponentImpl;
    }

    @Override // dagger.android.AndroidInjector.Factory
    public final /* synthetic */ AndroidInjector<StartUsingTheDigitalAccountNowPageFragment> ColorUtilsCompanion(StartUsingTheDigitalAccountNowPageFragment startUsingTheDigitalAccountNowPageFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StartUsingDigitalAccountNowModuleBuilder_ContributesFragment$advertisement_release.StartUsingTheDigitalAccountNowPageFragmentSubcomponent startUsingTheDigitalAccountNowPageFragmentSubcomponentColorUtils = ColorUtils(startUsingTheDigitalAccountNowPageFragment);
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        int i5 = ColorUtils + 33;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return startUsingTheDigitalAccountNowPageFragmentSubcomponentColorUtils;
    }

    private StartUsingDigitalAccountNowModuleBuilder_ContributesFragment$advertisement_release.StartUsingTheDigitalAccountNowPageFragmentSubcomponent ColorUtils(StartUsingTheDigitalAccountNowPageFragment startUsingTheDigitalAccountNowPageFragment) {
        int i = 2 % 2;
        Preconditions.FlutterError(startUsingTheDigitalAccountNowPageFragment);
        DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDANMB_CF$__StartUsingTheDigitalAccountNowPageFragmentSubcomponentImpl daggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDANMB_CF$__StartUsingTheDigitalAccountNowPageFragmentSubcomponentImpl = new DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDANMB_CF$__StartUsingTheDigitalAccountNowPageFragmentSubcomponentImpl(this.FlutterError);
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
        return daggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDANMB_CF$__StartUsingTheDigitalAccountNowPageFragmentSubcomponentImpl;
    }

    /* synthetic */ DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDANMB_CF$__StartUsingTheDigitalAccountNowPageFragmentSubcomponentFactory(DaggerAppComponent.DigitalAccountAdvertisementActivitySubcomponentImpl digitalAccountAdvertisementActivitySubcomponentImpl, byte b) {
        this(digitalAccountAdvertisementActivitySubcomponentImpl);
    }
}
