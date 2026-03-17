package br.com.xpinc.pdfviewer.domain;

import android.net.Uri;
import androidx.documentfile.provider.DocumentFile;
import br.com.xpinc.mobile.commons.mvp.BaseMvpPresenter;
import br.com.xpinc.mobile.commons.mvp.BaseMvpView;
import io.reactivex.Single;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract;", "", "IPresenter", "IView", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PDFViewerContract {

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Ljava/io/InputStream;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "p1", "p2", "Landroidx/documentfile/provider/DocumentFile;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/io/InputStream;Landroid/net/Uri;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Single<DocumentFile> ColorUtilsCompanion(String p0, InputStream p1, Uri p2);

        Single<Pair<Boolean, InputStream>> IsEnabledMessage(String p0);

        Single<Uri> IsEnabledMessageCompanion();
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IPresenter;", "Lbr/com/xpinc/mobile/commons/mvp/BaseMvpPresenter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<ResponseBody>> ColorUtils(String p0);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IView;", "Lbr/com/xpinc/mobile/commons/mvp/BaseMvpView;", "", "Messages_gKt", "()V", "FlutterError", "ColorUtilsCompanion", "Landroidx/documentfile/provider/DocumentFile;", "p0", "", "p1", "(Landroidx/documentfile/provider/DocumentFile;Ljava/lang/String;)V", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "ToggleMessage", "Landroid/net/Uri;", "IsEnabledMessage", "(Landroid/net/Uri;)V", "(Landroidx/documentfile/provider/DocumentFile;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ColorUtilsCompanion();

        void FlutterError();

        void FlutterError(DocumentFile p0, String p1);

        void IsEnabledMessage(Uri p0);

        void IsEnabledMessage(DocumentFile p0);

        void IsEnabledMessageCompanion();

        void Messages_gKt();

        void ToggleMessage();

        void WakelockPlusApiCompanion();
    }
}
