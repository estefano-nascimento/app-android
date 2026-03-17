package br.com.xpinc.login.tokenlegacy.storage.data;

import br.com.xpinc.login.tokenlegacy.storage.data.datasource.XpTokenStorageDataSource;
import br.com.xpinc.login.tokenlegacy.storage.data.model.StoreAccountDevice;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageRepository;
import br.com.xpinc.login.tokenlegacy.storage.domain.strategy.RemoveDinamoSeed;
import io.reactivex.Completable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/data/XpTokenStorageRepositoryImpl;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpTokenStorageRepository;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/XpTokenStorageDataSource;", "p0", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/XpTokenStorageDataSource;)V", "Lbr/com/xpinc/login/tokenlegacy/storage/data/model/StoreAccountDevice;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/model/StoreAccountDevice;)Lio/reactivex/Completable;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/strategy/RemoveDinamoSeed;", "IsEnabledMessage", "(Lbr/com/xpinc/login/tokenlegacy/storage/domain/strategy/RemoveDinamoSeed;)Lio/reactivex/Completable;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/XpTokenStorageDataSource;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpTokenStorageRepositoryImpl implements XpTokenStorageRepository {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final XpTokenStorageDataSource IsEnabledMessageCompanion;

    public XpTokenStorageRepositoryImpl(XpTokenStorageDataSource xpTokenStorageDataSource) {
        Intrinsics.checkNotNullParameter(xpTokenStorageDataSource, "");
        this.IsEnabledMessageCompanion = xpTokenStorageDataSource;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageRepository
    public final Completable IsEnabledMessageCompanion(StoreAccountDevice p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFlutterError = this.IsEnabledMessageCompanion.FlutterError(p0.getDeviceId(), p0.getSeed());
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return completableFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageRepository
    public final Completable IsEnabledMessage(RemoveDinamoSeed p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0.IsEnabledMessage());
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return completableIsEnabledMessage;
        }
        throw null;
    }
}
