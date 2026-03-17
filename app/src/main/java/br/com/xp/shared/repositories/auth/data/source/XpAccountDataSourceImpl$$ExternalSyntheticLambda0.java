package br.com.xp.shared.repositories.auth.data.source;

import br.com.xp.shared.repositories.auth.model.SharedCustomer;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class XpAccountDataSourceImpl$$ExternalSyntheticLambda0 implements Callable {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ XpAccountDataSourceImpl ColorUtils;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SharedCustomer sharedCustomer$r8$lambda$_y6TYmt8OuabLck28QNgPPoTVSM = XpAccountDataSourceImpl.$r8$lambda$_y6TYmt8OuabLck28QNgPPoTVSM(this.ColorUtils);
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return sharedCustomer$r8$lambda$_y6TYmt8OuabLck28QNgPPoTVSM;
        }
        throw null;
    }
}
