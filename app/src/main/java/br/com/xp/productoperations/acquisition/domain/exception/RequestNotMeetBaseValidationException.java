package br.com.xp.productoperations.acquisition.domain.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/exception/RequestNotMeetBaseValidationException;", "", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RequestNotMeetBaseValidationException extends Throwable {
    public RequestNotMeetBaseValidationException(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        StringBuilder sb = new StringBuilder("Min quantity required was: ");
        sb.append(str);
        sb.append(".\nUser selected: ");
        sb.append(str2);
        sb.append(".\nTried to create a order with: ");
        sb.append(str3);
        sb.append(".");
        super(sb.toString());
    }
}
