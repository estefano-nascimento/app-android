package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.editOrder.data.EditOrderViewRepository;
import br.com.xp.push.pendingItem.fragments.editOrder.data.service.EditOrderViewService;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewInteractor;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewModule;", "", "<init>", "()V", "Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewPresenter;", "p0", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewPresenter;)Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IInteractor;", "ColorUtilsCompanion", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewInteractor;)Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IView;", "ColorUtils", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewFragment;)Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IView;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class EditOrderViewModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract EditOrderViewContract.IView ColorUtils(EditOrderViewFragment p0);

    @Binds
    public abstract EditOrderViewContract.IInteractor ColorUtilsCompanion(EditOrderViewInteractor p0);

    @Binds
    public abstract EditOrderViewContract.IPresenter IsEnabledMessageCompanion(EditOrderViewPresenter p0);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/push/pendingItem/fragments/editOrder/data/service/EditOrderViewService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/pendingItem/fragments/editOrder/data/service/EditOrderViewService;", "Landroid/content/Context;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IRepository;", "IsEnabledMessage", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/data/service/EditOrderViewService;Landroid/content/Context;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final EditOrderViewService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(EditOrderViewService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            EditOrderViewService editOrderViewService = (EditOrderViewService) objIsEnabledMessage;
            int i4 = FlutterError + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return editOrderViewService;
        }

        @Provides
        @JvmStatic
        public final EditOrderViewContract.IRepository IsEnabledMessage(EditOrderViewService p0, Context p1, Moshi p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            EditOrderViewRepository editOrderViewRepository = new EditOrderViewRepository(p0);
            int i2 = ColorUtilsCompanion + 33;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 18 / 0;
            }
            return editOrderViewRepository;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final EditOrderViewService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(retrofit);
        }
        companion.ColorUtilsCompanion(retrofit);
        throw null;
    }

    @Provides
    @JvmStatic
    public static final EditOrderViewContract.IRepository ColorUtilsCompanion(EditOrderViewService editOrderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage(editOrderViewService, context, moshi);
            throw null;
        }
        EditOrderViewContract.IRepository iRepositoryIsEnabledMessage = INSTANCE.IsEnabledMessage(editOrderViewService, context, moshi);
        int i3 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iRepositoryIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 97;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
