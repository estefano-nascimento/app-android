package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import br.com.xpinc.credit.rotativeloan.di.RotativeLoanModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class RotativeLoanModuleBuilder_Companion_ProvidesApi$rotativeloan_releaseFactory implements Factory<RotativeLoanApi> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;
    private final RotativeLoanModuleBuilder.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        RotativeLoanApi rotativeLoanApiColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanApiColorUtils;
    }

    private RotativeLoanApi ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanApi rotativeLoanApiIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanApiIsEnabledMessageCompanion;
    }

    private static RotativeLoanApi IsEnabledMessageCompanion(RotativeLoanModuleBuilder.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        RotativeLoanApi rotativeLoanApi = (RotativeLoanApi) objIsEnabledMessage;
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanApi;
        }
        obj.hashCode();
        throw null;
    }
}
