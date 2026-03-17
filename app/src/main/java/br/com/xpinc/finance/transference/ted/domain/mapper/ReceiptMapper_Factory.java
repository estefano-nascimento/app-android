package br.com.xpinc.finance.transference.ted.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ReceiptMapper_Factory implements Factory<ReceiptMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> ColorUtilsCompanion;
    private final Provider<ITransferenceUsingAgencyAndAccountBuilder> FlutterError;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private ReceiptMapper_Factory(Provider<Resources> provider, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider2, Provider<String> provider3) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
    }

    private ReceiptMapper ColorUtils() {
        int i = 2 % 2;
        ReceiptMapper receiptMapper = new ReceiptMapper(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 43 / 0;
        }
        return receiptMapper;
    }

    public static ReceiptMapper_Factory ColorUtilsCompanion(Provider<Resources> provider, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider2, Provider<String> provider3) {
        int i = 2 % 2;
        ReceiptMapper_Factory receiptMapper_Factory = new ReceiptMapper_Factory(provider, provider2, provider3);
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return receiptMapper_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
