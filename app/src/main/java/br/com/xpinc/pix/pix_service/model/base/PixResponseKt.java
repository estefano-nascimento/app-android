package br.com.xpinc.pix.pix_service.model.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lbr/com/xpinc/pix/pix_service/model/base/PixResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_service/model/base/PixResponse;)Ljava/lang/Object;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PixResponseKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final <T> T ColorUtilsCompanion(PixResponse<T> pixResponse) throws PixServiceErrorException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pixResponse, "");
        if (!pixResponse.getErrorMessages().isEmpty()) {
            throw new PixServiceErrorException(pixResponse.getErrorMessages(), 0);
        }
        T result = pixResponse.getResult();
        if (result == null) {
            throw new PixServiceErrorException(pixResponse.getErrorMessages(), 0);
        }
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return result;
    }
}
