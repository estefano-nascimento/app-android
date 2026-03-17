package br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccountCache;", "", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccount;", "infoDigitalAccount", "<init>", "(Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccount;)V", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccount;", "getInfoDigitalAccount", "()Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccount;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InfoDigitalAccountCache {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final InfoDigitalAccount infoDigitalAccount;

    public InfoDigitalAccountCache(InfoDigitalAccount infoDigitalAccount) {
        Intrinsics.checkNotNullParameter(infoDigitalAccount, "");
        this.infoDigitalAccount = infoDigitalAccount;
    }

    public final InfoDigitalAccount getInfoDigitalAccount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        InfoDigitalAccount infoDigitalAccount = this.infoDigitalAccount;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return infoDigitalAccount;
    }
}
