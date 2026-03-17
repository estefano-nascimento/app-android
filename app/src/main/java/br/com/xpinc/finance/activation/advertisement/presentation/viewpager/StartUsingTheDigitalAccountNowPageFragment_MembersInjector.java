package br.com.xpinc.finance.activation.advertisement.presentation.viewpager;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import dagger.MembersInjector;

/* JADX INFO: loaded from: classes3.dex */
public final class StartUsingTheDigitalAccountNowPageFragment_MembersInjector implements MembersInjector<StartUsingTheDigitalAccountNowPageFragment> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static void IsEnabledMessageCompanion(StartUsingTheDigitalAccountNowPageFragment startUsingTheDigitalAccountNowPageFragment, IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        startUsingTheDigitalAccountNowPageFragment.runningAppStrategy = iRunningAppStrategy;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
