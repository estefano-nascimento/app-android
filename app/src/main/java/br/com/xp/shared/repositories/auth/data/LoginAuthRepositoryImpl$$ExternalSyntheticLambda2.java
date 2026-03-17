package br.com.xp.shared.repositories.auth.data;

import br.com.xp.shared.repositories.auth.model.SharedCustomer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class LoginAuthRepositoryImpl$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        SharedCustomer sharedCustomer = (SharedCustomer) obj;
        if (i2 % 2 != 0) {
            return LoginAuthRepositoryImpl.m422$r8$lambda$UmpiUXfDHud9XRWzV9Z3Nvrri0(sharedCustomer);
        }
        LoginAuthRepositoryImpl.m422$r8$lambda$UmpiUXfDHud9XRWzV9Z3Nvrri0(sharedCustomer);
        throw null;
    }
}
