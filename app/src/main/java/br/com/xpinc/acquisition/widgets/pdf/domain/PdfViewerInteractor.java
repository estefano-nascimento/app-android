package br.com.xpinc.acquisition.widgets.pdf.domain;

import br.com.xpinc.acquisition.widgets.pdf.data.IPdfViewerRepository;
import br.com.xpinc.acquisition.widgets.pdf.domain.mapper.PdfViewerDomainMapper;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/widgets/pdf/domain/PdfViewerInteractor;", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/IPdfViewerInteractor;", "Lbr/com/xpinc/acquisition/widgets/pdf/data/IPdfViewerRepository;", "p0", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/mapper/PdfViewerDomainMapper;", "p1", "<init>", "(Lbr/com/xpinc/acquisition/widgets/pdf/data/IPdfViewerRepository;Lbr/com/xpinc/acquisition/widgets/pdf/domain/mapper/PdfViewerDomainMapper;)V", "", "Lio/reactivex/Single;", "", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/widgets/pdf/data/IPdfViewerRepository;", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/widgets/pdf/domain/mapper/PdfViewerDomainMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerInteractor implements IPdfViewerInteractor {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final PdfViewerDomainMapper ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IPdfViewerRepository ColorUtils;

    @Inject
    public PdfViewerInteractor(IPdfViewerRepository iPdfViewerRepository, PdfViewerDomainMapper pdfViewerDomainMapper) {
        Intrinsics.checkNotNullParameter(iPdfViewerRepository, "");
        Intrinsics.checkNotNullParameter(pdfViewerDomainMapper, "");
        this.ColorUtils = iPdfViewerRepository;
        this.ColorUtilsCompanion = pdfViewerDomainMapper;
    }

    private static final byte[] ColorUtils(PdfViewerInteractor pdfViewerInteractor, ResponseBody responseBody) throws Exception {
        byte[] bArrColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pdfViewerInteractor, "");
            Intrinsics.checkNotNullParameter(responseBody, "");
            PdfViewerDomainMapper pdfViewerDomainMapper = pdfViewerInteractor.ColorUtilsCompanion;
            bArrColorUtilsCompanion = PdfViewerDomainMapper.ColorUtilsCompanion(responseBody);
            int i3 = 22 / 0;
        } else {
            Intrinsics.checkNotNullParameter(pdfViewerInteractor, "");
            Intrinsics.checkNotNullParameter(responseBody, "");
            PdfViewerDomainMapper pdfViewerDomainMapper2 = pdfViewerInteractor.ColorUtilsCompanion;
            bArrColorUtilsCompanion = PdfViewerDomainMapper.ColorUtilsCompanion(responseBody);
        }
        int i4 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bArrColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final byte[] ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        byte[] bArr = (byte[]) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bArr;
    }

    @Override // br.com.xpinc.acquisition.widgets.pdf.domain.IPdfViewerInteractor
    public final Single<byte[]> FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<ResponseBody> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.acquisition.widgets.pdf.domain.PdfViewerInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Exception {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                byte[] bArrIsEnabledMessage = PdfViewerInteractor.IsEnabledMessage(this.ColorUtilsCompanion, (ResponseBody) obj);
                int i5 = IsEnabledMessageCompanion + 95;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 53 / 0;
                }
                return bArrIsEnabledMessage;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.acquisition.widgets.pdf.domain.PdfViewerInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 73;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    PdfViewerInteractor.IsEnabledMessageCompanion(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                byte[] bArrIsEnabledMessageCompanion = PdfViewerInteractor.IsEnabledMessageCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 53;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return bArrIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ byte[] IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        byte[] bArrColorUtils = ColorUtils(function1, obj);
        int i3 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return bArrColorUtils;
    }

    public static /* synthetic */ byte[] IsEnabledMessage(PdfViewerInteractor pdfViewerInteractor, ResponseBody responseBody) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArrColorUtils = ColorUtils(pdfViewerInteractor, responseBody);
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bArrColorUtils;
    }
}
