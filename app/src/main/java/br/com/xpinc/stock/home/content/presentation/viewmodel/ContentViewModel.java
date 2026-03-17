package br.com.xpinc.stock.home.content.presentation.viewmodel;

import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.home.content.domain.ContentAnalytics;
import br.com.xpinc.stock.home.content.domain.ContentInteractor;
import br.com.xpinc.stock.home.content.domain.model.Content;
import br.com.xpinc.stock.home.content.domain.model.ContentItem;
import br.com.xpinc.stock.home.content.presentation.mapper.ContentItemUiModelMapperKt;
import br.com.xpinc.stock.home.content.presentation.viewmodel.UiState;
import com.google.android.gms.internal.measurement.zzee;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B5\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0015\u0010\""}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/viewmodel/ContentViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lio/reactivex/Scheduler;", "p0", "p1", "Lbr/com/xpinc/stock/home/content/domain/ContentInteractor;", "p2", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p3", "Lbr/com/xpinc/stock/home/content/domain/ContentAnalytics;", "p4", "<init>", "(Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/home/content/domain/ContentInteractor;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/home/content/domain/ContentAnalytics;)V", "", "IsEnabledMessage", "()V", "", "FlutterError", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/stock/home/content/domain/ContentInteractor;", "ToggleMessageCompanion", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "Lbr/com/xpinc/stock/home/content/domain/ContentAnalytics;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState;", "Landroidx/lifecycle/MutableLiveData;", "Messages_gKt", "Landroidx/lifecycle/LiveData;", "ToggleMessage", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ContentViewModel extends BaseViewModel {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ContentAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ContentInteractor FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<UiState> Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final LiveData<UiState> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final CrashReporter ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = ~(i8 | i10);
        int i12 = i9 | i11;
        int i13 = (~(i5 | i8 | i4)) | (~(i7 | i6)) | (~(i10 | i7));
        int i14 = i4 + i6 + i + ((-1336646162) * i2) + (1706069763 * i3);
        int i15 = i14 * i14;
        int i16 = ((i4 * (-1709230891)) - 203685888) + ((-1709230891) * i6) + ((-1137600936) * i12) + (568800468 * i11) + ((-568800468) * i13) + (2016935936 * i) + ((-602931200) * i2) + ((-1331167232) * i3) + ((-1604583424) * i15);
        int i17 = ((i4 * 112646815) - 831444653) + (i6 * 112646815) + (i12 * 520) + (i11 * (-260)) + (i13 * 260) + (i * 112647075) + (i2 * (-2078048118)) + (i3 * (-2015059991)) + (i15 * (-829161472));
        int i18 = i16 + (i17 * i17 * (-1266417664));
        return i18 != 1 ? i18 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Inject
    public ContentViewModel(@Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, ContentInteractor contentInteractor, CrashReporter crashReporter, ContentAnalytics contentAnalytics) {
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(contentInteractor, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(contentAnalytics, "");
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.FlutterError = contentInteractor;
        this.ColorUtils = crashReporter;
        this.IsEnabledMessage = contentAnalytics;
        MutableLiveData<UiState> mutableLiveData = new MutableLiveData<>(UiState.Loading.INSTANCE);
        this.Messages_gKt = mutableLiveData;
        this.WakelockPlusApi = mutableLiveData;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Content> singleObserveOn = this.FlutterError.IsEnabledMessageCompanion().subscribeOn(this.ColorUtilsCompanion).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 117;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ContentViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
                int i5 = ColorUtils + 105;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single<Content> singleDoOnSubscribe = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ContentViewModel.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessageCompanion + 13;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ContentViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Content) obj);
                int i5 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super Content> consumer = new Consumer() { // from class: br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ContentViewModel.FlutterError(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), new Object[]{function12, obj}, 999594194, zzee.ColorUtils(), -999594194);
                int i5 = IsEnabledMessageCompanion + 121;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ContentViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 27;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 89 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.home.content.presentation.viewmodel.ContentViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ContentViewModel.IsEnabledMessageCompanion(function13, obj);
                int i5 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(ContentViewModel contentViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(contentViewModel, "");
            contentViewModel.Messages_gKt.setValue(UiState.Loading.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(contentViewModel, "");
        contentViewModel.Messages_gKt.setValue(UiState.Loading.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 93 / 0;
        }
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(ContentViewModel contentViewModel, Content content) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentViewModel, "");
        MutableLiveData<UiState> mutableLiveData = contentViewModel.Messages_gKt;
        List<ContentItem> items = content.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApiCompanion + 93;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(ContentItemUiModelMapperKt.FlutterError((ContentItem) it.next()));
        }
        mutableLiveData.setValue(new UiState.Success(arrayList));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(ContentViewModel contentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(contentViewModel, "");
        contentViewModel.Messages_gKt.setValue(UiState.Error.INSTANCE);
        CrashReporter crashReporter = contentViewModel.ColorUtils;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.IsEnabledMessage(p0);
        int i4 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.IsEnabledMessage();
            int i3 = 21 / 0;
        } else {
            this.IsEnabledMessage.IsEnabledMessage();
        }
        int i4 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.ColorUtilsCompanion();
            throw null;
        }
        this.IsEnabledMessage.ColorUtilsCompanion();
        int i3 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ContentViewModel contentViewModel = (ContentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        contentViewModel.IsEnabledMessage.FlutterError();
        int i4 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ContentViewModel contentViewModel = (ContentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 109;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        LiveData<UiState> liveData = contentViewModel.WakelockPlusApi;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 115;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return liveData;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    public final void FlutterError() {
        FlutterError(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), new Object[]{this}, 1623245028, zzee.ColorUtils(), -1623245026);
    }

    public final LiveData<UiState> ColorUtils() {
        return (LiveData) FlutterError(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), new Object[]{this}, -1805654516, zzee.ColorUtils(), 1805654517);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ContentViewModel contentViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(contentViewModel);
        }
        ColorUtils(contentViewModel);
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApi + 81;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ContentViewModel contentViewModel, Content content) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(contentViewModel, content);
        int i4 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ContentViewModel contentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(contentViewModel, th);
        int i4 = WakelockPlusApiCompanion + 27;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        FlutterError(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 115;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }
}
