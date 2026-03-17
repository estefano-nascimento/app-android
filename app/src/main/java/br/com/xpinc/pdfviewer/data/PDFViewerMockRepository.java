package br.com.xpinc.pdfviewer.data;

import android.content.Context;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import io.reactivex.Single;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/pdfviewer/data/PDFViewerMockRepository;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Landroid/content/Context;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PDFViewerMockRepository implements PDFViewerContract.IRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    @Inject
    public PDFViewerMockRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IRepository
    public final Single<Response<ResponseBody>> ColorUtils(String p0) throws IOException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        InputStream inputStreamOpen = this.IsEnabledMessageCompanion.getAssets().open("pdf_sample.json");
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            Single<Response<ResponseBody>> singleJust = Single.just(Response.ColorUtilsCompanion(ResponseBody.create(MediaType.parse("application/pdf"), text)));
            Intrinsics.checkNotNullExpressionValue(singleJust, "");
            int i2 = ColorUtils + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return singleJust;
        } finally {
        }
    }
}
