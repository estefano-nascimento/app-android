package br.com.xpinc.mobile.commons.session.id.data.repository.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/id/data/repository/model/AppSessionIdBuilder;", "", "", "id", "encode", "(Ljava/lang/String;)Ljava/lang/String;", "buildSessionId", "", "isSessionIdValid", "(Ljava/lang/String;)Z", "buildInstallationId", "", "throwable", "(Ljava/lang/Throwable;)Ljava/lang/String;", "isInstallationIdValid"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AppSessionIdBuilder {
    String buildInstallationId(String id);

    String buildInstallationId(Throwable throwable);

    String buildSessionId(String id);

    String encode(String id);

    boolean isInstallationIdValid(String id);

    boolean isSessionIdValid(String id);
}
