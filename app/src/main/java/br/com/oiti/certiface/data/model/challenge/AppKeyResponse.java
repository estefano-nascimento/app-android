package br.com.oiti.certiface.data.model.challenge;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/oiti/certiface/data/model/challenge/AppKeyResponse;", "", "", "appkey", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getAppkey", "()Ljava/lang/String;"}, k = 1, mv = {1, 4, 2})
public final class AppKeyResponse {
    private final String appkey;

    public AppKeyResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.appkey = str;
    }

    public final String getAppkey() {
        return this.appkey;
    }
}
