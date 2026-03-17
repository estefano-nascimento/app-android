package br.com.xp.shared.repositories.auth.data.source;

import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class XpAccountDataSourceImpl$$ExternalSyntheticLambda3 implements Action {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ XpAccountDataSourceImpl ColorUtilsCompanion;

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XpAccountDataSourceImpl.m423$r8$lambda$B6bLtIHVzBEihfJm6qciGLvyX8(this.ColorUtilsCompanion);
        int i4 = ColorUtils + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
