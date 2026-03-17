package br.com.xp.push.pendingItem.fragments.rolloutOrder.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.RolloutOrderViewRepository;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.data.service.RolloutOrderViewService;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewContract;
import br.com.xp.push.pendingItem.fragments.rolloutOrder.domain.RolloutOrderViewInteractor;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewPresenter;", "p0", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IPresenter;", "ColorUtils", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewPresenter;)Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IInteractor;", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewInteractor;)Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IView;", "IsEnabledMessage", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewFragment;)Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RolloutOrderViewModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract RolloutOrderViewContract.IInteractor ColorUtils(RolloutOrderViewInteractor p0);

    @Binds
    public abstract RolloutOrderViewContract.IPresenter ColorUtils(RolloutOrderViewPresenter p0);

    @Binds
    public abstract RolloutOrderViewContract.IView IsEnabledMessage(RolloutOrderViewFragment p0);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0007\u0010\u000e"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/presentation/RolloutOrderViewModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/service/RolloutOrderViewService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/service/RolloutOrderViewService;", "Landroid/content/Context;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IRepository;", "(Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/data/service/RolloutOrderViewService;Landroid/content/Context;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/push/pendingItem/fragments/rolloutOrder/domain/RolloutOrderViewContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final RolloutOrderViewService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(RolloutOrderViewService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(RolloutOrderViewService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            RolloutOrderViewService rolloutOrderViewService = (RolloutOrderViewService) objIsEnabledMessage2;
            int i3 = IsEnabledMessageCompanion + 119;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 47 / 0;
            }
            return rolloutOrderViewService;
        }

        @Provides
        @JvmStatic
        public final RolloutOrderViewContract.IRepository FlutterError(RolloutOrderViewService p0, Context p1, Moshi p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            RolloutOrderViewRepository rolloutOrderViewRepository = new RolloutOrderViewRepository(p0);
            int i2 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 21 / 0;
            }
            return rolloutOrderViewRepository;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final RolloutOrderViewService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewService rolloutOrderViewServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = FlutterError + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return rolloutOrderViewServiceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final RolloutOrderViewContract.IRepository IsEnabledMessageCompanion(RolloutOrderViewService rolloutOrderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RolloutOrderViewContract.IRepository iRepositoryFlutterError = INSTANCE.FlutterError(rolloutOrderViewService, context, moshi);
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iRepositoryFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
