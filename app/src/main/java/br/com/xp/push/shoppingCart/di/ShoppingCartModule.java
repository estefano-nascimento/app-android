package br.com.xp.push.shoppingCart.di;

import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.push.shoppingCart.data.service.ShoppingCartService;
import br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractor;
import br.com.xp.push.shoppingCart.domain.interactor.ShoppingCartInteractorImpl;
import br.com.xp.push.shoppingCart.domain.repository.ShoppingCartRepository;
import br.com.xp.push.shoppingCart.domain.repository.ShoppingCartRepositoryImpl;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartActivity;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xp/push/shoppingCart/di/ShoppingCartModule;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractorImpl;", "Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractor;", "FlutterError", "(Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractorImpl;)Lbr/com/xp/push/shoppingCart/domain/interactor/ShoppingCartInteractor;", "Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepositoryImpl;", "Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepository;", "IsEnabledMessage", "(Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepositoryImpl;)Lbr/com/xp/push/shoppingCart/domain/repository/ShoppingCartRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ShoppingCartModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ActivityScope
    public abstract ShoppingCartInteractor FlutterError(ShoppingCartInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract ShoppingCartRepository IsEnabledMessage(ShoppingCartRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(ShoppingCartViewModel p0);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000b\u0010\u000fJ\u000f\u0010\u000b\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xp/push/shoppingCart/di/ShoppingCartModule$Companion;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "", "FlutterError", "()Lio/reactivex/subjects/PublishSubject;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartActivity;", "p0", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartActivity;)Lbr/com/xp/push/summary/domain/model/PendingItem;", "Lretrofit2/Retrofit;", "Lbr/com/xp/push/shoppingCart/data/service/ShoppingCartService;", "(Lretrofit2/Retrofit;)Lbr/com/xp/push/shoppingCart/data/service/ShoppingCartService;", "Lbr/com/xp/notificationcenter/NotificationCenter;", "()Lbr/com/xp/notificationcenter/NotificationCenter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final PublishSubject<Boolean> FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i4 = ColorUtils + 101;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return publishSubjectIsEnabledMessage;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final PendingItem IsEnabledMessageCompanion(ShoppingCartActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Parcelable parcelableExtra = p0.getIntent().getParcelableExtra("BUNDLE_PARENT_PENDING");
            Intrinsics.checkNotNull(parcelableExtra);
            PendingItem pendingItem = (PendingItem) parcelableExtra;
            int i4 = ColorUtils + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return pendingItem;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final ShoppingCartService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(ShoppingCartService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ShoppingCartService shoppingCartService = (ShoppingCartService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 19;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return shoppingCartService;
        }

        @Provides
        @JvmStatic
        public final NotificationCenter IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            NotificationCenter notificationCenter = NotificationCenter.ColorUtils;
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return notificationCenter;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final PublishSubject<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectFlutterError = INSTANCE.FlutterError();
        int i4 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubjectFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final ShoppingCartService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ShoppingCartService shoppingCartServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return shoppingCartServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final PendingItem ColorUtilsCompanion(ShoppingCartActivity shoppingCartActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessageCompanion(shoppingCartActivity);
        }
        companion.IsEnabledMessageCompanion(shoppingCartActivity);
        throw null;
    }

    @Provides
    @JvmStatic
    public static final NotificationCenter ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessageCompanion();
        }
        companion.IsEnabledMessageCompanion();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 59;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
