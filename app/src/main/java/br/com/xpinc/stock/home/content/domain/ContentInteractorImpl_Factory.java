package br.com.xpinc.stock.home.content.domain;

import br.com.xpinc.stock.home.content.data.ContentRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentInteractorImpl_Factory implements Factory<ContentInteractorImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ContentRepository> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ContentInteractorImpl contentInteractorImplFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return contentInteractorImplFlutterError;
    }

    private ContentInteractorImpl_Factory(Provider<ContentRepository> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private ContentInteractorImpl FlutterError() {
        int i = 2 % 2;
        ContentInteractorImpl contentInteractorImpl = new ContentInteractorImpl(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return contentInteractorImpl;
    }

    public static ContentInteractorImpl_Factory ColorUtilsCompanion(Provider<ContentRepository> provider) {
        int i = 2 % 2;
        ContentInteractorImpl_Factory contentInteractorImpl_Factory = new ContentInteractorImpl_Factory(provider);
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return contentInteractorImpl_Factory;
        }
        throw null;
    }
}
