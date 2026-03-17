package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class AntiFraudChannelModule_ProvidesValidationChannelSubjectFactory implements Factory<PublishSubject<String>> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final AntiFraudChannelModule_ProvidesValidationChannelSubjectFactory INSTANCE = new AntiFraudChannelModule_ProvidesValidationChannelSubjectFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = get();
        int i4 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 31;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // javax.inject.Provider
    public final PublishSubject<String> get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubjectProvidesValidationChannelSubject = providesValidationChannelSubject();
        int i4 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectProvidesValidationChannelSubject;
    }

    public static PublishSubject<String> providesValidationChannelSubject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (PublishSubject) Preconditions.IsEnabledMessage(AntiFraudChannelModule.providesValidationChannelSubject(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i3 = 41 / 0;
        return (PublishSubject) Preconditions.IsEnabledMessage(AntiFraudChannelModule.providesValidationChannelSubject(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AntiFraudChannelModule_ProvidesValidationChannelSubjectFactory create() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AntiFraudChannelModule_ProvidesValidationChannelSubjectFactory antiFraudChannelModule_ProvidesValidationChannelSubjectFactory = INSTANCE;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return antiFraudChannelModule_ProvidesValidationChannelSubjectFactory;
        }
        throw null;
    }
}
