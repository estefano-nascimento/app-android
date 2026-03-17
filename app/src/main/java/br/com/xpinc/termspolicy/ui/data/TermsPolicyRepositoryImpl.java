package br.com.xpinc.termspolicy.ui.data;

import br.com.xpinc.termspolicy.core.TermsPolicyCore;
import br.com.xpinc.termspolicy.core.data.model.TermsAccordance;
import br.com.xpinc.termspolicy.core.data.model.TermsDetail;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/termspolicy/ui/data/TermsPolicyRepositoryImpl;", "Lbr/com/xpinc/termspolicy/ui/data/TermsPolicyRepository;", "Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;", "p0", "<init>", "(Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;)V", "", "Lbr/com/xpinc/termspolicy/core/data/model/TermsDetail;", "IsEnabledMessage", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;", "", "FlutterError", "(Lbr/com/xpinc/termspolicy/core/data/model/TermsAccordance;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyRepositoryImpl implements TermsPolicyRepository {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TermsPolicyCore IsEnabledMessageCompanion;

    public TermsPolicyRepositoryImpl(TermsPolicyCore termsPolicyCore) {
        Intrinsics.checkNotNullParameter(termsPolicyCore, "");
        this.IsEnabledMessageCompanion = termsPolicyCore;
    }

    @Override // br.com.xpinc.termspolicy.ui.data.TermsPolicyRepository
    public final Object IsEnabledMessage(int i, Continuation<? super TermsDetail> continuation) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(i, continuation);
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(i, continuation);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.termspolicy.ui.data.TermsPolicyRepository
    public final Object FlutterError(TermsAccordance termsAccordance, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(termsAccordance, continuation);
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        int i4 = IsEnabledMessageCompanion + 39;
        int i5 = i4 % 128;
        IsEnabledMessage = i5;
        if (i4 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i5 + 13;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return objIsEnabledMessageCompanion;
    }
}
