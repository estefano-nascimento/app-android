package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ReceiptBuilder_Factory implements Factory<ReceiptBuilder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<String> ColorUtils;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        ReceiptBuilder receiptBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return receiptBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ReceiptBuilder IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ReceiptBuilder receiptBuilder = new ReceiptBuilder(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return receiptBuilder;
    }
}
