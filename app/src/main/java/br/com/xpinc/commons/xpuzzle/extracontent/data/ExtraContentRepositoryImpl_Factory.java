package br.com.xpinc.commons.xpuzzle.extracontent.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ExtraContentRepositoryImpl_Factory implements Factory<ExtraContentRepositoryImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<ExtraContentService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private ExtraContentRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ExtraContentRepositoryImpl extraContentRepositoryImpl = new ExtraContentRepositoryImpl(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return extraContentRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
