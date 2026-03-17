package br.com.xpinc.termspolicy.core;

import br.com.xpinc.termspolicy.core.data.service.TermsPolicyRemoteService;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class TermsPolicyCore$$ExternalSyntheticLambda0 implements Function0 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ TermsPolicyCore ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {this.ColorUtilsCompanion};
        TermsPolicyRemoteService termsPolicyRemoteService = (TermsPolicyRemoteService) TermsPolicyCore.IsEnabledMessage(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -217973732, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 217973734, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), objArr);
        int i4 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return termsPolicyRemoteService;
    }
}
