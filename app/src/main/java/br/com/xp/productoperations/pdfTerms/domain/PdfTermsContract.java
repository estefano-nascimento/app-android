package br.com.xp.productoperations.pdfTerms.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import io.reactivex.Single;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Pair;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract;", "", "IPresenter", "IView", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PdfTermsContract {

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Ljava/io/InputStream;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Single<Pair<Boolean, InputStream>> IsEnabledMessage(String p0);
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<ResponseBody> ColorUtils(String p0);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/pdfTerms/domain/PdfTermsContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "Ljava/io/InputStream;", "p0", "", "ColorUtilsCompanion", "(Ljava/io/InputStream;)V", "FlutterError", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ColorUtilsCompanion(InputStream p0);

        void FlutterError();
    }
}
