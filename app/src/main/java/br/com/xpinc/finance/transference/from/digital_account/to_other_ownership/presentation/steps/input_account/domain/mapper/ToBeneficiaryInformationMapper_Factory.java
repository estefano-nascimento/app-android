package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.mapper;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ToBeneficiaryInformationMapper_Factory implements Factory<ToBeneficiaryInformationMapper> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ToBeneficiaryInformationMapper_Factory(Provider<Resources> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private ToBeneficiaryInformationMapper IsEnabledMessage() {
        int i = 2 % 2;
        ToBeneficiaryInformationMapper toBeneficiaryInformationMapper = new ToBeneficiaryInformationMapper(this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return toBeneficiaryInformationMapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ToBeneficiaryInformationMapper_Factory ColorUtils(Provider<Resources> provider) {
        int i = 2 % 2;
        ToBeneficiaryInformationMapper_Factory toBeneficiaryInformationMapper_Factory = new ToBeneficiaryInformationMapper_Factory(provider);
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return toBeneficiaryInformationMapper_Factory;
    }
}
