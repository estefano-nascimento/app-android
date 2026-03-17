package br.com.xpinc.stock.home.products.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.home.products.domain.analytics.ProductsAnalytics;
import br.com.xpinc.stock.home.products.domain.interactor.ProductsInteractor;
import br.com.xpinc.stock.home.products.domain.models.ProductsModel;
import br.com.xpinc.stock.home.products.presentation.model.ProductsUiModel;
import br.com.xpinc.stock.home.products.presentation.viewmodel.ScreenState;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0!8\u0007¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0011\u0010$"}, d2 = {"Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ProductsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractor;", "p2", "Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalytics;", "p3", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractor;Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;)V", "", "IsEnabledMessage", "()V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "", "FlutterError", "(Ljava/lang/Throwable;)V", "ColorUtils", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/stock/home/products/domain/interactor/ProductsInteractor;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/home/products/domain/analytics/ProductsAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/products/presentation/viewmodel/ScreenState;", "Landroidx/lifecycle/MutableLiveData;", "ToggleMessageCompanion", "Landroidx/lifecycle/LiveData;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductsViewModel extends BaseViewModel {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Scheduler ColorUtils;
    private final ProductsAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ProductsInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<ScreenState> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final CrashReporter FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final LiveData<ScreenState> Messages_gKt;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i5) | i3);
        int i8 = ~i2;
        int i9 = i7 | (~(i8 | i3));
        int i10 = ~i3;
        int i11 = ~(i10 | i8);
        int i12 = ~(i10 | i5);
        int i13 = (~(i8 | i5)) | i11 | i12;
        int i14 = (~(i2 | i10)) | i12;
        int i15 = i5 + i3 + i4 + (1039959776 * i6) + ((-2046201414) * i);
        int i16 = i15 * i15;
        int i17 = ((357140864 * i5) - 8388608) + ((-1785926397) * i3) + ((-2146011519) * i9) + (i13 * 2146011519) + (2146011519 * i14) + ((-1788870656) * i4) + ((-201326592) * i6) + ((-406847488) * i) + (529399808 * i16);
        int i18 = ((i5 * 868240256) - 1765242424) + (i3 * 868238279) + (i9 * (-659)) + (i13 * 659) + (i14 * 659) + (i4 * 868239597) + (i6 * 817356128) + (i * 406493490) + (i16 * 645267456);
        int i19 = i17 + (i18 * i18 * 681705472);
        if (i19 != 1) {
            return i19 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtilsCompanion(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i20 = 2 % 2;
        int i21 = ToggleMessageCompanion + 89;
        Messages_gKt = i21 % 128;
        int i22 = i21 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i23 = Messages_gKt + 89;
        ToggleMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        return null;
    }

    @Inject
    public ProductsViewModel(Scheduler scheduler, Scheduler scheduler2, ProductsInteractor productsInteractor, ProductsAnalytics productsAnalytics, CrashReporter crashReporter) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(productsInteractor, "");
        Intrinsics.checkNotNullParameter(productsAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        this.ColorUtils = scheduler;
        this.IsEnabledMessage = scheduler2;
        this.IsEnabledMessageCompanion = productsInteractor;
        this.ColorUtilsCompanion = productsAnalytics;
        this.FlutterError = crashReporter;
        MutableLiveData<ScreenState> mutableLiveData = new MutableLiveData<>(ScreenState.Loading.INSTANCE);
        this.ToggleMessageCompanion = mutableLiveData;
        this.Messages_gKt = mutableLiveData;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<ProductsModel> singleObserveOn = this.IsEnabledMessageCompanion.IsEnabledMessage().subscribeOn(this.IsEnabledMessage).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 49;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtils = ProductsViewModel.ColorUtils(this.FlutterError);
                    int i4 = 9 / 0;
                } else {
                    unitColorUtils = ProductsViewModel.ColorUtils(this.FlutterError);
                }
                int i5 = ColorUtils + 71;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        };
        Single<ProductsModel> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ProductsViewModel.IsEnabledMessage(function1, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = ProductsViewModel.FlutterError(this.IsEnabledMessage, (ProductsModel) obj);
                int i5 = ColorUtils + 47;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        Consumer<? super ProductsModel> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ProductsViewModel.ColorUtils(function12, obj);
                    throw null;
                }
                ProductsViewModel.ColorUtils(function12, obj);
                int i4 = ColorUtils + 7;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = ProductsViewModel.IsEnabledMessage(this.IsEnabledMessageCompanion, (Throwable) obj);
                if (i4 != 0) {
                    int i5 = 66 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.products.presentation.viewmodel.ProductsViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ProductsViewModel.IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function13, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 140218328, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -140218326, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
                int i5 = FlutterError + 75;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(ProductsViewModel productsViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(productsViewModel, "");
            productsViewModel.ToggleMessageCompanion.setValue(ScreenState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(productsViewModel, "");
        productsViewModel.ToggleMessageCompanion.setValue(ScreenState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit IsEnabledMessage(ProductsViewModel productsViewModel, ProductsModel productsModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productsViewModel, "");
        MutableLiveData<ScreenState> mutableLiveData = productsViewModel.ToggleMessageCompanion;
        Intrinsics.checkNotNull(productsModel);
        mutableLiveData.setValue(new ScreenState.Success(new ProductsUiModel(productsModel)));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessageCompanion + 101;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 0;
        }
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(ProductsViewModel productsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(productsViewModel, "");
            productsViewModel.ToggleMessageCompanion.setValue(ScreenState.Error.INSTANCE);
            Intrinsics.checkNotNull(th);
            productsViewModel.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(productsViewModel, "");
        productsViewModel.ToggleMessageCompanion.setValue(ScreenState.Error.INSTANCE);
        Intrinsics.checkNotNull(th);
        productsViewModel.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 59;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ProductsViewModel productsViewModel = (ProductsViewModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        productsViewModel.ColorUtilsCompanion.IsEnabledMessage(str);
        int i4 = Messages_gKt + 105;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError(Throwable p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError.FlutterError(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.FlutterError(p0);
        int i3 = Messages_gKt + 115;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 49 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        int i4 = ToggleMessageCompanion + 17;
        Messages_gKt = i4 % 128;
        Object obj2 = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj2.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(String p0) {
        IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this, p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 671298950, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -671298950, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
    }

    public final LiveData<ScreenState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LiveData<ScreenState> liveData = this.Messages_gKt;
        int i4 = i3 + 101;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return liveData;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function1, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -505705615, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 505705616, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(ProductsViewModel productsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(productsViewModel, th);
        }
        ColorUtils(productsViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(ProductsViewModel productsViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(productsViewModel);
        int i4 = ToggleMessageCompanion + 19;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{function1, obj}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -505705615, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 505705616, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion());
        int i4 = Messages_gKt + 123;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit FlutterError(ProductsViewModel productsViewModel, ProductsModel productsModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(productsViewModel, productsModel);
        int i4 = Messages_gKt + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        int i5 = ToggleMessageCompanion + 33;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }
}
