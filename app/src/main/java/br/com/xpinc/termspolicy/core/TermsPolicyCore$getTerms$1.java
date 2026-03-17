package br.com.xpinc.termspolicy.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "getTerms", ColorUtilsCompanion = "TermsPolicyCore.kt", FlutterError = "br.com.xpinc.termspolicy.core.TermsPolicyCore", IsEnabledMessage = {}, IsEnabledMessageCompanion = {47, 50, 51, 52, 53, 54, 55}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyCore$getTerms$1 extends ContinuationImpl {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ TermsPolicyCore ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        Object objFlutterError = this.ColorUtils.FlutterError(this);
        int i4 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TermsPolicyCore$getTerms$1(TermsPolicyCore termsPolicyCore, Continuation<? super TermsPolicyCore$getTerms$1> continuation) {
        super(continuation);
        this.ColorUtils = termsPolicyCore;
    }
}
