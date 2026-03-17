package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.data.PdfViewerRepositoryImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractor;
import br.com.xpinc.stock.dynamic.data.model.InsightItemVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.ActionNewsItemVo;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import br.com.xpinc.stock.dynamic.presentation.adapter.Dynamic;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.InsightHeaderRenderer;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.InsightIconItemRenderer;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.InsightItemRenderer;
import br.com.xpinc.stock.dynamic.presentation.adapter.renderers.WatchlistEmptyStateViewRenderer;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\u0018\u00002\u00020\u00012\u00020\u0002BG\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0016\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010&R&\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001a\u0010,R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020-0'8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b\u001f\u0010,R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0'8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b\u0016\u0010,"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/dynamic/domain/ActionNewsItemVo;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractor;", "p0", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Landroid/content/res/Resources;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "", "p6", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractor;Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Landroid/content/res/Resources;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Z)V", "", "onCreate", "()V", "Lbr/com/xpinc/stock/dynamic/data/model/InsightItemVO;", "FlutterError", "(Lbr/com/xpinc/stock/dynamic/data/model/InsightItemVO;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractor;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "()Lbr/com/xpinc/stock/dynamic/presentation/adapter/Dynamic;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtilsCompanion", "Messages_gKt", "Landroid/content/res/Resources;", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "ColorUtils", "WakelockPlusApi", "Z", "Landroidx/lifecycle/MutableLiveData;", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightsViewModel extends BaseViewModel implements ActionNewsItemVo {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final InsightInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Dynamic FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;
    private final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<List<SimpleVO>> Messages_gKt;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i4 | i6);
        int i8 = i5 | i7;
        int i9 = (~(i6 | (~i5))) | i4;
        int i10 = i4 + i5 + i + ((-1932811043) * i2) + (1521317780 * i3);
        int i11 = i10 * i10;
        int i12 = ((i4 * (-919556932)) - 154402816) + ((-919556932) * i5) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i) + ((-2098724864) * i2) + ((-1398800384) * i3) + ((-1444151296) * i11);
        int i13 = (i4 * 1794637580) + 2133191799 + (i5 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i * 1794637741) + (i2 * (-1844343719)) + (i3 * (-1188939004)) + (i11 * (-394526720));
        return i12 + ((i13 * i13) * 821297152) != 1 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public InsightsViewModel(InsightInteractor insightInteractor, Dynamic dynamic, IReporter iReporter, Resources resources, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, @Named(IsEnabledMessage = "IsNews") boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(insightInteractor, "");
        Intrinsics.checkNotNullParameter(dynamic, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessageCompanion = insightInteractor;
        this.FlutterError = dynamic;
        this.ColorUtilsCompanion = iReporter;
        this.IsEnabledMessage = resources;
        this.ColorUtils = scheduler;
        this.ToggleMessageCompanion = scheduler2;
        this.WakelockPlusApi = z;
        MutableLiveData<List<SimpleVO>> mutableLiveData = new MutableLiveData<>();
        String strColorUtilsCompanion = DynamicComponent.ArtificialStackFrames.ColorUtilsCompanion();
        if (z) {
            i = R.string.WakelockPlusApiCompanioncodec2;
        } else {
            i = R.string.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 105;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
        }
        mutableLiveData.setValue(CollectionsKt.listOf(new SimpleVO(strColorUtilsCompanion, resources.getString(i), null)));
        this.Messages_gKt = mutableLiveData;
        this.ToggleMessage = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        int i4 = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        this.FlutterError.FlutterError(new InsightHeaderRenderer());
        InsightsViewModel insightsViewModel = this;
        this.FlutterError.FlutterError(new InsightIconItemRenderer(insightsViewModel));
        this.FlutterError.FlutterError(new InsightItemRenderer(insightsViewModel));
        this.FlutterError.FlutterError(new WatchlistEmptyStateViewRenderer());
        this.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<List<SimpleVO>> singleObserveOn = this.IsEnabledMessageCompanion.ColorUtilsCompanion().subscribeOn(this.ToggleMessageCompanion).observeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = InsightsViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (List) obj);
                int i5 = IsEnabledMessage + 95;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Consumer<? super List<SimpleVO>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    InsightsViewModel.ColorUtilsCompanion(function1, obj);
                    throw null;
                }
                InsightsViewModel.ColorUtilsCompanion(function1, obj);
                int i4 = IsEnabledMessage + 61;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 26 / 0;
                }
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) InsightsViewModel.IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -2123467346, 2123467347, new Object[]{this.IsEnabledMessage, (Throwable) obj}, PdfViewerRepositoryImpl.FlutterError());
                int i5 = ColorUtilsCompanion + 9;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    InsightsViewModel.FlutterError(function12, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                InsightsViewModel.FlutterError(function12, obj);
                int i4 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }));
        int i2 = WakelockPlusApiCodec + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel r3, java.util.List r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel.WakelockPlusApiCodec
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L49
            goto L32
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L32
            goto L49
        L32:
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel.WakelockPlusApiCodec
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L55
            androidx.lifecycle.MutableLiveData<java.util.List<br.com.xpinc.stock.dynamic.data.model.SimpleVO>> r1 = r3.Messages_gKt
            r1.setValue(r4)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r3.WakelockPlusApiCompanion
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r3.setValue(r4)
        L49:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r4 = r4 + 51
            int r1 = r4 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel.WakelockPlusApiCodec = r1
            int r4 = r4 % r0
            return r3
        L55:
            androidx.lifecycle.MutableLiveData<java.util.List<br.com.xpinc.stock.dynamic.data.model.SimpleVO>> r0 = r3.Messages_gKt
            r0.setValue(r4)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r3.WakelockPlusApiCompanion
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r3.setValue(r4)
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel.IsEnabledMessage(br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel, java.util.List):kotlin.Unit");
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(InsightsViewModel insightsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(insightsViewModel, "");
        IReporter iReporter = insightsViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InsightsViewModel insightsViewModel = (InsightsViewModel) objArr[0];
        InsightItemVO insightItemVO = (InsightItemVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(insightItemVO, "");
            insightsViewModel.ToggleMessage.setValue(insightsViewModel.IsEnabledMessageCompanion.FlutterError(insightItemVO.getAction()));
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(insightItemVO, "");
        insightsViewModel.ToggleMessage.setValue(insightsViewModel.IsEnabledMessageCompanion.FlutterError(insightItemVO.getAction()));
        int i3 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InsightsViewModel insightsViewModel = (InsightsViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(insightsViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.domain.ActionNewsItemVo
    public final void FlutterError(InsightItemVO p0) {
        IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), 1792143204, -1792143204, new Object[]{this, p0}, PdfViewerRepositoryImpl.FlutterError());
    }

    public final MutableLiveData<List<SimpleVO>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 111;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<List<SimpleVO>> mutableLiveData = this.Messages_gKt;
        int i5 = i2 + 51;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final Dynamic IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        Dynamic dynamic = this.FlutterError;
        int i5 = i3 + 27;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return dynamic;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Boolean> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 81;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        int i5 = i3 + 91;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 43;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<String> mutableLiveData = this.ToggleMessage;
        int i5 = i2 + 75;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(InsightsViewModel insightsViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(insightsViewModel, list);
        }
        IsEnabledMessage(insightsViewModel, list);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(InsightsViewModel insightsViewModel, Throwable th) {
        return (Unit) IsEnabledMessageCompanion(PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), PdfViewerRepositoryImpl.FlutterError(), -2123467346, 2123467347, new Object[]{insightsViewModel, th}, PdfViewerRepositoryImpl.FlutterError());
    }
}
