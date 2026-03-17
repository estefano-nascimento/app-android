package br.com.xpinc.credit.rotativeloan.di;

import br.com.xpinc.credit.rotativeloan.data.api.RotativeLoanApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class RotativeLoanModuleBuilder_ProvidesApi$rotativeloan_releaseFactory implements Factory<RotativeLoanApi> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanApi rotativeLoanApiColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanApiColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanModuleBuilder_ProvidesApi$rotativeloan_releaseFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private RotativeLoanApi ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils(this.FlutterError.get());
            obj.hashCode();
            throw null;
        }
        RotativeLoanApi rotativeLoanApiColorUtils = ColorUtils(this.FlutterError.get());
        int i3 = ColorUtils + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return rotativeLoanApiColorUtils;
        }
        throw null;
    }

    public static RotativeLoanModuleBuilder_ProvidesApi$rotativeloan_releaseFactory ColorUtilsCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        RotativeLoanModuleBuilder_ProvidesApi$rotativeloan_releaseFactory rotativeLoanModuleBuilder_ProvidesApi$rotativeloan_releaseFactory = new RotativeLoanModuleBuilder_ProvidesApi$rotativeloan_releaseFactory(provider);
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanModuleBuilder_ProvidesApi$rotativeloan_releaseFactory;
    }

    private static RotativeLoanApi ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanApi rotativeLoanApi = (RotativeLoanApi) Preconditions.IsEnabledMessage(RotativeLoanModuleBuilder.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return rotativeLoanApi;
        }
        throw null;
    }
}
