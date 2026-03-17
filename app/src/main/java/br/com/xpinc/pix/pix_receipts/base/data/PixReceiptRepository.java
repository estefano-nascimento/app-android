package br.com.xpinc.pix.pix_receipts.base.data;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.model.PixReceiptResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/base/data/PixReceiptRepository;", "Lbr/com/xpinc/pix/pix_receipts/base/data/IPixReceiptRepository;", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;)V", "", "Lbr/com/xpinc/pix/pix_service/model/PixReceiptResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixReceiptRepository implements IPixReceiptRepository {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IPixRequestHandler FlutterError;

    @Inject
    public PixReceiptRepository(IPixRequestHandler iPixRequestHandler) {
        Intrinsics.checkNotNullParameter(iPixRequestHandler, "");
        this.FlutterError = iPixRequestHandler;
    }

    @Override // br.com.xpinc.pix.pix_receipts.base.data.IPixReceiptRepository
    public final Object IsEnabledMessageCompanion(String str, Continuation<? super PixReceiptResponse> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError.FlutterError(str, continuation);
        }
        this.FlutterError.FlutterError(str, continuation);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
