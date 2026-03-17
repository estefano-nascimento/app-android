package br.com.xpinc.stock.home.content.di;

import br.com.xpinc.stock.home.content.data.ContentService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentModule_ProvideServiceFactory implements Factory<ContentService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentService contentServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return contentServiceColorUtils;
        }
        throw null;
    }

    private ContentModule_ProvideServiceFactory(Provider<Retrofit> provider) {
        this.FlutterError = provider;
    }

    private ContentService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentService contentServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return contentServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ContentModule_ProvideServiceFactory IsEnabledMessageCompanion(Provider<Retrofit> provider) {
        int i = 2 % 2;
        ContentModule_ProvideServiceFactory contentModule_ProvideServiceFactory = new ContentModule_ProvideServiceFactory(provider);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return contentModule_ProvideServiceFactory;
    }

    private static ContentService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(ContentModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ContentService) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
