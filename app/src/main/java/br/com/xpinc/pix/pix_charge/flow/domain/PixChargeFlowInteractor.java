package br.com.xpinc.pix.pix_charge.flow.domain;

import br.com.xpinc.pix.pix_charge.flow.data.IPixChargeFlowRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/domain/PixChargeFlowInteractor;", "Lbr/com/xpinc/pix/pix_charge/flow/domain/IPixChargeFlowInteractor;", "Lbr/com/xpinc/pix/pix_charge/flow/data/IPixChargeFlowRepository;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_charge/flow/data/IPixChargeFlowRepository;)V", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "ColorUtils", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_charge/flow/data/IPixChargeFlowRepository;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeFlowInteractor implements IPixChargeFlowInteractor {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IPixChargeFlowRepository IsEnabledMessage;

    @Inject
    public PixChargeFlowInteractor(IPixChargeFlowRepository iPixChargeFlowRepository) {
        Intrinsics.checkNotNullParameter(iPixChargeFlowRepository, "");
        this.IsEnabledMessage = iPixChargeFlowRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    @Override // br.com.xpinc.pix.pix_charge.flow.domain.IPixChargeFlowInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest r6, kotlin.coroutines.Continuation<? super br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData> r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r7 instanceof br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor$generateQrCode$1
            if (r1 == 0) goto L28
            int r1 = br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor.ColorUtils
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L22
            r1 = r7
            br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor$generateQrCode$1 r1 = (br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor$generateQrCode$1) r1
            int r2 = r1.IsEnabledMessage
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L28
            int r7 = r1.IsEnabledMessage
            int r7 = r7 + r3
            r1.IsEnabledMessage = r7
            goto L2d
        L22:
            br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor$generateQrCode$1 r7 = (br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor$generateQrCode$1) r7
            int r6 = r7.IsEnabledMessage
            r6 = 0
            throw r6
        L28:
            br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor$generateQrCode$1 r1 = new br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor$generateQrCode$1
            r1.<init>(r5, r7)
        L2d:
            java.lang.Object r7 = r1.ColorUtils
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.IsEnabledMessage
            r4 = 1
            if (r3 == 0) goto L53
            int r6 = br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor.FlutterError
            int r6 = r6 + 39
            int r2 = r6 % 128
            br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor.ColorUtils = r2
            int r6 = r6 % r0
            if (r3 != r4) goto L4b
            java.lang.Object r6 = r1.ColorUtilsCompanion
            br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest r6 = (br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L4b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L53:
            kotlin.ResultKt.throwOnFailure(r7)
            br.com.xpinc.pix.pix_charge.flow.data.IPixChargeFlowRepository r7 = r5.IsEnabledMessage
            r1.ColorUtilsCompanion = r6
            r1.IsEnabledMessage = r4
            java.lang.Object r7 = r7.ColorUtilsCompanion(r6, r1)
            if (r7 != r2) goto L63
            return r2
        L63:
            br.com.xpinc.pix.pix_service.model.QrCodeDataResponse r7 = (br.com.xpinc.pix.pix_service.model.QrCodeDataResponse) r7
            br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData r6 = br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractorKt.IsEnabledMessage(r7, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor.ColorUtils(br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
