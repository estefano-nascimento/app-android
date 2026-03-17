package br.com.xpinc.pix.pix_charge.steps.amount.domain;

import br.com.xpinc.pix.pix_charge.steps.amount.data.IPixChargeAmountRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/PixChargeAmountInteractor;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/IPixChargeAmountInteractor;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/data/IPixChargeAmountRepository;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_charge/steps/amount/data/IPixChargeAmountRepository;)V", "", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/model/PixKeyDropdownItem;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessage", "Lbr/com/xpinc/pix/pix_charge/steps/amount/data/IPixChargeAmountRepository;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeAmountInteractor implements IPixChargeAmountInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IPixChargeAmountRepository ColorUtilsCompanion;

    @Inject
    public PixChargeAmountInteractor(IPixChargeAmountRepository iPixChargeAmountRepository) {
        Intrinsics.checkNotNullParameter(iPixChargeAmountRepository, "");
        this.ColorUtilsCompanion = iPixChargeAmountRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    @Override // br.com.xpinc.pix.pix_charge.steps.amount.domain.IPixChargeAmountInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.pix_charge.steps.amount.domain.model.PixKeyDropdownItem>> r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.IsEnabledMessageCompanion
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.FlutterError = r2
            int r1 = r1 % r0
            boolean r1 = r7 instanceof br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor$getMyPixKeys$1
            r3 = 1
            r1 = r1 ^ r3
            r4 = 0
            if (r1 == 0) goto L14
            goto L2d
        L14:
            int r2 = r2 + 79
            int r1 = r2 % 128
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.IsEnabledMessageCompanion = r1
            int r2 = r2 % r0
            if (r2 == 0) goto L87
            r1 = r7
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor$getMyPixKeys$1 r1 = (br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor$getMyPixKeys$1) r1
            int r2 = r1.IsEnabledMessage
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r5
            if (r2 == 0) goto L2d
            int r7 = r1.IsEnabledMessage
            int r7 = r7 + r5
            r1.IsEnabledMessage = r7
            goto L32
        L2d:
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor$getMyPixKeys$1 r1 = new br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor$getMyPixKeys$1
            r1.<init>(r6, r7)
        L32:
            java.lang.Object r7 = r1.ColorUtils
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r1.IsEnabledMessage
            if (r5 == 0) goto L59
            if (r5 != r3) goto L51
            int r1 = br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.IsEnabledMessageCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L4d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L80
        L4d:
            kotlin.ResultKt.throwOnFailure(r7)
            throw r4
        L51:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L59:
            kotlin.ResultKt.throwOnFailure(r7)
            br.com.xpinc.pix.pix_charge.steps.amount.data.IPixChargeAmountRepository r7 = r6.ColorUtilsCompanion
            r1.IsEnabledMessage = r3
            java.lang.Object r7 = r7.IsEnabledMessageCompanion(r1)
            if (r7 != r2) goto L80
            int r7 = br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.IsEnabledMessageCompanion
            int r1 = r7 + 19
            int r3 = r1 % 128
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.FlutterError = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L7f
            int r7 = r7 + 79
            int r1 = r7 % 128
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.FlutterError = r1
            int r7 = r7 % r0
            if (r7 != 0) goto L7b
            return r2
        L7b:
            r4.hashCode()
            throw r4
        L7f:
            throw r4
        L80:
            java.util.List r7 = (java.util.List) r7
            java.util.List r7 = br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractorKt.ColorUtilsCompanion(r7)
            return r7
        L87:
            br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor$getMyPixKeys$1 r7 = (br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor$getMyPixKeys$1) r7
            int r7 = r7.IsEnabledMessage
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.steps.amount.domain.PixChargeAmountInteractor.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
