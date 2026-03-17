package br.com.xp.productoperations.pdfTerms.domain;

import br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsInteractor;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IInteractor;", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;", "p0", "<init>", "(Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;)V", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Ljava/io/InputStream;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "FlutterError", "Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfTermsInteractor implements PdfTermsContract.IInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PdfTermsContract.IRepository ColorUtils;

    @Inject
    public PdfTermsInteractor(PdfTermsContract.IRepository iRepository) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        this.ColorUtils = iRepository;
    }

    private static final Pair FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (Pair) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xp.productoperations.pdfTerms.domain.PdfTermsContract.IInteractor
    public final Single<Pair<Boolean, InputStream>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<ResponseBody> singleColorUtils = this.ColorUtils.ColorUtils(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xp.productoperations.pdfTerms.domain.PdfTermsInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                ColorUtilsCompanion = i3 % 128;
                ResponseBody responseBody = (ResponseBody) obj;
                if (i3 % 2 == 0) {
                    return PdfTermsInteractor.m306$r8$lambda$SLZtAjSBL4pkSBni7n9HFpLk8o(responseBody);
                }
                PdfTermsInteractor.m306$r8$lambda$SLZtAjSBL4pkSBni7n9HFpLk8o(responseBody);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.productoperations.pdfTerms.domain.PdfTermsInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return PdfTermsInteractor.$r8$lambda$k6EsHKARRBaXthSIzTeag71ur1k(function12, obj);
                }
                PdfTermsInteractor.$r8$lambda$k6EsHKARRBaXthSIzTeag71ur1k(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair ColorUtils(ResponseBody responseBody) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(responseBody, "");
        Pair pair = new Pair(Boolean.TRUE, responseBody.byteStream());
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$k6EsHKARRBaXthSIzTeag71ur1k(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return pairFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$SLZtAjSBL4pkSBni7n9HFpLk8-o, reason: not valid java name */
    public static /* synthetic */ Pair m306$r8$lambda$SLZtAjSBL4pkSBni7n9HFpLk8o(ResponseBody responseBody) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtils = ColorUtils(responseBody);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        int i5 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pairColorUtils;
    }
}
