package br.com.xpinc.login.tokenlegacy.registration.dinamo.data.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\n"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/model/TokenEnabledResponse;", "", "", "apiEnabled", "autoActivationEnabled", "migrationEnabled", "<init>", "(ZZZ)V", "Z", "getApiEnabled", "()Z", "getAutoActivationEnabled", "getMigrationEnabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TokenEnabledResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final boolean apiEnabled;
    private final boolean autoActivationEnabled;
    private final boolean migrationEnabled;

    public TokenEnabledResponse(boolean z, boolean z2, boolean z3) {
        this.apiEnabled = z;
        this.autoActivationEnabled = z2;
        this.migrationEnabled = z3;
    }

    public final boolean getMigrationEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.migrationEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getAutoActivationEnabled() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.autoActivationEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getApiEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.apiEnabled;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
