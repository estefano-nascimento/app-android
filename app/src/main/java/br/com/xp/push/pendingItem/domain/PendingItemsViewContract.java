package br.com.xp.push.pendingItem.domain;

import android.content.Intent;
import br.com.xp.base.BaseMvpView;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.summary.domain.model.PendingItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004"}, d2 = {"Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract;", "", "IView", "IPresenter", "IInteractor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PendingItemsViewContract {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IInteractor;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\fJ)\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\n\u001a\u00020\t2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0006j\b\u0012\u0004\u0012\u00020\u0002`\u0015H&¢\u0006\u0004\b\n\u0010\u0016J\u000f\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0017"}, d2 = {"Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "", "p1", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "p2", "", "FlutterError", "(Lbr/com/xp/push/summary/domain/model/PendingItem;ZLjava/util/ArrayList;)V", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Z)V", "", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(IILandroid/content/Intent;)V", "", "", "ColorUtils", "(Ljava/util/List;Ljava/util/List;)V", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "()V", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter {
        void ColorUtils();

        void ColorUtils(List<Key> p0, List<PendingItem> p1);

        void ColorUtilsCompanion();

        void FlutterError(PendingItem p0, boolean p1);

        void FlutterError(PendingItem p0, boolean p1, ArrayList<Key> p2);

        void FlutterError(ArrayList<PendingItem> p0);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(int p0, int p1, Intent p2);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ'\u0010\u0007\u001a\u00020\u00042\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fH&¢\u0006\u0004\b\u0007\u0010\rJ\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\bJ\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0007\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0006J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0006J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H&¢\u0006\u0004\b\u0011\u0010\u0014"}, d2 = {"Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "", "(Ljava/lang/String;)V", "ColorUtils", "FlutterError", "WakelockPlusApiCompanion", "", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ColorUtils();

        void ColorUtils(PendingItem p0);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(PendingItem p0);

        void ColorUtilsCompanion(ArrayList<Key> p0);

        List<PendingItem> FlutterError();

        void FlutterError(PendingItem p0);

        void IsEnabledMessage();

        void IsEnabledMessage(PendingItem p0);

        void IsEnabledMessage(String p0);

        void IsEnabledMessage(ArrayList<Key> p0);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(PendingItem p0);

        void WakelockPlusApiCompanion(PendingItem p0);
    }
}
