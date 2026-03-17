package br.com.xp.carteira.di;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.activation.advertisement.di.StartUsingDigitalAccountRicoNowModuleBuilder_ContributesFragment$advertisement_release;
import br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingRicoDigitalAccountFragment;
import dagger.android.AndroidInjector;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDARNMB_CF$__StartUsingRicoDigitalAccountFragmentSubcomponentFactory implements StartUsingDigitalAccountRicoNowModuleBuilder_ContributesFragment$advertisement_release.StartUsingRicoDigitalAccountFragmentSubcomponent.Factory {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ DaggerAppComponent.DigitalAccountAdvertisementActivitySubcomponentImpl IsEnabledMessage;

    private DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDARNMB_CF$__StartUsingRicoDigitalAccountFragmentSubcomponentFactory(DaggerAppComponent.DigitalAccountAdvertisementActivitySubcomponentImpl digitalAccountAdvertisementActivitySubcomponentImpl) {
        this.IsEnabledMessage = digitalAccountAdvertisementActivitySubcomponentImpl;
    }

    @Override // dagger.android.AndroidInjector.Factory
    public final /* synthetic */ AndroidInjector<StartUsingRicoDigitalAccountFragment> ColorUtilsCompanion(StartUsingRicoDigitalAccountFragment startUsingRicoDigitalAccountFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StartUsingDigitalAccountRicoNowModuleBuilder_ContributesFragment$advertisement_release.StartUsingRicoDigitalAccountFragmentSubcomponent startUsingRicoDigitalAccountFragmentSubcomponentIsEnabledMessage = IsEnabledMessage(startUsingRicoDigitalAccountFragment);
        int i4 = ColorUtils + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return startUsingRicoDigitalAccountFragmentSubcomponentIsEnabledMessage;
    }

    private StartUsingDigitalAccountRicoNowModuleBuilder_ContributesFragment$advertisement_release.StartUsingRicoDigitalAccountFragmentSubcomponent IsEnabledMessage(StartUsingRicoDigitalAccountFragment startUsingRicoDigitalAccountFragment) {
        int i = 2 % 2;
        Preconditions.FlutterError(startUsingRicoDigitalAccountFragment);
        DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDARNMB_CF$__StartUsingRicoDigitalAccountFragmentSubcomponentImpl daggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDARNMB_CF$__StartUsingRicoDigitalAccountFragmentSubcomponentImpl = new DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDARNMB_CF$__StartUsingRicoDigitalAccountFragmentSubcomponentImpl(this.IsEnabledMessage);
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return daggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDARNMB_CF$__StartUsingRicoDigitalAccountFragmentSubcomponentImpl;
    }

    /* synthetic */ DaggerAppComponent$DigitalAccountAdvertisementActivitySubcomponentImpl$SUDARNMB_CF$__StartUsingRicoDigitalAccountFragmentSubcomponentFactory(DaggerAppComponent.DigitalAccountAdvertisementActivitySubcomponentImpl digitalAccountAdvertisementActivitySubcomponentImpl, byte b) {
        this(digitalAccountAdvertisementActivitySubcomponentImpl);
    }
}
