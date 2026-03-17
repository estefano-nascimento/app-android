package br.com.xpinc.pix.pix_receipts.base.domain;

import br.com.xpinc.pix.pix_receipts.base.data.IPixReceiptRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/domain/PixReceiptInteractor;", "Lbr/com/xpinc/pix/pix_receipts/base/domain/IPixReceiptInteractor;", "Lbr/com/xpinc/pix/pix_receipts/base/data/IPixReceiptRepository;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_receipts/base/data/IPixReceiptRepository;)V", "", "Lbr/com/xpinc/pix/pix_receipts/base/domain/model/PixReceipt;", "ColorUtilsCompanion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbr/com/xpinc/pix/pix_receipts/base/data/IPixReceiptRepository;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptInteractor implements IPixReceiptInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IPixReceiptRepository IsEnabledMessage;

    @Inject
    public PixReceiptInteractor(IPixReceiptRepository iPixReceiptRepository) {
        Intrinsics.checkNotNullParameter(iPixReceiptRepository, "");
        this.IsEnabledMessage = iPixReceiptRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(java.lang.String r6, kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt> r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r7 instanceof br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor$getPixReceipt$1
            if (r1 == 0) goto L31
            int r1 = br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor.FlutterError
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor.IsEnabledMessage = r2
            int r1 = r1 % r0
            r1 = r7
            br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor$getPixReceipt$1 r1 = (br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor$getPixReceipt$1) r1
            int r2 = r1.ColorUtils
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L31
            int r7 = br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor.IsEnabledMessage
            int r7 = r7 + 117
            int r2 = r7 % 128
            br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor.FlutterError = r2
            int r7 = r7 % r0
            if (r7 == 0) goto L2b
            int r7 = r1.ColorUtils
            int r7 = r7 - r3
            r1.ColorUtils = r7
            goto L36
        L2b:
            int r7 = r1.ColorUtils
            int r7 = r7 + r3
            r1.ColorUtils = r7
            goto L36
        L31:
            br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor$getPixReceipt$1 r1 = new br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor$getPixReceipt$1
            r1.<init>(r5, r7)
        L36:
            java.lang.Object r7 = r1.FlutterError
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.ColorUtils
            r4 = 1
            if (r3 == 0) goto L58
            int r6 = br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor.IsEnabledMessage
            int r6 = r6 + 73
            int r1 = r6 % 128
            br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor.FlutterError = r1
            int r6 = r6 % r0
            if (r3 != r4) goto L50
            kotlin.ResultKt.throwOnFailure(r7)
            goto L68
        L50:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L58:
            kotlin.ResultKt.throwOnFailure(r7)
            if (r6 == 0) goto L6f
            br.com.xpinc.pix.pix_receipts.base.data.IPixReceiptRepository r7 = r5.IsEnabledMessage
            r1.ColorUtils = r4
            java.lang.Object r7 = r7.IsEnabledMessageCompanion(r6, r1)
            if (r7 != r2) goto L68
            return r2
        L68:
            br.com.xpinc.pix.pix_service.model.PixReceiptResponse r7 = (br.com.xpinc.pix.pix_service.model.PixReceiptResponse) r7
            br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt r6 = br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractorKt.ColorUtils(r7)
            return r6
        L6f:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "id is null!, at least one might be not null"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_receipts.base.domain.PixReceiptInteractor.ColorUtilsCompanion(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
