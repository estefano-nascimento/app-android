package br.com.xpinc.commons.exceptionhandler.handler;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ExceptionHandlerImpl_Factory implements Factory<ExceptionHandlerImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<IReporter> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ExceptionHandlerImpl FlutterError() {
        int i = 2 % 2;
        ExceptionHandlerImpl exceptionHandlerImpl = new ExceptionHandlerImpl(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return exceptionHandlerImpl;
    }
}
