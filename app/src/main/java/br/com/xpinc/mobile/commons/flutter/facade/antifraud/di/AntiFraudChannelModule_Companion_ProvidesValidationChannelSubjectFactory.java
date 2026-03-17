package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntiFraudChannelModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class AntiFraudChannelModule_Companion_ProvidesValidationChannelSubjectFactory implements Factory<PublishSubject<String>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AntiFraudChannelModule.Companion module;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            get();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<String> publishSubject = get();
        int i3 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return publishSubject;
    }

    public AntiFraudChannelModule_Companion_ProvidesValidationChannelSubjectFactory(AntiFraudChannelModule.Companion companion) {
        this.module = companion;
    }

    @Override // javax.inject.Provider
    public final PublishSubject<String> get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return providesValidationChannelSubject(this.module);
        }
        providesValidationChannelSubject(this.module);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AntiFraudChannelModule_Companion_ProvidesValidationChannelSubjectFactory create(AntiFraudChannelModule.Companion companion) {
        int i = 2 % 2;
        AntiFraudChannelModule_Companion_ProvidesValidationChannelSubjectFactory antiFraudChannelModule_Companion_ProvidesValidationChannelSubjectFactory = new AntiFraudChannelModule_Companion_ProvidesValidationChannelSubjectFactory(companion);
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antiFraudChannelModule_Companion_ProvidesValidationChannelSubjectFactory;
    }

    public static PublishSubject<String> providesValidationChannelSubject(AntiFraudChannelModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.providesValidationChannelSubject(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
