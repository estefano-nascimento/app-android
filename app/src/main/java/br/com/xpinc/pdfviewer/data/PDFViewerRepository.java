package br.com.xpinc.pdfviewer.data;

import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f"}, d2 = {"Lbr/com/xpinc/pdfviewer/data/PDFViewerRepository;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;", "Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;", "p0", "<init>", "(Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PDFViewerRepository implements PDFViewerContract.IRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PDFViewerService ColorUtilsCompanion;

    @Inject
    public PDFViewerRepository(PDFViewerService pDFViewerService) {
        Intrinsics.checkNotNullParameter(pDFViewerService, "");
        this.ColorUtilsCompanion = pDFViewerService;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IRepository
    public final Single<Response<ResponseBody>> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtilsCompanion.FlutterError(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 20 / 0;
        return this.ColorUtilsCompanion.FlutterError(p0);
    }
}
