package br.com.xp.shared.repositories.auth.data;

import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class LoginAuthRepositoryImpl$$ExternalSyntheticLambda1 implements Action {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ LoginAuthRepositoryImpl ColorUtils;
    public final /* synthetic */ Customer ColorUtilsCompanion;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LoginAuthRepositoryImpl loginAuthRepositoryImpl = this.ColorUtils;
        if (i3 != 0) {
            LoginAuthRepositoryImpl.$r8$lambda$_wabWSE5um7UntjEw1QH7D5tTpQ(loginAuthRepositoryImpl, this.ColorUtilsCompanion);
        } else {
            LoginAuthRepositoryImpl.$r8$lambda$_wabWSE5um7UntjEw1QH7D5tTpQ(loginAuthRepositoryImpl, this.ColorUtilsCompanion);
            throw null;
        }
    }

    public /* synthetic */ LoginAuthRepositoryImpl$$ExternalSyntheticLambda1(LoginAuthRepositoryImpl loginAuthRepositoryImpl, Customer customer) {
        this.ColorUtils = loginAuthRepositoryImpl;
        this.ColorUtilsCompanion = customer;
    }
}
