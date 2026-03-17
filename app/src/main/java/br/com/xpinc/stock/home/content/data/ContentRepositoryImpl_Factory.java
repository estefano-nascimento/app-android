package br.com.xpinc.stock.home.content.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentRepositoryImpl_Factory implements Factory<ContentRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ContentService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ContentRepositoryImpl contentRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return contentRepositoryImplIsEnabledMessageCompanion;
    }

    private ContentRepositoryImpl_Factory(Provider<ContentService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private ContentRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ContentRepositoryImpl contentRepositoryImpl = new ContentRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return contentRepositoryImpl;
        }
        throw null;
    }

    public static ContentRepositoryImpl_Factory ColorUtilsCompanion(Provider<ContentService> provider) {
        int i = 2 % 2;
        ContentRepositoryImpl_Factory contentRepositoryImpl_Factory = new ContentRepositoryImpl_Factory(provider);
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return contentRepositoryImpl_Factory;
    }
}
