package br.com.xp.push.pendingItem.fragments.editOrder.domain;

import android.content.Intent;
import br.com.xp.base.BaseMvpPresenter;
import br.com.xp.base.BaseMvpView;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.summary.domain.model.PendingEditOrderItem;
import br.com.xp.push.summary.domain.model.PendingItem;
import io.reactivex.Single;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract;", "", "IView", "IPresenter", "IInteractor", "IRepository"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface EditOrderViewContract {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\fJ-\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "FlutterError", "(Ljava/lang/String;)Z", "ColorUtilsCompanion", "p1", "(ILjava/lang/String;)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IInteractor {
        Pair<Boolean, String> ColorUtilsCompanion(int p0, String p1);

        boolean ColorUtilsCompanion(String p0);

        boolean FlutterError(String p0);

        Single<Pair<Integer, PendingEditOrderItem>> IsEnabledMessageCompanion(String p0);
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\u0010\u0010\u0013J-\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u0003\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0005\u0010\u0015"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;", "Lbr/com/xp/base/BaseMvpPresenter;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "", "p1", "(Ljava/lang/String;Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "IsEnabledMessage", "(Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;)V", "", "Landroid/content/Intent;", "p2", "FlutterError", "(IILandroid/content/Intent;)V", "", "(Z)V", "Lkotlin/Pair;", "(ILjava/lang/String;)Lkotlin/Pair;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IPresenter extends BaseMvpPresenter {
        void FlutterError(int p0, int p1, Intent p2);

        void FlutterError(boolean p0);

        void IsEnabledMessage(PendingEditOrderItem p0);

        Pair<Boolean, String> IsEnabledMessageCompanion(int p0, String p1);

        void IsEnabledMessageCompanion(PendingItem p0);

        void IsEnabledMessageCompanion(String p0, PendingItem p1);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IRepository;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IRepository {
        Single<Response<PendingEditOrderItem>> ColorUtils(String p0);
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\t\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH&¢\u0006\u0004\b\t\u0010\u000fJ\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0010J)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00112\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H&¢\u0006\u0004\b\u0006\u0010\u0014J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0011H&¢\u0006\u0004\b\r\u0010\u0015J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0016H&¢\u0006\u0004\b\r\u0010\u0017J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\fJ\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0010J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0010J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0007J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u0005H&¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u0018\u001a\u00020\u0005H&¢\u0006\u0004\b\u0018\u0010\f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IView;", "Lbr/com/xp/base/BaseMvpView;", "", "p0", "p1", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "IsEnabledMessage", "(Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;)V", "ToggleMessage", "()V", "FlutterError", "", "(II)V", "(Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;Ljava/lang/String;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Ljava/util/ArrayList;)V", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "", "(Ljava/lang/String;Z)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface IView extends BaseMvpView {
        void ColorUtils();

        void ColorUtils(PendingEditOrderItem p0, String p1);

        void ColorUtils(PendingItem p0, ArrayList<Key> p1);

        void ColorUtils(String p0, String p1);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(String p0, String p1);

        void FlutterError();

        void FlutterError(PendingEditOrderItem p0, String p1);

        void FlutterError(PendingItem p0);

        void FlutterError(String p0, boolean p1);

        void IsEnabledMessage();

        void IsEnabledMessage(int p0, int p1);

        void IsEnabledMessage(PendingEditOrderItem p0);

        void IsEnabledMessage(PendingEditOrderItem p0, String p1);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(PendingEditOrderItem p0, String p1);

        void ToggleMessage();

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class DefaultImpls {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void ColorUtils$default(IView iView, PendingItem pendingItem, ArrayList arrayList, int i, Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onButtonAcceptClicked");
                }
                if ((i & 2) != 0) {
                    arrayList = null;
                }
                iView.ColorUtils(pendingItem, (ArrayList<Key>) arrayList);
                int i5 = ColorUtilsCompanion + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 55 / 0;
                }
            }
        }
    }
}
