package br.com.xpinc.pix.withdraw.places.di;

import android.content.Context;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xpinc.finance.navigations.model.pix.PixWithdrawSearchData;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.pix.pix_service.model.PixCoordinatesResponse;
import br.com.xpinc.pix.pix_service.model.PixPlaceTypeResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse;
import br.com.xpinc.pix.withdraw.places.data.IPixWithdrawPlacesRepository;
import br.com.xpinc.pix.withdraw.places.data.PixWithdrawPlacesRepository;
import br.com.xpinc.pix.withdraw.places.domain.interactor.IPixWithdrawPlacesInteractor;
import br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor;
import br.com.xpinc.pix.withdraw.places.domain.mapper.PixCoordinatesMapper;
import br.com.xpinc.pix.withdraw.places.domain.mapper.PixWithdrawPlaceTypeMapper;
import br.com.xpinc.pix.withdraw.places.domain.mapper.PixWithdrawPlacesMapper;
import br.com.xpinc.pix.withdraw.places.domain.model.PixCoordinates;
import br.com.xpinc.pix.withdraw.places.domain.model.PixPlaceType;
import br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces;
import br.com.xpinc.pix.withdraw.places.presentation.IPixWithdrawPlacesUIModel;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesActivity;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesUIModel;
import br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesViewModel;
import br.com.xpinc.pix.withdraw.places.presentation.analytics.IPixWithdrawPlacesAnalytics;
import br.com.xpinc.pix.withdraw.places.presentation.analytics.PixWithdrawPlacesAnalytics;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u000e2\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u0011\u0010\u0016J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u000e2\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u0011\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001cH'¢\u0006\u0004\b\u0011\u0010\u001eJ\u0017\u0010\u000b\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u001fH'¢\u0006\u0004\b\u000b\u0010!J\u0017\u0010\u0007\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\"H'¢\u0006\u0004\b\u0007\u0010$"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/di/PixWithdrawPlacesModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/pix/withdraw/places/data/PixWithdrawPlacesRepository;", "p0", "Lbr/com/xpinc/pix/withdraw/places/data/IPixWithdrawPlacesRepository;", "FlutterError", "(Lbr/com/xpinc/pix/withdraw/places/data/PixWithdrawPlacesRepository;)Lbr/com/xpinc/pix/withdraw/places/data/IPixWithdrawPlacesRepository;", "Lbr/com/xpinc/pix/withdraw/places/domain/interactor/PixWithdrawPlacesInteractor;", "Lbr/com/xpinc/pix/withdraw/places/domain/interactor/IPixWithdrawPlacesInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/withdraw/places/domain/interactor/PixWithdrawPlacesInteractor;)Lbr/com/xpinc/pix/withdraw/places/domain/interactor/IPixWithdrawPlacesInteractor;", "Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixWithdrawPlacesMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "IsEnabledMessage", "(Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixWithdrawPlacesMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixWithdrawPlaceTypeMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixPlaceTypeResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixPlaceType;", "(Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixWithdrawPlaceTypeMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixCoordinatesMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixCoordinatesResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixCoordinates;", "ColorUtils", "(Lbr/com/xpinc/pix/withdraw/places/domain/mapper/PixCoordinatesMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesUIModel;", "Lbr/com/xpinc/pix/withdraw/places/presentation/IPixWithdrawPlacesUIModel;", "(Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesUIModel;)Lbr/com/xpinc/pix/withdraw/places/presentation/IPixWithdrawPlacesUIModel;", "Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/PixWithdrawPlacesAnalytics;", "Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/IPixWithdrawPlacesAnalytics;", "(Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/PixWithdrawPlacesAnalytics;)Lbr/com/xpinc/pix/withdraw/places/presentation/analytics/IPixWithdrawPlacesAnalytics;", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixWithdrawPlacesModuleBuilder {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract IMapper<PixCoordinatesResponse, PixCoordinates> ColorUtils(PixCoordinatesMapper p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(PixWithdrawPlacesViewModel p0);

    @Binds
    public abstract IPixWithdrawPlacesRepository FlutterError(PixWithdrawPlacesRepository p0);

    @Binds
    public abstract IMapper<PixPlaceTypeResponse, PixPlaceType> IsEnabledMessage(PixWithdrawPlaceTypeMapper p0);

    @Binds
    public abstract IMapper<PixWithdrawPlacesResponse, PixWithdrawPlaces> IsEnabledMessage(PixWithdrawPlacesMapper p0);

    @Binds
    public abstract IPixWithdrawPlacesUIModel IsEnabledMessage(PixWithdrawPlacesUIModel p0);

    @Binds
    public abstract IPixWithdrawPlacesInteractor IsEnabledMessageCompanion(PixWithdrawPlacesInteractor p0);

    @Binds
    public abstract IPixWithdrawPlacesAnalytics IsEnabledMessageCompanion(PixWithdrawPlacesAnalytics p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/di/PixWithdrawPlacesModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;", "p0", "Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;", "ColorUtils", "(Lbr/com/xpinc/pix/withdraw/places/presentation/PixWithdrawPlacesActivity;)Lbr/com/xpinc/finance/navigations/model/pix/PixWithdrawSearchData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static int IsEnabledMessage;
        public static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final PixWithdrawSearchData ColorUtils(PixWithdrawPlacesActivity p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Parcelable parcelableExtra = p0.getIntent().getParcelableExtra("PIX_BUNDLE_SEARCH");
            Intrinsics.checkNotNull(parcelableExtra);
            PixWithdrawSearchData pixWithdrawSearchData = (PixWithdrawSearchData) parcelableExtra;
            int i4 = FlutterError + 59;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 56 / 0;
            }
            return pixWithdrawSearchData;
        }

        public static int FlutterError() {
            int i = IsEnabledMessage;
            int i2 = i % 5866281;
            IsEnabledMessage = i + 1;
            if (i2 != 0) {
                return IsEnabledMessageCompanion;
            }
            int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigationHidden;
            IsEnabledMessageCompanion = i3;
            return i3;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final PixWithdrawSearchData IsEnabledMessage(PixWithdrawPlacesActivity pixWithdrawPlacesActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtils(pixWithdrawPlacesActivity);
        }
        companion.ColorUtils(pixWithdrawPlacesActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 71;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 48 / 0;
        }
    }
}
