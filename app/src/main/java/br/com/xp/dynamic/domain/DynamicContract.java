package br.com.xp.dynamic.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.dynamic.data.model.DynamicResponse;
import br.com.xp.dynamic.data.model.SimpleVO;
import io.reactivex.Flowable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicContract;", "", "IView", "IPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DynamicContract {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicContract$IInteractor;", "", "Lbr/com/xp/dynamic/data/model/DynamicResponse;", "T", "", "url", "Lio/reactivex/Flowable;", "Lkotlin/Pair;", "", "getDynamicView", "(Ljava/lang/String;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        <T extends DynamicResponse> Flowable<Pair<Integer, T>> getDynamicView(String url);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "", "", "simpleVOs", "", "screenName", "", "goToScreen", "(Ljava/util/List;Ljava/lang/String;)V", "backToScreen", "()V", "setScreenName", "(Ljava/lang/String;)V", "url", "getDynamicView", "getStackLabel", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        void backToScreen();

        void getDynamicView(String url);

        String getStackLabel();

        void goToScreen(List<? extends Object> simpleVOs, String screenName);

        void setScreenName(String screenName);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicContract$IRepository;", "", "Lbr/com/xp/dynamic/data/model/DynamicResponse;", "T", "", "url", "Lio/reactivex/Flowable;", "Lretrofit2/Response;", "getDynamicView", "(Ljava/lang/String;)Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        <T extends DynamicResponse> Flowable<Response<T>> getDynamicView(String url);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "vos", "", "goToView", "(Ljava/util/List;)V", "backToView", "finishView", "()V", "", "screenName", "setScreenName", "(Ljava/lang/String;)V", "showError", "removeError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void backToView(List<? extends SimpleVO> vos);

        void finishView();

        void goToView(List<? extends SimpleVO> vos);

        void removeError();

        void setScreenName(String screenName);

        void showError();
    }
}
