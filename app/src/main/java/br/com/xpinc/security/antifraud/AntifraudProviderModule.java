package br.com.xpinc.security.antifraud;

import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntifraudProviderModule;", "", "<init>", "()V", "Lbr/com/xpinc/security/antifraud/AntifraudProviderImpl;", "p0", "Lbr/com/xpinc/security/antifraud/AntifraudProvider;", "ColorUtilsCompanion", "(Lbr/com/xpinc/security/antifraud/AntifraudProviderImpl;)Lbr/com/xpinc/security/antifraud/AntifraudProvider;", "Lbr/com/xpinc/security/antifraud/FacialBiometricAnalyticsImpl;", "Lbr/com/xpinc/security/antifraud/FacialBiometricAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/security/antifraud/FacialBiometricAnalyticsImpl;)Lbr/com/xpinc/security/antifraud/FacialBiometricAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AntifraudProviderModule {
    @Binds
    public abstract AntifraudProvider ColorUtilsCompanion(AntifraudProviderImpl p0);

    @Binds
    public abstract FacialBiometricAnalytics IsEnabledMessageCompanion(FacialBiometricAnalyticsImpl p0);
}
