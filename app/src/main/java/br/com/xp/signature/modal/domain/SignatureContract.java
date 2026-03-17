package br.com.xp.signature.modal.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.components.keyboard.model.KeyResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/signature/modal/domain/SignatureContract;", "", "IView", "IPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SignatureContract {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/signature/modal/domain/SignatureContract$IInteractor;", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "", "Lbr/com/xp/components/keyboard/model/Key;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Single<Pair<Integer, List<Key>>> IsEnabledMessageCompanion();
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/signature/modal/domain/SignatureContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/signature/modal/domain/SignatureContract$IRepository;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xp/components/keyboard/model/KeyResponse;", "ColorUtilsCompanion", "()Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<List<KeyResponse>>> ColorUtilsCompanion();
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\b"}, d2 = {"Lbr/com/xp/signature/modal/domain/SignatureContract$IView;", "", "", "Lbr/com/xp/components/keyboard/model/Key;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "()V", "ColorUtils", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView {
        void ColorUtils();

        void ColorUtilsCompanion();

        void FlutterError();

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(List<Key> p0);
    }
}
