package br.com.xpinc.acquisition.widgets.pdf.domain.mapper;

import br.com.xpinc.acquisition.commons.mapper.IMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/domain/mapper/PdfViewerDomainMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lokhttp3/ResponseBody;", "", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lokhttp3/ResponseBody;)[B"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerDomainMapper implements IMapper<ResponseBody, byte[]> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Inject
    public PdfViewerDomainMapper() {
    }

    @Override // br.com.xpinc.acquisition.commons.mapper.IMapper
    public final /* synthetic */ byte[] map(ResponseBody responseBody) throws Exception {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        ResponseBody responseBody2 = responseBody;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(responseBody2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        byte[] bArrColorUtilsCompanion = ColorUtilsCompanion(responseBody2);
        int i3 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return bArrColorUtilsCompanion;
    }

    public static byte[] ColorUtilsCompanion(ResponseBody p0) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        byte[] bArrBytes = p0.bytes();
        Intrinsics.checkNotNullExpressionValue(bArrBytes, "");
        int i4 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bArrBytes;
    }
}
