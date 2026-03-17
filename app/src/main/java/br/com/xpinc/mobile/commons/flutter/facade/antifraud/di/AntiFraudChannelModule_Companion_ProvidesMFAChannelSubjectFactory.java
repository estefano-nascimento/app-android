package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntiFraudChannelModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class AntiFraudChannelModule_Companion_ProvidesMFAChannelSubjectFactory implements Factory<PublishSubject<String>> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final AntiFraudChannelModule.Companion module;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = get();
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return publishSubject;
    }

    public AntiFraudChannelModule_Companion_ProvidesMFAChannelSubjectFactory(AntiFraudChannelModule.Companion companion) {
        this.module = companion;
    }

    @Override // javax.inject.Provider
    public final PublishSubject<String> get() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            providesMFAChannelSubject(this.module);
            obj.hashCode();
            throw null;
        }
        PublishSubject<String> publishSubjectProvidesMFAChannelSubject = providesMFAChannelSubject(this.module);
        int i3 = IsEnabledMessageCompanion + 73;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return publishSubjectProvidesMFAChannelSubject;
        }
        throw null;
    }

    public static AntiFraudChannelModule_Companion_ProvidesMFAChannelSubjectFactory create(AntiFraudChannelModule.Companion companion) {
        int i = 2 % 2;
        AntiFraudChannelModule_Companion_ProvidesMFAChannelSubjectFactory antiFraudChannelModule_Companion_ProvidesMFAChannelSubjectFactory = new AntiFraudChannelModule_Companion_ProvidesMFAChannelSubjectFactory(companion);
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudChannelModule_Companion_ProvidesMFAChannelSubjectFactory;
    }

    public static PublishSubject<String> providesMFAChannelSubject(AntiFraudChannelModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.providesMFAChannelSubject(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
