package br.com.xp.productoperations.pdfTerms.data;

import br.com.xp.productoperations.pdfTerms.data.service.PdfTermsService;
import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/data/PdfTermsRepository;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;", "Lbr/com/xp/productoperations/pdfTerms/data/service/PdfTermsService;", "p0", "<init>", "(Lbr/com/xp/productoperations/pdfTerms/data/service/PdfTermsService;)V", "", "Lio/reactivex/Single;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xp/productoperations/pdfTerms/data/service/PdfTermsService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfTermsRepository implements PdfTermsContract.IRepository {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PdfTermsService ColorUtils;

    @Inject
    public PdfTermsRepository(PdfTermsService pdfTermsService) {
        Intrinsics.checkNotNullParameter(pdfTermsService, "");
        this.ColorUtils = pdfTermsService;
    }

    @Override // br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract.IRepository
    public final Single<ResponseBody> ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<ResponseBody> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
        int i4 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }
}
