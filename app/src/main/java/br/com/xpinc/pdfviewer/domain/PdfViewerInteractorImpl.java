package br.com.xpinc.pdfviewer.domain;

import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepository;
import br.com.xpinc.pdfviewer.data.PdfViewerV2Repository;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PdfViewerInteractorImpl;", "Lbr/com/xpinc/pdfviewer/domain/PdfViewerV2Interactor;", "Lbr/com/xpinc/pdfviewer/data/PdfViewerV2Repository;", "p0", "Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;", "p1", "<init>", "(Lbr/com/xpinc/pdfviewer/data/PdfViewerV2Repository;Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;)V", "", "Lio/reactivex/Single;", "Ljava/io/File;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Ljava/io/InputStream;", "FlutterError", "(Ljava/lang/String;Ljava/io/InputStream;)Lio/reactivex/Single;", "Lbr/com/xpinc/pdfviewer/data/PdfViewerV2Repository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/documentfile/data/DocumentFileRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerInteractorImpl implements PdfViewerV2Interactor {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PdfViewerV2Repository IsEnabledMessageCompanion;
    private final DocumentFileRepository IsEnabledMessage;

    @Inject
    public PdfViewerInteractorImpl(PdfViewerV2Repository pdfViewerV2Repository, DocumentFileRepository documentFileRepository) {
        Intrinsics.checkNotNullParameter(pdfViewerV2Repository, "");
        Intrinsics.checkNotNullParameter(documentFileRepository, "");
        this.IsEnabledMessageCompanion = pdfViewerV2Repository;
        this.IsEnabledMessage = documentFileRepository;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PdfViewerInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PdfViewerV2Interactor
    public final Single<File> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.pdfviewer.domain.PdfViewerInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws IOException {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = PdfViewerInteractorImpl.FlutterError(this.ColorUtilsCompanion, (Response) obj);
                int i5 = ColorUtils + 5;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = singleIsEnabledMessage.flatMap(new Function() { // from class: br.com.xpinc.pdfviewer.domain.PdfViewerInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = PdfViewerInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 94 / 0;
                }
                return singleSourceIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 93 / 0;
        }
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final SingleSource ColorUtilsCompanion(PdfViewerInteractorImpl pdfViewerInteractorImpl, Response response) throws IOException {
        InputStream inputStreamByteStream;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerInteractorImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        ResponseBody responseBody = (ResponseBody) response.body;
        InputStream inputStream = null;
        if (responseBody != null) {
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            inputStreamByteStream = responseBody.byteStream();
        } else {
            inputStreamByteStream = null;
        }
        if (response.rawResponse.isSuccessful()) {
            int i4 = IsEnabledMessageCompanion + 73;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            inputStream = inputStreamByteStream;
        }
        if (inputStream != null) {
            int i6 = ColorUtilsCompanion + 69;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Single<File> singleFlutterError = pdfViewerInteractorImpl.FlutterError(".pdf", inputStream);
            if (singleFlutterError != null) {
                return singleFlutterError;
            }
        }
        throw new IOException("Could not possible to download the pdf.");
    }

    private Single<File> FlutterError(String p0, InputStream p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            return this.IsEnabledMessage.ColorUtilsCompanion(p0, p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Single<File> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0, p1);
        int i3 = 33 / 0;
        return singleColorUtilsCompanion;
    }

    static {
        int i = ToggleMessageCompanion + 69;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(PdfViewerInteractorImpl pdfViewerInteractorImpl, Response response) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(pdfViewerInteractorImpl, response);
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceColorUtilsCompanion;
        }
        throw null;
    }
}
