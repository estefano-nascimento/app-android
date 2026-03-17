package br.com.xpinc.login.tokenlegacy.storage.di;

import br.com.xpinc.login.tokenlegacy.storage.data.XpTokenStorageRepositoryImpl;
import br.com.xpinc.login.tokenlegacy.storage.data.datasource.DinamoStorageDataSource;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractorImpl;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/di/TokenStorageInjector;", "", "Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;", "p0", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;)V", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "FlutterError", "()Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageInteractor;", "Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TokenStorageInjector {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LocalStorageInjector FlutterError;

    public TokenStorageInjector(LocalStorageInjector localStorageInjector) {
        Intrinsics.checkNotNullParameter(localStorageInjector, "");
        this.FlutterError = localStorageInjector;
    }

    private final XpTokenStorageRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        XpTokenStorageRepositoryImpl xpTokenStorageRepositoryImpl = new XpTokenStorageRepositoryImpl(new DinamoStorageDataSource(this.FlutterError.FlutterError()));
        int i2 = ColorUtils + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return xpTokenStorageRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XpTokenStorageInteractor FlutterError() {
        int i = 2 % 2;
        XpTokenStorageInteractorImpl xpTokenStorageInteractorImpl = new XpTokenStorageInteractorImpl(IsEnabledMessageCompanion(), this.FlutterError.IsEnabledMessage());
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return xpTokenStorageInteractorImpl;
    }
}
