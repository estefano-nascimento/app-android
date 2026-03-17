package br.com.xpinc.pdfviewer.data;

import android.os.Process;
import br.com.xpinc.pdfviewer.data.service.PDFViewerService;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/pdfviewer/data/PdfViewerRepositoryImpl;", "Lbr/com/xpinc/pdfviewer/data/PdfViewerV2Repository;", "Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;", "p0", "<init>", "(Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/pdfviewer/data/service/PDFViewerService;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerRepositoryImpl implements PdfViewerV2Repository {
    public static int ColorUtils = 0;
    private static int FlutterError = 0;
    public static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PDFViewerService ColorUtils;

    @Inject
    public PdfViewerRepositoryImpl(PDFViewerService pDFViewerService) {
        Intrinsics.checkNotNullParameter(pDFViewerService, "");
        this.ColorUtils = pDFViewerService;
    }

    @Override // br.com.xpinc.pdfviewer.data.PdfViewerV2Repository
    public final Single<Response<ResponseBody>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.ColorUtils.FlutterError(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError(p0);
        throw null;
    }

    public static int FlutterError() {
        int i = ColorUtils;
        int i2 = i % 8743451;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int iMyTid = Process.myTid();
        IsEnabledMessage = iMyTid;
        return iMyTid;
    }
}
