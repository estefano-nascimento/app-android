package br.com.xp.push.approvals.data;

import br.com.xp.notificationcenter.domain.model.CentralVersion;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ApprovalsRepository$$ExternalSyntheticLambda0 implements SingleOnSubscribe {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ CentralVersion FlutterError;

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ApprovalsRepository.$r8$lambda$6ikZVuJg6jEm_N6cPKvPGxuOVjg(this.FlutterError, singleEmitter);
            int i3 = 35 / 0;
        } else {
            ApprovalsRepository.$r8$lambda$6ikZVuJg6jEm_N6cPKvPGxuOVjg(this.FlutterError, singleEmitter);
        }
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
