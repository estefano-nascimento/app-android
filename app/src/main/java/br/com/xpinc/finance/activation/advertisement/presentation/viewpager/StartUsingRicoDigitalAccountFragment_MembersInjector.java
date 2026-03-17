package br.com.xpinc.finance.activation.advertisement.presentation.viewpager;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StartUsingRicoDigitalAccountFragment_MembersInjector implements MembersInjector<StartUsingRicoDigitalAccountFragment> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static void IsEnabledMessage(StartUsingRicoDigitalAccountFragment startUsingRicoDigitalAccountFragment, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        startUsingRicoDigitalAccountFragment.runningAppStrategy = iRunningAppStrategy;
        if (i3 != 0) {
            throw null;
        }
    }
}
