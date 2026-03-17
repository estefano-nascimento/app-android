package br.com.xpinc.stock.home.content.di;

import br.com.xpinc.stock.home.content.data.ContentService;
import br.com.xpinc.stock.home.content.di.ContentModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class ContentModule_Companion_ProvideServiceFactory implements Factory<ContentService> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ContentModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentService contentServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return contentServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ContentService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentService contentServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return contentServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ContentService IsEnabledMessageCompanion(ContentModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ContentService contentService = (ContentService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return contentService;
        }
        obj.hashCode();
        throw null;
    }
}
