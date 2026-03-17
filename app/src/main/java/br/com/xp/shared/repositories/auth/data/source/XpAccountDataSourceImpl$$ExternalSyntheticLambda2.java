package br.com.xp.shared.repositories.auth.data.source;

import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class XpAccountDataSourceImpl$$ExternalSyntheticLambda2 implements Action {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ XpAccountDataSourceImpl FlutterError;
    public final /* synthetic */ Customer IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            XpAccountDataSourceImpl.m425$r8$lambda$Wtotcmzi8yG2UIkimjZEZqIvgM(this.IsEnabledMessage, this.ColorUtils, this.IsEnabledMessageCompanion, this.FlutterError);
            throw null;
        }
        XpAccountDataSourceImpl.m425$r8$lambda$Wtotcmzi8yG2UIkimjZEZqIvgM(this.IsEnabledMessage, this.ColorUtils, this.IsEnabledMessageCompanion, this.FlutterError);
        int i3 = ToggleMessage + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public /* synthetic */ XpAccountDataSourceImpl$$ExternalSyntheticLambda2(Customer customer, String str, String str2, XpAccountDataSourceImpl xpAccountDataSourceImpl) {
        this.IsEnabledMessage = customer;
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = str2;
        this.FlutterError = xpAccountDataSourceImpl;
    }
}
