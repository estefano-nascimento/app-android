package br.com.xpinc.termspolicy.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getPendingTerms", ColorUtilsCompanion = "TermsPolicyCore.kt", FlutterError = "br.com.xpinc.termspolicy.core.TermsPolicyCore", IsEnabledMessage = {}, IsEnabledMessageCompanion = {61, 64, 65, 66, 67, 68, 69}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyCore$getPendingTerms$1 extends ContinuationImpl {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ TermsPolicyCore IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        TermsPolicyCore termsPolicyCore = this.IsEnabledMessage;
        TermsPolicyCore$getPendingTerms$1 termsPolicyCore$getPendingTerms$1 = this;
        if (i3 == 0) {
            return termsPolicyCore.ColorUtils(termsPolicyCore$getPendingTerms$1);
        }
        termsPolicyCore.ColorUtils(termsPolicyCore$getPendingTerms$1);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TermsPolicyCore$getPendingTerms$1(TermsPolicyCore termsPolicyCore, Continuation<? super TermsPolicyCore$getPendingTerms$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = termsPolicyCore;
    }
}
