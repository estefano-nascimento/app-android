package br.com.xp.push.pendingItem.fragments.pdf.data;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import br.com.xp.shared.extensions.ContextExtensionKt;
import io.reactivex.Single;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/data/PdfViewRepositoryMock;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Landroid/content/Context;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewRepositoryMock implements PdfViewContract.IRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    @Inject
    public PdfViewRepositoryMock(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IRepository
    public final Single<Response<ResponseBody>> ColorUtils(String p0) throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleJust = Single.just(Response.ColorUtilsCompanion(ResponseBody.create(MediaType.parse("application/pdf"), ContextExtensionKt.ColorUtils(this.IsEnabledMessageCompanion, "pdf_sample.json"))));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = FlutterError + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }
}
