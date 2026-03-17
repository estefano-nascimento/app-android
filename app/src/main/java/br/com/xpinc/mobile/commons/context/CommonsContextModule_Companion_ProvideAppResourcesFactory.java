package br.com.xpinc.mobile.commons.context;

import android.app.Application;
import android.content.res.Resources;
import br.com.xpinc.mobile.commons.context.CommonsContextModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsContextModule_Companion_ProvideAppResourcesFactory implements Factory<Resources> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final CommonsContextModule.Companion IsEnabledMessage;
    private final Provider<Application> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Resources resourcesColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtils + 87;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 19 / 0;
        }
        return resourcesColorUtilsCompanion;
    }

    private Resources ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        int i3 = 34 / 0;
        return ColorUtils(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
    }

    private static Resources ColorUtils(CommonsContextModule.Companion companion, Application application) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Resources resources = (Resources) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(application), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return resources;
        }
        throw null;
    }
}
