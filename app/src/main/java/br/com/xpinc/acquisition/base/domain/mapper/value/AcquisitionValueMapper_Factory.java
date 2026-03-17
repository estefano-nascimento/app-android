package br.com.xpinc.acquisition.base.domain.mapper.value;

import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionValueMapper_Factory implements Factory<AcquisitionValueMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<CommonsNumberFormatter> FlutterError;
    private final Provider<CommonsNumberFormatter> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        AcquisitionValueMapper acquisitionValueMapperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return acquisitionValueMapperIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private AcquisitionValueMapper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AcquisitionValueMapper acquisitionValueMapper = new AcquisitionValueMapper(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionValueMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
