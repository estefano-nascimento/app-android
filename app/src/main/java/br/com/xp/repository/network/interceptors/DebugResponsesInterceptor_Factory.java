package br.com.xp.repository.network.interceptors;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class DebugResponsesInterceptor_Factory implements Factory<DebugResponsesInterceptor> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<String> baseUrlProvider;
    private final Provider<Context> contextProvider;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DebugResponsesInterceptor debugResponsesInterceptor;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            debugResponsesInterceptor = get();
            int i3 = 64 / 0;
        } else {
            debugResponsesInterceptor = get();
        }
        int i4 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return debugResponsesInterceptor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public DebugResponsesInterceptor_Factory(Provider<Context> provider, Provider<String> provider2) {
        this.contextProvider = provider;
        this.baseUrlProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final DebugResponsesInterceptor get() {
        int i = 2 % 2;
        DebugResponsesInterceptor debugResponsesInterceptor = new DebugResponsesInterceptor(this.contextProvider.get(), this.baseUrlProvider.get());
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return debugResponsesInterceptor;
    }

    public static DebugResponsesInterceptor_Factory create(Provider<Context> provider, Provider<String> provider2) {
        int i = 2 % 2;
        DebugResponsesInterceptor_Factory debugResponsesInterceptor_Factory = new DebugResponsesInterceptor_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return debugResponsesInterceptor_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DebugResponsesInterceptor newInstance(Context context, String str) {
        int i = 2 % 2;
        DebugResponsesInterceptor debugResponsesInterceptor = new DebugResponsesInterceptor(context, str);
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return debugResponsesInterceptor;
        }
        throw null;
    }
}
