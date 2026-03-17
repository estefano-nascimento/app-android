package br.com.xpinc.termspolicy.core.lgpd;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "hasPendindTerm", ColorUtilsCompanion = "LgpdCore.kt", FlutterError = "br.com.xpinc.termspolicy.core.lgpd.LgpdCore", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {39}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class LgpdCore$hasPendindTerm$1 extends ContinuationImpl {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    final /* synthetic */ LgpdCore ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        LgpdCore lgpdCore = this.ColorUtils;
        LgpdCore$hasPendindTerm$1 lgpdCore$hasPendindTerm$1 = this;
        if (i3 == 0) {
            return lgpdCore.ColorUtils(lgpdCore$hasPendindTerm$1);
        }
        lgpdCore.ColorUtils(lgpdCore$hasPendindTerm$1);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LgpdCore$hasPendindTerm$1(LgpdCore lgpdCore, Continuation<? super LgpdCore$hasPendindTerm$1> continuation) {
        super(continuation);
        this.ColorUtils = lgpdCore;
    }
}
