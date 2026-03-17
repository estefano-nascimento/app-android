package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class AntiFraudChannelModule_ProvidesMFAChannelSubjectFactory implements Factory<PublishSubject<String>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final AntiFraudChannelModule_ProvidesMFAChannelSubjectFactory INSTANCE = new AntiFraudChannelModule_ProvidesMFAChannelSubjectFactory();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = get();
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }

    static {
        int i = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // javax.inject.Provider
    public final PublishSubject<String> get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return providesMFAChannelSubject();
        }
        providesMFAChannelSubject();
        throw null;
    }

    public static PublishSubject<String> providesMFAChannelSubject() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(AntiFraudChannelModule.providesMFAChannelSubject(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return publishSubject;
    }

    public static AntiFraudChannelModule_ProvidesMFAChannelSubjectFactory create() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return INSTANCE;
        }
        throw null;
    }
}
