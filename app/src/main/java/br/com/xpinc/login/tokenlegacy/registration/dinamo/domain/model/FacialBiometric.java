package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/FacialBiometric;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometric extends MigrateStatus {
    private static int FlutterError = 1;
    public static final FacialBiometric INSTANCE = new FacialBiometric();
    private static int IsEnabledMessageCompanion;

    private FacialBiometric() {
        super(null);
    }

    static {
        int i = FlutterError + 55;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
