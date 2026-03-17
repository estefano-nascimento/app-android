package br.com.xpinc.login.tokenlegacy.storage.data.datasource;

import io.reactivex.Completable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/data/datasource/XpTokenStorageDataSource;", "", "", "p0", "p1", "Lio/reactivex/Completable;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface XpTokenStorageDataSource {
    Completable FlutterError(String p0, String p1);

    Completable IsEnabledMessage(String p0);
}
