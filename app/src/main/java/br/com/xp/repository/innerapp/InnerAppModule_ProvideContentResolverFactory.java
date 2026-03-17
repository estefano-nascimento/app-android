package br.com.xp.repository.innerapp;

import android.app.Application;
import android.content.ContentResolver;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class InnerAppModule_ProvideContentResolverFactory implements Factory<ContentResolver> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Application> FlutterError;
    private final InnerAppModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ContentResolver contentResolverColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return contentResolverColorUtils;
    }

    private ContentResolver ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ContentResolver contentResolverColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return contentResolverColorUtilsCompanion;
    }

    private static ContentResolver ColorUtilsCompanion(InnerAppModule innerAppModule, Application application) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContentResolver contentResolver = (ContentResolver) Preconditions.IsEnabledMessage(innerAppModule.IsEnabledMessageCompanion(application), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return contentResolver;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
