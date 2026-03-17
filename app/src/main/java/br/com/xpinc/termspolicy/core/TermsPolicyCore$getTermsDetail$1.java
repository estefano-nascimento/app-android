package br.com.xpinc.termspolicy.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getTermsDetail", ColorUtilsCompanion = "TermsPolicyCore.kt", FlutterError = "br.com.xpinc.termspolicy.core.TermsPolicyCore", IsEnabledMessage = {}, IsEnabledMessageCompanion = {76, 79, 80, 81, 82, 83, 84}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyCore$getTermsDetail$1 extends ContinuationImpl {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    /* synthetic */ Object ColorUtils;
    int FlutterError;
    final /* synthetic */ TermsPolicyCore IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        Object objIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(0, this);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TermsPolicyCore$getTermsDetail$1(TermsPolicyCore termsPolicyCore, Continuation<? super TermsPolicyCore$getTermsDetail$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = termsPolicyCore;
    }
}
