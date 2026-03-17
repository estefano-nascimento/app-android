package br.com.xpinc.acquisition.widgets.pdf.data;

import br.com.xpinc.acquisition.widgets.pdf.data.exception.PdfViewerException;
import br.com.xpinc.acquisition.widgets.pdf.data.mapper.PdfViewerDataMapper;
import br.com.xpinc.acquisition.widgets.pdf.data.service.PdfViewerService;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/data/PdfViewerRepository;", "Lbr/com/xpinc/acquisition/widgets/pdf/data/IPdfViewerRepository;", "Lbr/com/xpinc/acquisition/widgets/pdf/data/service/PdfViewerService;", "p0", "Lbr/com/xpinc/acquisition/widgets/pdf/data/mapper/PdfViewerDataMapper;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/widgets/pdf/data/service/PdfViewerService;Lbr/com/xpinc/acquisition/widgets/pdf/data/mapper/PdfViewerDataMapper;)V", "", "Lio/reactivex/Single;", "Lokhttp3/ResponseBody;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xpinc/acquisition/widgets/pdf/data/service/PdfViewerService;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/widgets/pdf/data/mapper/PdfViewerDataMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerRepository implements IPdfViewerRepository {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PdfViewerService ColorUtilsCompanion;
    private final PdfViewerDataMapper IsEnabledMessage;

    @Inject
    public PdfViewerRepository(PdfViewerService pdfViewerService, PdfViewerDataMapper pdfViewerDataMapper) {
        Intrinsics.checkNotNullParameter(pdfViewerService, "");
        Intrinsics.checkNotNullParameter(pdfViewerDataMapper, "");
        this.ColorUtilsCompanion = pdfViewerService;
        this.IsEnabledMessage = pdfViewerDataMapper;
    }

    private static final ResponseBody IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ResponseBody) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ResponseBody responseBody = (ResponseBody) function1.invoke(obj);
        int i3 = 5 / 0;
        return responseBody;
    }

    @Override // br.com.xpinc.acquisition.widgets.pdf.data.IPdfViewerRepository
    public final Single<ResponseBody> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleFlutterError = this.ColorUtilsCompanion.FlutterError(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.data.PdfViewerRepository$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws PdfViewerException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ResponseBody responseBodyColorUtilsCompanion = PdfViewerRepository.ColorUtilsCompanion(this.ColorUtilsCompanion, (Response) obj);
                int i5 = IsEnabledMessageCompanion + 69;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return responseBodyColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.acquisition.widgets.pdf.data.PdfViewerRepository$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return PdfViewerRepository.IsEnabledMessageCompanion(function12, obj);
                }
                PdfViewerRepository.IsEnabledMessageCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 11 / 0;
        }
        return map;
    }

    private static final ResponseBody ColorUtils(PdfViewerRepository pdfViewerRepository, Response response) throws PdfViewerException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerRepository, "");
        Intrinsics.checkNotNullParameter(response, "");
        PdfViewerDataMapper pdfViewerDataMapper = pdfViewerRepository.IsEnabledMessage;
        ResponseBody responseBodyIsEnabledMessageCompanion = PdfViewerDataMapper.IsEnabledMessageCompanion(response);
        if (responseBodyIsEnabledMessageCompanion == null) {
            throw new PdfViewerException(response.rawResponse.code());
        }
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return responseBodyIsEnabledMessageCompanion;
    }

    public static /* synthetic */ ResponseBody IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ResponseBody responseBodyIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return responseBodyIsEnabledMessage;
    }

    public static /* synthetic */ ResponseBody ColorUtilsCompanion(PdfViewerRepository pdfViewerRepository, Response response) throws PdfViewerException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ResponseBody responseBodyColorUtils = ColorUtils(pdfViewerRepository, response);
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return responseBodyColorUtils;
    }
}
