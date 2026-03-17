package br.com.xpinc.termspolicy.ui.lgpd.dialog.data;

import br.com.xpinc.termspolicy.core.lgpd.LgpdCore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/data/LgpdRepositoryImpl;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/data/LgpdRepository;", "Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;", "p0", "<init>", "(Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;)V", "", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/lgpd/LgpdCore;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LgpdRepositoryImpl implements LgpdRepository {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final LgpdCore ColorUtils;

    public LgpdRepositoryImpl(LgpdCore lgpdCore) {
        Intrinsics.checkNotNullParameter(lgpdCore, "");
        this.ColorUtils = lgpdCore;
    }

    @Override // br.com.xpinc.termspolicy.ui.lgpd.dialog.data.LgpdRepository
    public final Object IsEnabledMessage(Continuation<? super Boolean> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils.ColorUtils(continuation);
        }
        int i3 = 17 / 0;
        return this.ColorUtils.ColorUtils(continuation);
    }
}
