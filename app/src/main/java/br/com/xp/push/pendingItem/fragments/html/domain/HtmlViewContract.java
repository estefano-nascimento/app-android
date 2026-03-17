package br.com.xp.push.pendingItem.fragments.html.domain;

import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract;", "", "IPresenter", "IInteractor", "IView"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface HtmlViewContract {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0005"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IInteractor;", "", "Lkotlin/Pair;", "", "IsEnabledMessageCompanion", "()Lkotlin/Pair;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Pair<String, String> IsEnabledMessage();

        Pair<String, String> IsEnabledMessageCompanion();
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J;\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "", "p0", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "p1", "", "ColorUtils", "(Ljava/lang/String;Ljava/util/HashMap;)V", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ColorUtils(String p0, HashMap<String, String> p1);

        void IsEnabledMessageCompanion(String p0);

        void IsEnabledMessageCompanion(String p0, String p1);
    }
}
