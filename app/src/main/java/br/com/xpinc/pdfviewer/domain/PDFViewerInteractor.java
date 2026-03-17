package br.com.xpinc.pdfviewer.domain;

import android.net.Uri;
import androidx.documentfile.provider.DocumentFile;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PDFViewerInteractor;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IInteractor;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;", "p0", "Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;", "p1", "<init>", "(Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;)V", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Ljava/io/InputStream;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "p2", "Landroidx/documentfile/provider/DocumentFile;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/io/InputStream;Landroid/net/Uri;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;", "Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PDFViewerInteractor implements PDFViewerContract.IInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PDFViewerContract.IRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DocumentFileRepository ColorUtils;

    @Inject
    public PDFViewerInteractor(PDFViewerContract.IRepository iRepository, DocumentFileRepository documentFileRepository) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        Intrinsics.checkNotNullParameter(documentFileRepository, "");
        this.ColorUtilsCompanion = iRepository;
        this.ColorUtils = documentFileRepository;
    }

    private static final Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return pair;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IInteractor
    public final Single<Pair<Boolean, InputStream>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleColorUtils = this.ColorUtilsCompanion.ColorUtils(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.pdfviewer.domain.PDFViewerInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                ColorUtilsCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    return PDFViewerInteractor.FlutterError(response);
                }
                PDFViewerInteractor.FlutterError(response);
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xpinc.pdfviewer.domain.PDFViewerInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return PDFViewerInteractor.FlutterError(function12, obj);
                }
                PDFViewerInteractor.FlutterError(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Pair IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        boolean zIsSuccessful = response.rawResponse.isSuccessful();
        T t = response.body;
        Intrinsics.checkNotNull(t);
        Pair pair = new Pair(Boolean.valueOf(zIsSuccessful), ((ResponseBody) t).byteStream());
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return pair;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IInteractor
    public final Single<Uri> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<Uri> singleIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IInteractor
    public final Single<DocumentFile> ColorUtilsCompanion(String p0, InputStream p1, Uri p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            this.ColorUtils.ColorUtils(p0, "application/pdf", p1, p2);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Single<DocumentFile> singleColorUtils = this.ColorUtils.ColorUtils(p0, "application/pdf", p1, p2);
        int i3 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleColorUtils;
    }

    public static /* synthetic */ Pair FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return pairIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Pair FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Pair pairIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pairIsEnabledMessage;
    }
}
