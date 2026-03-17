package br.com.xpinc.mobile.commons.network.ip.util;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class IPHelperImpl_Factory implements Factory<IPHelperImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IReporter> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        IPHelperImpl iPHelperImplIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            iPHelperImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 13 / 0;
        } else {
            iPHelperImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return iPHelperImplIsEnabledMessageCompanion;
    }

    private IPHelperImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IPHelperImpl iPHelperImpl = new IPHelperImpl(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return iPHelperImpl;
        }
        throw null;
    }
}
