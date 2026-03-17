package br.com.xpinc.login.tokenlegacy.registration.dinamo.data;

import br.com.xp.shared.repositories.model.WhitelabelConfig;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.service.DinamoRegistrationService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DinamoRegistrationRepositoryImpl_Factory implements Factory<DinamoRegistrationRepositoryImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<WhitelabelConfig> ColorUtils;
    private final Provider<DinamoRegistrationService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DinamoRegistrationRepositoryImpl dinamoRegistrationRepositoryImplFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 56 / 0;
        }
        return dinamoRegistrationRepositoryImplFlutterError;
    }

    private DinamoRegistrationRepositoryImpl FlutterError() {
        int i = 2 % 2;
        DinamoRegistrationRepositoryImpl dinamoRegistrationRepositoryImpl = new DinamoRegistrationRepositoryImpl(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return dinamoRegistrationRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
