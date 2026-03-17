package br.com.xpinc.global.quickaccess.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/global/quickaccess/domain/QuickAccessExceptionNotAuthorizedException;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuickAccessExceptionNotAuthorizedException extends Throwable {
    public QuickAccessExceptionNotAuthorizedException(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("Session expired or error on data validation. Status code: ");
        sb.append(i);
        super(sb.toString());
    }
}
