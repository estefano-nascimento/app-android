package br.com.xpinc.stock.management.position.positiontab.di;

import androidx.view.MutableLiveData;
import androidx.view.ViewModel;
import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.network.sse.di.RxJavaSSECallAdapterFactory;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepositoryImpl;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSEMessageProcessor;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSEMessageProcessorQualifier;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepository;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSERepositoryImpl;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionSSEService;
import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalyticsImpl;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractorImpl;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragment;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionFragmentViewModel;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModel;
import br.com.xpinc.stock.management.position.positiontab.presentation.StockPositionUiModelImpl;
import com.google.common.net.HttpHeaders;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import com.squareup.moshi.Moshi;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u0014H'¢\u0006\u0004\b\u0012\u0010\u0016J\u0017\u0010\n\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0017H'¢\u0006\u0004\b\n\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragment;", "ToggleMessageCompanion", "()Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragment;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractorImpl;", "p0", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractorImpl;)Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractor;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepositoryImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepositoryImpl;)Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModelImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModelImpl;)Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionUiModel;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalytics;", "(Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalyticsImpl;)Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalytics;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepositoryImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepository;", "(Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepositoryImpl;)Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSERepository;", "Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewModel;", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/management/position/positiontab/presentation/StockPositionFragmentViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPositionModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final StockPositionModule$Companion$nullOnEmptyConverterFactory$1 FlutterError = new StockPositionModule$Companion$nullOnEmptyConverterFactory$1();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract StockPositionRepository ColorUtilsCompanion(StockPositionRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(StockPositionFragmentViewModel p0);

    @Binds
    public abstract StockPositionAnalytics IsEnabledMessage(StockPositionAnalyticsImpl p0);

    @Binds
    public abstract StockPositionUiModel IsEnabledMessage(StockPositionUiModelImpl p0);

    @Binds
    public abstract StockPositionSSERepository IsEnabledMessageCompanion(StockPositionSSERepositoryImpl p0);

    @Binds
    public abstract StockPositionInteractor IsEnabledMessageCompanion(StockPositionInteractorImpl p0);

    @ContributesAndroidInjector
    public abstract StockPositionFragment ToggleMessageCompanion();

    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0007¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0007J\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\f\u0010\u001fJ\u0017\u0010\u0010\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020 H\u0007¢\u0006\u0004\b\u0010\u0010\"J)\u0010\b\u001a\u00020\u001c2\b\b\u0001\u0010\u001d\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\b\u0010&R\u0014\u0010\u0010\u001a\u00020'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010("}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule$Companion;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "", "Messages_gKt", "()Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessage", "Lio/reactivex/subjects/BehaviorSubject;", "", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "ColorUtils", "()Lio/reactivex/subjects/BehaviorSubject;", "", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "WakelockPlusApi", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "WakelockPlusApiCompanion", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "FlutterError", "()Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSEService;", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSEService;", "Lcom/squareup/moshi/Moshi;", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "(Lcom/squareup/moshi/Moshi;)Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p1", "p2", "(Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;Lbr/com/xpinc/mobile/commons/environment/Environments;Ljava/lang/String;)Lretrofit2/Retrofit;", "Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule$Companion$nullOnEmptyConverterFactory$1;", "Lbr/com/xpinc/stock/management/position/positiontab/di/StockPositionModule$Companion$nullOnEmptyConverterFactory$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
            int i7 = ~i;
            int i8 = ~(i7 | i3);
            int i9 = (~(i7 | i4)) | i8;
            int i10 = ~i3;
            int i11 = ~(i10 | i);
            int i12 = i8 | i11 | (~(i10 | i4));
            int i13 = (~((~i4) | i10)) | i8 | i11;
            int i14 = i + i3 + i2 + ((-369695973) * i6) + (1794320298 * i5);
            int i15 = i14 * i14;
            int i16 = ((-1820121865) * i) + 1478230016 + (776760710 * i3) + ((-1698084721) * i9) + ((-1731255050) * i12) + (865627525 * i13) + ((-88866816) * i2) + (217841664 * i6) + ((-410517504) * i5) + ((-175177728) * i15);
            int i17 = ((i * 1872133577) - 2052485254) + (i3 * 1872135674) + (i9 * 2097) + (i12 * (-1398)) + (i13 * 699) + (i2 * 1872134975) + (i6 * (-1328892763)) + (i5 * (-1296121642)) + (i15 * (-1691287552));
            return i16 + ((i17 * i17) * (-1729036288)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
        }

        private Companion() {
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "publisherViewPagerPosition")
        @ActivityScope
        public final PublishSubject<Boolean> Messages_gKt() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullExpressionValue(PublishSubject.IsEnabledMessage(), "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i3 = FlutterError + 91;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return publishSubjectIsEnabledMessage;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "publisherStateSDK")
        @ActivityScope
        public final PublishSubject<Boolean> IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i4 = IsEnabledMessage + 53;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return publishSubjectIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final BehaviorSubject<List<StockPosition>> ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            BehaviorSubject<List<StockPosition>> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
            int i4 = IsEnabledMessage + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return behaviorSubjectFlutterError;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final BehaviorSubject<String> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            BehaviorSubject<String> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
            int i4 = FlutterError + 3;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return behaviorSubjectFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final PublishSubject<Boolean> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i4 = FlutterError + 121;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return publishSubjectIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final SingleLiveEvent<List<SimpleVO>> WakelockPlusApi() {
            int i = 2 % 2;
            SingleLiveEvent<List<SimpleVO>> singleLiveEvent = new SingleLiveEvent<>();
            int i2 = FlutterError + 49;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return singleLiveEvent;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<LoadingSelectionViewModelState> WakelockPlusApiCompanion() {
            int i = 2 % 2;
            MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = new MutableLiveData<>();
            int i2 = IsEnabledMessage + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return mutableLiveData;
        }

        @Provides
        @JvmStatic
        public final StockFooterPosition FlutterError() {
            int i = 2 % 2;
            StockFooterPosition stockFooterPosition = new StockFooterPosition(null, null, null, null, 15, null);
            int i2 = IsEnabledMessage + 107;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return stockFooterPosition;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final StockPositionSSEService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(StockPositionSSEService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            StockPositionSSEService stockPositionSSEService = (StockPositionSSEService) objIsEnabledMessage;
            int i4 = FlutterError + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return stockPositionSSEService;
        }

        @StockPositionSSEMessageProcessorQualifier
        @Provides
        @JvmStatic
        public final SSEMessageProcessor ColorUtilsCompanion(Moshi p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StockPositionSSEMessageProcessor stockPositionSSEMessageProcessor = new StockPositionSSEMessageProcessor(p0);
            int i2 = IsEnabledMessage + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return stockPositionSSEMessageProcessor;
        }

        private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws IOException {
            String str = (String) objArr[0];
            Interceptor.Chain chain = (Interceptor.Chain) objArr[1];
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Response responseProceed = chain.proceed(chain.request().newBuilder().removeHeader(HttpHeaders.USER_AGENT).addHeader(HttpHeaders.USER_AGENT, str).build());
            int i4 = FlutterError + 43;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return responseProceed;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final Retrofit IsEnabledMessage(@StockPositionSSEMessageProcessorQualifier SSEMessageProcessor p0, Environments p1, final String p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Retrofit.Builder builder = new Retrofit.Builder();
            builder.ColorUtilsCompanion = (Call.Factory) Objects.requireNonNull((Call.Factory) Objects.requireNonNull(new OkHttpClient.Builder().readTimeout(30L, TimeUnit.SECONDS).connectTimeout(30L, TimeUnit.SECONDS).addNetworkInterceptor(new Interceptor() { // from class: br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule$Companion$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 45;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        return (Response) StockPositionModule.Companion.IsEnabledMessage(1352638794, new Object[]{p2, chain}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1352638793, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }).build(), "client == null"), "factory == null");
            String strIsEnabledMessage = p1.IsEnabledMessage();
            Objects.requireNonNull(strIsEnabledMessage, "baseUrl == null");
            Retrofit.Builder builderIsEnabledMessage = builder.IsEnabledMessage(HttpUrl.get(strIsEnabledMessage));
            builderIsEnabledMessage.IsEnabledMessageCompanion.add((Converter.Factory) Objects.requireNonNull(StockPositionModule.ColorUtilsCompanion(), "factory == null"));
            Scheduler schedulerColorUtilsCompanion = Schedulers.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(schedulerColorUtilsCompanion, "");
            builderIsEnabledMessage.ColorUtils.add(new RxJavaSSECallAdapterFactory(schedulerColorUtilsCompanion, p0, BackpressureStrategy.LATEST));
            Retrofit retrofitColorUtilsCompanion = builderIsEnabledMessage.ColorUtilsCompanion();
            Intrinsics.checkNotNullExpressionValue(retrofitColorUtilsCompanion, "");
            int i2 = IsEnabledMessage + 67;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return retrofitColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            String str = (String) objArr[0];
            Interceptor.Chain chain = (Interceptor.Chain) objArr[1];
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            Response response = (Response) IsEnabledMessage(1997987243, new Object[]{str, chain}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1997987243, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
            int i3 = IsEnabledMessage + 31;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return response;
        }

        private static final Response ColorUtils(String str, Interceptor.Chain chain) {
            return (Response) IsEnabledMessage(1997987243, new Object[]{str, chain}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1997987243, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Response ColorUtilsCompanion(String str, Interceptor.Chain chain) {
            return (Response) IsEnabledMessage(1352638794, new Object[]{str, chain}, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), -1352638793, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
        }
    }

    static {
        int i = ColorUtilsCompanion + 69;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 64 / 0;
        }
    }

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | i;
        int i10 = ~(i5 | i2);
        int i11 = i9 | i10;
        int i12 = ~i;
        int i13 = (~(i12 | i2)) | (~(i12 | i5)) | i10;
        int i14 = (~(i7 | i2)) | (~(i8 | i5));
        int i15 = i5 + i2 + i4 + (1040777104 * i3) + ((-1861505373) * i6);
        int i16 = i15 * i15;
        int i17 = (i5 * (-1036928585)) + 527892480 + ((-1036928585) * i2) + ((-562525036) * i11) + (562525036 * i13) + ((-281262518) * i14) + ((-1318191104) * i4) + (1608515584 * i3) + ((-1123418112) * i6) + ((-2114519040) * i16);
        int i18 = (i5 * 1703033811) + 1712528133 + (i2 * 1703033811) + (i11 * 1508) + (i13 * (-1508)) + (i14 * 754) + (i4 * 1703034565) + (i3 * (-2114876976)) + (i6 * 1880022383) + (i16 * (-720175104));
        if (i17 + (i18 * i18 * (-739180544)) == 1) {
            return ColorUtilsCompanion(objArr);
        }
        int i19 = 2 % 2;
        int i20 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i20 % 128;
        int i21 = i20 % 2;
        StockFooterPosition stockFooterPositionFlutterError = INSTANCE.FlutterError();
        int i22 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i22 % 128;
        int i23 = i22 % 2;
        return stockFooterPositionFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<Boolean> publishSubjectColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 53 / 0;
        }
        return publishSubjectColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<LoadingSelectionViewModelState> Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataWakelockPlusApiCompanion = INSTANCE.WakelockPlusApiCompanion();
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return mutableLiveDataWakelockPlusApiCompanion;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final SingleLiveEvent<List<SimpleVO>> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.WakelockPlusApi();
            throw null;
        }
        SingleLiveEvent<List<SimpleVO>> singleLiveEventWakelockPlusApi = INSTANCE.WakelockPlusApi();
        int i3 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleLiveEventWakelockPlusApi;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "publisherViewPagerPosition")
    @ActivityScope
    public static final PublishSubject<Boolean> ToggleMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectMessages_gKt = INSTANCE.Messages_gKt();
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectMessages_gKt;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final BehaviorSubject<String> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessageCompanion();
        }
        companion.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final StockFooterPosition IsEnabledMessage() {
        return (StockFooterPosition) ColorUtilsCompanion(new Object[0], R.raw.IsEnabledMessage(), -369039752, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 369039752, R.raw.IsEnabledMessage());
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "publisherStateSDK")
    @ActivityScope
    public static final PublishSubject<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage();
        }
        companion.IsEnabledMessage();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final StockPositionSSEService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtils(retrofit);
        }
        companion.ColorUtils(retrofit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final PublishSubject<Boolean> FlutterError() {
        return (PublishSubject) ColorUtilsCompanion(new Object[0], R.raw.IsEnabledMessage(), 1516710753, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1516710752, R.raw.IsEnabledMessage());
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final BehaviorSubject<List<StockPosition>> IsEnabledMessageCompanion() {
        BehaviorSubject<List<StockPosition>> behaviorSubjectColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            behaviorSubjectColorUtils = INSTANCE.ColorUtils();
            int i3 = 0 / 0;
        } else {
            behaviorSubjectColorUtils = INSTANCE.ColorUtils();
        }
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return behaviorSubjectColorUtils;
    }

    @Provides
    @JvmStatic
    public static final Retrofit ColorUtilsCompanion(@StockPositionSSEMessageProcessorQualifier SSEMessageProcessor sSEMessageProcessor, Environments environments, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Retrofit retrofitIsEnabledMessage = INSTANCE.IsEnabledMessage(sSEMessageProcessor, environments, str);
        if (i3 != 0) {
            int i4 = 88 / 0;
        }
        return retrofitIsEnabledMessage;
    }

    @StockPositionSSEMessageProcessorQualifier
    @Provides
    @JvmStatic
    public static final SSEMessageProcessor ColorUtils(Moshi moshi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SSEMessageProcessor sSEMessageProcessorColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(moshi);
        int i4 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return sSEMessageProcessorColorUtilsCompanion;
    }

    public static final /* synthetic */ StockPositionModule$Companion$nullOnEmptyConverterFactory$1 ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StockPositionModule$Companion$nullOnEmptyConverterFactory$1 stockPositionModule$Companion$nullOnEmptyConverterFactory$1 = FlutterError;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 44 / 0;
        }
        return stockPositionModule$Companion$nullOnEmptyConverterFactory$1;
    }
}
