package br.com.xpinc.login.tokenlegacy.storage.data.datasource;

import br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorage;
import io.reactivex.Completable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/DinamoStorageDataSource;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/XpTokenStorageDataSource;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "p0", "<init>", "(Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;)V", "", "p1", "Lio/reactivex/Completable;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DinamoStorageDataSource implements XpTokenStorageDataSource {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final XpTokenStorage ColorUtils;

    public DinamoStorageDataSource(XpTokenStorage xpTokenStorage) {
        Intrinsics.checkNotNullParameter(xpTokenStorage, "");
        this.ColorUtils = xpTokenStorage;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.data.datasource.XpTokenStorageDataSource
    public final Completable FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            return this.ColorUtils.FlutterError(p0, p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Completable completableFlutterError = this.ColorUtils.FlutterError(p0, p1);
        int i3 = 37 / 0;
        return completableFlutterError;
    }

    @Override // br.com.xpinc.login.tokenlegacy.storage.data.datasource.XpTokenStorageDataSource
    public final Completable IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFlutterError = this.ColorUtils.FlutterError(p0);
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return completableFlutterError;
    }
}
