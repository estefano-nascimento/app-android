package br.com.xpinc.mobile.commons.context;

import android.app.Application;
import android.content.res.Resources;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsContextModule_ProvideAppResourcesFactory implements Factory<Resources> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<Application> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Resources resourcesColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return resourcesColorUtilsCompanion;
    }

    private CommonsContextModule_ProvideAppResourcesFactory(Provider<Application> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private Resources ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Resources resourcesColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return resourcesColorUtils;
    }

    public static CommonsContextModule_ProvideAppResourcesFactory IsEnabledMessageCompanion(Provider<Application> provider) {
        int i = 2 % 2;
        CommonsContextModule_ProvideAppResourcesFactory commonsContextModule_ProvideAppResourcesFactory = new CommonsContextModule_ProvideAppResourcesFactory(provider);
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return commonsContextModule_ProvideAppResourcesFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static Resources ColorUtils(Application application) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Resources resources = (Resources) Preconditions.IsEnabledMessage(CommonsContextModule.ColorUtilsCompanion(application), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 65 / 0;
        }
        return resources;
    }
}
