package br.com.xpinc.login.tokenlegacy.registration.model;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.model.SeedDinamo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/SeedDinamo;", "", "p0", "Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/model/SeedDinamo;Ljava/lang/String;)Lbr/com/xpinc/login/tokenlegacy/registration/model/SeedResult;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SeedResultKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final SeedResult IsEnabledMessageCompanion(SeedDinamo seedDinamo, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(seedDinamo, "");
        Intrinsics.checkNotNullParameter(str, "");
        SeedResult seedResult = new SeedResult(str, seedDinamo.getDeviceId(), seedDinamo.getSeed(), seedDinamo.getStatus());
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return seedResult;
        }
        throw null;
    }
}
