package br.com.xpinc.finance.loading.data.datasource;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ExperienceDataSource$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ ExperienceDataSource IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExperienceDataSource experienceDataSource = this.IsEnabledMessage;
        Boolean bool = (Boolean) obj;
        if (i3 == 0) {
            return ExperienceDataSource.IsEnabledMessageCompanion(experienceDataSource, bool);
        }
        Unit unitIsEnabledMessageCompanion = ExperienceDataSource.IsEnabledMessageCompanion(experienceDataSource, bool);
        int i4 = 48 / 0;
        return unitIsEnabledMessageCompanion;
    }
}
