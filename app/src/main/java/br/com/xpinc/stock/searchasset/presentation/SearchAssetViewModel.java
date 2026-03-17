package br.com.xpinc.stock.searchasset.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.searchasset.data.model.Asset;
import br.com.xpinc.stock.searchasset.domain.SearchAssetAnalytics;
import br.com.xpinc.stock.searchasset.domain.SearchAssetInteractor;
import br.com.xpinc.stock.searchasset.presentation.SearchAssetState;
import br.com.xpinc.stock.searchasset.presentation.model.AssetMapperKt;
import br.com.xpinc.stock.searchasset.presentation.model.AssetUIModel;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0012\u0010\""}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractor;", "p0", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetAnalytics;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "<init>", "(Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractor;Lbr/com/xpinc/stock/searchasset/domain/SearchAssetAnalytics;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "onCreate", "()V", "", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "FlutterError", "(Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractor;", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetAnalytics;", "Lio/reactivex/Scheduler;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "ToggleMessage", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "", "Messages_gKt", "Z", "Ljava/lang/String;", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SearchAssetViewModel extends BaseViewModel {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SearchAssetAnalytics ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SearchAssetInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public String ToggleMessageCompanion;
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<SearchAssetState> ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i4)) | i6;
        int i9 = ~i6;
        int i10 = ~(i7 | i9);
        int i11 = ~i4;
        int i12 = i10 | (~(i9 | i11));
        int i13 = (~(i4 | i9)) | (~(i7 | i11));
        int i14 = i3 + i6 + i2 + (417615942 * i5) + (566850886 * i);
        int i15 = i14 * i14;
        int i16 = ((-370608051) * i3) + 147849216 + ((-2147356519) * i6) + (i8 * 1776748468) + (i12 * 1776748468) + (1776748468 * i13) + (1406140416 * i2) + ((-354418688) * i5) + ((-85983232) * i) + ((-608960512) * i15);
        int i17 = (i3 * (-1357469509)) + 140661806 + (i6 * (-1357469617)) + (i8 * 108) + (i12 * 108) + (i13 * 108) + (i2 * (-1357469401)) + (i5 * 1137340586) + (i * 304092074) + (i15 * 1282146304);
        int i18 = i16 + (i17 * i17 * 1158414336);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? ColorUtils(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public SearchAssetViewModel(SearchAssetInteractor searchAssetInteractor, SearchAssetAnalytics searchAssetAnalytics, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(searchAssetInteractor, "");
        Intrinsics.checkNotNullParameter(searchAssetAnalytics, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = searchAssetInteractor;
        this.ColorUtils = searchAssetAnalytics;
        this.FlutterError = scheduler;
        this.IsEnabledMessageCompanion = scheduler2;
        this.ColorUtilsCompanion = new MutableLiveData<>();
        this.Messages_gKt = true;
        this.ToggleMessageCompanion = "";
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.IsEnabledMessageCompanion();
            IsEnabledMessageCompanion();
        } else {
            this.ColorUtils.IsEnabledMessageCompanion();
            IsEnabledMessageCompanion();
            int i3 = 8 / 0;
        }
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion(p0);
        int i4 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.Messages_gKt = true;
        ColorUtils(p0);
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.Messages_gKt = true;
        this.ColorUtilsCompanion.setValue(SearchAssetState.Init.INSTANCE);
        int i4 = ToggleMessageCompanion + 113;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            int i4 = 0 / 0;
            if (!this.Messages_gKt) {
                return;
            }
        } else if (!this.Messages_gKt) {
            return;
        }
        int i5 = i3 + 7;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            this.ColorUtilsCompanion.setValue(SearchAssetState.Loading.INSTANCE);
            z = this.Messages_gKt;
        } else {
            this.ColorUtilsCompanion.setValue(SearchAssetState.Loading.INSTANCE);
            z = !this.Messages_gKt;
        }
        this.Messages_gKt = z;
    }

    public final void FlutterError(AssetUIModel p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.IsEnabledMessage(p0.getSymbol());
        this.ColorUtils.ColorUtils(this.ToggleMessageCompanion);
        this.ColorUtilsCompanion.setValue(new SearchAssetState.AssetPicked(p0));
        int i2 = WakelockPlusApiCompanion + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        this.ToggleMessageCompanion = p0;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<Asset>> singleObserveOn = this.IsEnabledMessage.IsEnabledMessageCompanion(p0).subscribeOn(this.IsEnabledMessageCompanion).observeOn(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = SearchAssetViewModel.FlutterError(this.ColorUtilsCompanion);
                int i5 = FlutterError + 123;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single<List<Asset>> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetViewModel$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SearchAssetViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 45;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 97;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.IsEnabledMessageCompanion, (List) obj};
                Unit unit = (Unit) SearchAssetViewModel.ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 977391821, ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), -977391818);
                int i5 = ColorUtilsCompanion + 55;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 64 / 0;
                }
                return unit;
            }
        };
        Consumer<? super List<Asset>> consumer = new Consumer() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {function12, obj};
                    SearchAssetViewModel.ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 579100981, ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), -579100980);
                } else {
                    Object[] objArr2 = {function12, obj};
                    SearchAssetViewModel.ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 579100981, ErrorTypeConstructor.ColorUtils(), objArr2, ErrorTypeConstructor.ColorUtils(), -579100980);
                    throw null;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = SearchAssetViewModel.IsEnabledMessage(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 13;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.searchasset.presentation.SearchAssetViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SearchAssetViewModel.ColorUtils(function13, obj);
                int i5 = ColorUtils + 67;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }));
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit ColorUtils(SearchAssetViewModel searchAssetViewModel) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(searchAssetViewModel, "");
        searchAssetViewModel.ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 93;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit ColorUtils(SearchAssetViewModel searchAssetViewModel, List list) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(searchAssetViewModel, "");
        if (list.isEmpty()) {
            int i4 = ToggleMessageCompanion + 123;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                searchAssetViewModel.ColorUtilsCompanion.setValue(SearchAssetState.Empty.INSTANCE);
                z = false;
            } else {
                searchAssetViewModel.ColorUtilsCompanion.setValue(SearchAssetState.Empty.INSTANCE);
                z = true;
            }
            searchAssetViewModel.Messages_gKt = z;
        } else {
            MutableLiveData<SearchAssetState> mutableLiveData = searchAssetViewModel.ColorUtilsCompanion;
            Intrinsics.checkNotNull(list);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(AssetMapperKt.toUIModel((Asset) it.next()));
            }
            mutableLiveData.setValue(new SearchAssetState.Success(arrayList));
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 3 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(SearchAssetViewModel searchAssetViewModel) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(searchAssetViewModel, "");
            searchAssetViewModel.ColorUtilsCompanion.setValue(SearchAssetState.Error.INSTANCE);
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(searchAssetViewModel, "");
            searchAssetViewModel.ColorUtilsCompanion.setValue(SearchAssetState.Error.INSTANCE);
            z = true;
        }
        searchAssetViewModel.Messages_gKt = z;
        Unit unit = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 65;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SearchAssetViewModel searchAssetViewModel = (SearchAssetViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(searchAssetViewModel, list);
        int i4 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanion = i2 % 128;
        Object[] objArr2 = new Object[2];
        if (i2 % 2 == 0) {
            objArr2[0] = function1;
            objArr2[1] = obj;
            int iColorUtils = ErrorTypeConstructor.ColorUtils();
            ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1219771129, iColorUtils, objArr2, ErrorTypeConstructor.ColorUtils(), 1219771131);
            throw null;
        }
        objArr2[0] = function1;
        objArr2[1] = obj;
        int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1219771129, iColorUtils2, objArr2, ErrorTypeConstructor.ColorUtils(), 1219771131);
        int i3 = WakelockPlusApiCompanion + 105;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final MutableLiveData<SearchAssetState> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 25;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<SearchAssetState> mutableLiveData = this.ColorUtilsCompanion;
        int i5 = i2 + 125;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1219771129, iColorUtils, new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), 1219771131);
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1810069136, iColorUtils, new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), -1810069136);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtils = ErrorTypeConstructor.ColorUtils();
            ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1810069136, iColorUtils, new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), -1810069136);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1810069136, iColorUtils2, new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), -1810069136);
        int i3 = WakelockPlusApiCompanion + 15;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(SearchAssetViewModel searchAssetViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(searchAssetViewModel);
        int i4 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SearchAssetViewModel searchAssetViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(searchAssetViewModel);
        int i4 = ToggleMessageCompanion + 1;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 579100981, iColorUtils, new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), -579100980);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(SearchAssetViewModel searchAssetViewModel, List list) {
        Object[] objArr = {searchAssetViewModel, list};
        return (Unit) ColorUtils(ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 977391821, ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), -977391818);
    }
}
