package br.com.xpinc.mobile.commons.documentfile.data;

import android.content.Context;
import android.content.SharedPreferences;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DocumentFileRepositoryImpl_Factory implements Factory<DocumentFileRepositoryImpl> {
    public static int ColorUtils = 0;
    public static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<SharedPreferences> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        DocumentFileRepositoryImpl documentFileRepositoryImplIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            documentFileRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 41 / 0;
        } else {
            documentFileRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessageCompanion + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return documentFileRepositoryImplIsEnabledMessageCompanion;
    }

    private DocumentFileRepositoryImpl_Factory(Provider<Context> provider, Provider<SharedPreferences> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private DocumentFileRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DocumentFileRepositoryImpl documentFileRepositoryImpl = new DocumentFileRepositoryImpl(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ToggleMessageCompanion + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 25 / 0;
        }
        return documentFileRepositoryImpl;
    }

    public static DocumentFileRepositoryImpl_Factory ColorUtilsCompanion(Provider<Context> provider, Provider<SharedPreferences> provider2) {
        int i = 2 % 2;
        DocumentFileRepositoryImpl_Factory documentFileRepositoryImpl_Factory = new DocumentFileRepositoryImpl_Factory(provider, provider2);
        int i2 = ToggleMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return documentFileRepositoryImpl_Factory;
    }

    public static int IsEnabledMessage() {
        int i = ColorUtils;
        int i2 = i % 6799222;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        ColorUtilsCompanion = iFreeMemory;
        return iFreeMemory;
    }
}
