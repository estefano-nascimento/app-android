package br.com.xp.push.pendingItem.fragments.order.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.order.data.OrderViewRepository;
import br.com.xp.push.pendingItem.fragments.order.data.service.OrderViewService;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewContract;
import br.com.xp.push.pendingItem.fragments.order.domain.OrderViewInteractor;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewPresenter;", "p0", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;", "FlutterError", "(Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewPresenter;)Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IInteractor;", "ColorUtilsCompanion", "(Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewInteractor;)Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IView;", "IsEnabledMessage", "(Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewFragment;)Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class OrderViewModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract OrderViewContract.IInteractor ColorUtilsCompanion(OrderViewInteractor p0);

    @Binds
    public abstract OrderViewContract.IPresenter FlutterError(OrderViewPresenter p0);

    @Binds
    public abstract OrderViewContract.IView IsEnabledMessage(OrderViewFragment p0);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/order/presentation/OrderViewModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/push/pendingItem/fragments/order/data/service/OrderViewService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/pendingItem/fragments/order/data/service/OrderViewService;", "Landroid/content/Context;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IRepository;", "IsEnabledMessage", "(Lbr/com/xp/push/pendingItem/fragments/order/data/service/OrderViewService;Landroid/content/Context;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/push/pendingItem/fragments/order/domain/OrderViewContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final OrderViewService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(OrderViewService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (OrderViewService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(OrderViewService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            throw null;
        }

        @Provides
        @JvmStatic
        public final OrderViewContract.IRepository IsEnabledMessage(OrderViewService p0, Context p1, Moshi p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            OrderViewRepository orderViewRepository = new OrderViewRepository(p0);
            int i2 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return orderViewRepository;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final OrderViewService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(retrofit);
        }
        companion.ColorUtilsCompanion(retrofit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final OrderViewContract.IRepository ColorUtils(OrderViewService orderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage(orderViewService, context, moshi);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        OrderViewContract.IRepository iRepositoryIsEnabledMessage = INSTANCE.IsEnabledMessage(orderViewService, context, moshi);
        int i3 = IsEnabledMessageCompanion + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iRepositoryIsEnabledMessage;
    }

    static {
        int i = FlutterError + 79;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
