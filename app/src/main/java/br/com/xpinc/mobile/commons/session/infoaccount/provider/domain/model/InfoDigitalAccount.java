package br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/model/InfoDigitalAccount;", "", "", "hasDigitalAccount", "", "lastUpdate", "<init>", "(ZJ)V", "Z", "getHasDigitalAccount", "()Z", "J", "getLastUpdate", "()J"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InfoDigitalAccount {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final boolean hasDigitalAccount;
    private final long lastUpdate;

    public InfoDigitalAccount(boolean z, long j) {
        this.hasDigitalAccount = z;
        this.lastUpdate = j;
    }

    public final long getLastUpdate() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.lastUpdate;
        }
        throw null;
    }

    public final boolean getHasDigitalAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasDigitalAccount;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
