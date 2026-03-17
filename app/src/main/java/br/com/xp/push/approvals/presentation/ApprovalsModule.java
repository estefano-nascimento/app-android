package br.com.xp.push.approvals.presentation;

import android.content.Context;
import androidx.view.ViewModel;
import br.com.xp.push.approvals.data.ApprovalsAnalytics;
import br.com.xp.push.approvals.data.ApprovalsRepository;
import br.com.xp.push.approvals.data.service.ApprovalsService;
import br.com.xp.push.approvals.domain.ApprovalsContract;
import br.com.xp.push.approvals.domain.ApprovalsInteractor;
import br.com.xp.push.approvals.presentation.fragments.ApprovalsItemsFragment;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\u0011H'¢\u0006\u0004\b\u000f\u0010\u0012"}, d2 = {"Lbr/com/xp/push/approvals/presentation/ApprovalsModule;", "", "<init>", "()V", "Lbr/com/xp/push/approvals/domain/ApprovalsInteractor;", "p0", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IInteractor;", "ColorUtilsCompanion", "(Lbr/com/xp/push/approvals/domain/ApprovalsInteractor;)Lbr/com/xp/push/approvals/domain/ApprovalsContract$IInteractor;", "Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IAnalyticsApproval;", "FlutterError", "(Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;)Lbr/com/xp/push/approvals/domain/ApprovalsContract$IAnalyticsApproval;", "Lbr/com/xp/push/approvals/presentation/ApprovalsViewModel;", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/approvals/presentation/ApprovalsViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xp/push/approvals/presentation/fragments/ApprovalsItemsFragment;", "()Lbr/com/xp/push/approvals/presentation/fragments/ApprovalsItemsFragment;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ApprovalsModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ApprovalsContract.IInteractor ColorUtilsCompanion(ApprovalsInteractor p0);

    @Binds
    public abstract ApprovalsContract.IAnalyticsApproval FlutterError(ApprovalsAnalytics p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(ApprovalsViewModel p0);

    @ContributesAndroidInjector
    public abstract ApprovalsItemsFragment IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0007\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0007\u0010\u000e"}, d2 = {"Lbr/com/xp/push/approvals/presentation/ApprovalsModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xp/push/approvals/data/service/ApprovalsService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/approvals/data/service/ApprovalsService;", "Landroid/content/Context;", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$IRepository;", "(Lbr/com/xp/push/approvals/data/service/ApprovalsService;Landroid/content/Context;Lcom/squareup/moshi/Moshi;)Lbr/com/xp/push/approvals/domain/ApprovalsContract$IRepository;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ApprovalsService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(ApprovalsService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ApprovalsService approvalsService = (ApprovalsService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 71;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return approvalsService;
        }

        @Provides
        @JvmStatic
        public final ApprovalsContract.IRepository ColorUtilsCompanion(ApprovalsService p0, Context p1, Moshi p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            ApprovalsRepository approvalsRepository = new ApprovalsRepository(p0);
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 11 / 0;
            }
            return approvalsRepository;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ApprovalsService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsService approvalsServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return approvalsServiceColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final ApprovalsContract.IRepository ColorUtils(ApprovalsService approvalsService, Context context, Moshi moshi) {
        ApprovalsContract.IRepository iRepositoryColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            iRepositoryColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(approvalsService, context, moshi);
            int i3 = 61 / 0;
        } else {
            iRepositoryColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(approvalsService, context, moshi);
        }
        int i4 = FlutterError + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
