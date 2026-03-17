package br.com.xpinc.acquisition.widgets.pdf.data.mapper;

import br.com.xpinc.acquisition.commons.mapper.INullableMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/data/mapper/PdfViewerDataMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/INullableMapper;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lretrofit2/Response;)Lokhttp3/ResponseBody;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerDataMapper implements INullableMapper<Response<ResponseBody>, ResponseBody> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public PdfViewerDataMapper() {
    }

    public static ResponseBody IsEnabledMessageCompanion(Response<ResponseBody> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ResponseBody responseBody = p0.body;
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return responseBody;
    }
}
