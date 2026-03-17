package br.com.xpinc.login.tokenlegacy.storage.di;

import br.com.xpinc.login.tokenlegacy.storage.data.XpDeviceRepositoryImpl;
import br.com.xpinc.login.tokenlegacy.storage.data.XpTokenStorageRepositoryImpl;
import br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorage;
import br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorageImpl;
import br.com.xpinc.login.tokenlegacy.storage.data.datasource.DinamoStorageDataSource;
import br.com.xpinc.login.tokenlegacy.storage.data.datasource.XpTokenStorageDataSource;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpDeviceRepository;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageRepository;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/di/TokenStorageModule;", "", "<init>", "()V", "Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorageImpl;", "p0", "Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorageImpl;)Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/XpDeviceRepositoryImpl;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "FlutterError", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/XpDeviceRepositoryImpl;)Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/XpTokenStorageRepositoryImpl;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/XpTokenStorageRepositoryImpl;)Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/DinamoStorageDataSource;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/XpTokenStorageDataSource;", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/DinamoStorageDataSource;)Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/XpTokenStorageDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TokenStorageModule {
    @Binds
    public abstract XpTokenStorageDataSource FlutterError(DinamoStorageDataSource p0);

    @Binds
    public abstract XpDeviceRepository FlutterError(XpDeviceRepositoryImpl p0);

    @Binds
    public abstract XpTokenStorageRepository FlutterError(XpTokenStorageRepositoryImpl p0);

    @Binds
    public abstract XpTokenStorage IsEnabledMessageCompanion(XpTokenStorageImpl p0);
}
