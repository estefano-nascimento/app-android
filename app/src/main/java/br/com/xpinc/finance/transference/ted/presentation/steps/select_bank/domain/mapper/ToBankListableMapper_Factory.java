package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.mapper;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToBankListableMapper_Factory implements Factory<ToBankListableMapper> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ToBankListableMapper toBankListableMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return toBankListableMapperIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ToBankListableMapper_Factory(Provider<Resources> provider) {
        this.ColorUtils = provider;
    }

    private ToBankListableMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ToBankListableMapper toBankListableMapper = new ToBankListableMapper(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return toBankListableMapper;
        }
        throw null;
    }

    public static ToBankListableMapper_Factory ColorUtilsCompanion(Provider<Resources> provider) {
        int i = 2 % 2;
        ToBankListableMapper_Factory toBankListableMapper_Factory = new ToBankListableMapper_Factory(provider);
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return toBankListableMapper_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
