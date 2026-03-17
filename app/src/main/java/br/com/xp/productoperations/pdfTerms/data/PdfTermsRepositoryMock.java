package br.com.xp.productoperations.pdfTerms.data;

import android.content.Context;
import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import br.com.xp.shared.extensions.ContextExtensionKt;
import io.reactivex.Single;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/data/PdfTermsRepositoryMock;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "Lio/reactivex/Single;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Landroid/content/Context;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfTermsRepositoryMock implements PdfTermsContract.IRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    @Inject
    public PdfTermsRepositoryMock(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }

    @Override // br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract.IRepository
    public final Single<ResponseBody> ColorUtils(String p0) throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<ResponseBody> singleJust = Single.just(ResponseBody.create(MediaType.parse("application/pdf"), ContextExtensionKt.ColorUtils(this.ColorUtilsCompanion, "pdf_sample.json")));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = ColorUtilsCompanion + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }
}
