package br.com.xp.dynamic.data;

import br.com.xp.dynamic.data.service.DynamicService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DynamicRepository_Factory implements Factory<DynamicRepository> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<DynamicService> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DynamicRepository dynamicRepositoryIsEnabledMessage;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            dynamicRepositoryIsEnabledMessage = IsEnabledMessage();
            int i3 = 75 / 0;
        } else {
            dynamicRepositoryIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dynamicRepositoryIsEnabledMessage;
    }

    private DynamicRepository IsEnabledMessage() {
        int i = 2 % 2;
        DynamicRepository dynamicRepository = new DynamicRepository(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return dynamicRepository;
        }
        throw null;
    }
}
