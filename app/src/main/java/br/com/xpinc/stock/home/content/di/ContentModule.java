package br.com.xpinc.stock.home.content.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.home.content.data.ContentRepository;
import br.com.xpinc.stock.home.content.data.ContentRepositoryImpl;
import br.com.xpinc.stock.home.content.data.ContentService;
import br.com.xpinc.stock.home.content.domain.ContentAnalytics;
import br.com.xpinc.stock.home.content.domain.ContentAnalyticsImpl;
import br.com.xpinc.stock.home.content.domain.ContentInteractor;
import br.com.xpinc.stock.home.content.domain.ContentInteractorImpl;
import br.com.xpinc.stock.home.content.presentation.view.ContentFragment;
import br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0014H'¢\u0006\u0004\b\u0012\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/home/content/di/ContentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/content/presentation/view/ContentFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/home/content/presentation/view/ContentFragment;", "Lbr/com/xpinc/stock/home/content/domain/ContentAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/home/content/domain/ContentAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/home/content/domain/ContentAnalyticsImpl;)Lbr/com/xpinc/stock/home/content/domain/ContentAnalytics;", "Lbr/com/xpinc/stock/home/content/domain/ContentInteractorImpl;", "Lbr/com/xpinc/stock/home/content/domain/ContentInteractor;", "ColorUtils", "(Lbr/com/xpinc/stock/home/content/domain/ContentInteractorImpl;)Lbr/com/xpinc/stock/home/content/domain/ContentInteractor;", "Lbr/com/xpinc/stock/home/content/data/ContentRepositoryImpl;", "Lbr/com/xpinc/stock/home/content/data/ContentRepository;", "FlutterError", "(Lbr/com/xpinc/stock/home/content/data/ContentRepositoryImpl;)Lbr/com/xpinc/stock/home/content/data/ContentRepository;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ContentModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract ContentInteractor ColorUtils(ContentInteractorImpl p0);

    @ContributesAndroidInjector
    public abstract ContentFragment ColorUtilsCompanion();

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(ContentViewModel p0);

    @Binds
    public abstract ContentRepository FlutterError(ContentRepositoryImpl p0);

    @Binds
    public abstract ContentAnalytics IsEnabledMessage(ContentAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/content/di/ContentModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/home/content/data/ContentService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/home/content/data/ContentService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ContentService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ContentService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ContentService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            ContentService contentService = (ContentService) objIsEnabledMessage2;
            int i3 = ColorUtils + 61;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return contentService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ContentService ColorUtilsCompanion(Retrofit retrofit) {
        ContentService contentServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            contentServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
            int i3 = 59 / 0;
        } else {
            contentServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        }
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return contentServiceIsEnabledMessage;
    }

    static {
        int i = ColorUtils + 1;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
