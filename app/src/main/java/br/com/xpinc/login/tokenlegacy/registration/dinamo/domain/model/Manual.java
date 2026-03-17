package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/Manual;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/MigrateStatus;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Manual extends MigrateStatus {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public static final Manual INSTANCE = new Manual();

    private Manual() {
        super(null);
    }

    static {
        int i = FlutterError + 79;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
