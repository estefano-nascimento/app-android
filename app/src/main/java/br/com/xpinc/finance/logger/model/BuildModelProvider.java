package br.com.xpinc.finance.logger.model;

import android.os.Build;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/logger/model/BuildModelProvider;", "Lbr/com/xpinc/finance/logger/model/IBuildModelProvider;", "<init>", "()V", "", "ColorUtilsCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BuildModelProvider implements IBuildModelProvider {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Inject
    public BuildModelProvider() {
    }

    @Override // br.com.xpinc.finance.logger.model.IBuildModelProvider
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            String str = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(str, "");
            return str;
        }
        String str2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str2, "");
        int i3 = 35 / 0;
        return str2;
    }
}
