package br.com.xpinc.stock.management.position.graph.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.graph.domain.StockPositionGraphInteractor;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionGraph;
import br.com.xpinc.stock.management.position.graph.domain.model.StockPositionMaxMinGraph;
import br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphState;
import com.qualtrics.digital.u;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u0013\u0010\u001fR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\"0\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\u0015\u0010\u001fR!\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001a\u0010'"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragmentViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractor;", "p0", "Lio/reactivex/subjects/PublishSubject;", "", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Landroid/content/res/Resources;", "p3", "<init>", "(Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractor;Lio/reactivex/subjects/PublishSubject;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Landroid/content/res/Resources;)V", "", "onCreate", "()V", "WakelockPlusApi", "ToggleMessageCompanion", "onCleared", "ColorUtils", "Lbr/com/xpinc/stock/management/position/graph/domain/StockPositionGraphInteractor;", "IsEnabledMessage", "Lio/reactivex/subjects/PublishSubject;", "FlutterError", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroid/content/res/Resources;", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphState;", "ToggleMessage", "", "WakelockPlusApiCompanion", "Landroidx/lifecycle/Observer;", "Messages_gKt", "Lkotlin/Lazy;", "()Landroidx/lifecycle/Observer;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionGraphFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final StockPositionGraphInteractor ColorUtils;
    private final Resources ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CrashReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PublishSubject<Boolean> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Integer> WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Integer> IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<StockPositionGraphState> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<String> ToggleMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i8 | i4));
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i2 | i5));
        int i12 = i8 | i2;
        int i13 = (~(i4 | i2)) | (~i12);
        int i14 = i12 | i10;
        int i15 = i2 + i5 + i6 + ((-1468046718) * i3) + (327422179 * i);
        int i16 = i15 * i15;
        int i17 = (677926197 * i2) + 1810235392 + (1154460365 * i5) + (i11 * (-238267084)) + ((-238267084) * i13) + (238267084 * i14) + (916193280 * i6) + (1933049856 * i3) + (743702528 * i) + (286654464 * i16);
        int i18 = (i2 * (-645773371)) + 280972133 + (i5 * (-645772067)) + (i11 * (-652)) + (i13 * (-652)) + (i14 * 652) + (i6 * (-645772719)) + (i3 * 1523302178) + (i * 1475409363) + (i16 * (-1007288320));
        int i19 = i17 + (i18 * i18 * (-492175360));
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public StockPositionGraphFragmentViewModel(StockPositionGraphInteractor stockPositionGraphInteractor, PublishSubject<Boolean> publishSubject, CrashReporter crashReporter, Resources resources) {
        Intrinsics.checkNotNullParameter(stockPositionGraphInteractor, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = stockPositionGraphInteractor;
        this.FlutterError = publishSubject;
        this.IsEnabledMessageCompanion = crashReporter;
        this.ColorUtilsCompanion = resources;
        this.IsEnabledMessage = new MutableLiveData<>();
        this.ToggleMessage = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(0);
        this.WakelockPlusApi = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(resources.getString(R.string.IEngagementSignalsCallbackDefault));
        this.ToggleMessageCompanion = mutableLiveData2;
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 55;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Object[] objArr = {this.FlutterError};
                Observer observer = (Observer) StockPositionGraphFragmentViewModel.ColorUtils(u.b.ColorUtilsCompanion(), -1963919396, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1963919398, objArr, u.b.ColorUtilsCompanion());
                int i4 = ColorUtilsCompanion + 13;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 70 / 0;
                }
                return observer;
            }
        });
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = (StockPositionGraphFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Observer observer = (Observer) stockPositionGraphFragmentViewModel.WakelockPlusApiCompanion.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return observer;
    }

    private static final Observer ColorUtils(final StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionGraphFragmentViewModel, "");
        Observer observer = new Observer() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionGraphFragmentViewModel.IsEnabledMessageCompanion(this.IsEnabledMessage, ((Integer) obj).intValue());
                if (i4 != 0) {
                    int i5 = 23 / 0;
                }
            }
        };
        int i2 = ToggleMessage + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return observer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r3.FlutterError.onNext(java.lang.Boolean.TRUE);
        r3 = br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel.ToggleMessage + 21;
        br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if ((r3 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        r4 = 21 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if (r4 == 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r4 == 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r3.FlutterError.onNext(java.lang.Boolean.FALSE);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtils(br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel r3, int r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel.ToggleMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 97
            int r1 = r1 / 0
            if (r4 != 0) goto L27
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            if (r4 != 0) goto L27
        L1f:
            io.reactivex.subjects.PublishSubject<java.lang.Boolean> r3 = r3.FlutterError
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r3.onNext(r4)
            return
        L27:
            io.reactivex.subjects.PublishSubject<java.lang.Boolean> r3 = r3.FlutterError
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r3.onNext(r4)
            int r3 = br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel.ToggleMessage
            r4 = 21
            int r3 = r3 + r4
            int r1 = r3 % 128
            br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0 = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L3c
            int r4 = r4 / 0
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel.ColorUtils(br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel, int):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = (StockPositionGraphFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate();
            stockPositionGraphFragmentViewModel.WakelockPlusApi();
            stockPositionGraphFragmentViewModel.FlutterError.onNext(Boolean.FALSE);
            int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = u.b.ColorUtilsCompanion();
            stockPositionGraphFragmentViewModel.IsEnabledMessage.observeForever((Observer) ColorUtils(u.b.ColorUtilsCompanion(), 972140038, u.b.ColorUtilsCompanion(), iColorUtilsCompanion, -972140037, new Object[]{stockPositionGraphFragmentViewModel}, iColorUtilsCompanion2));
            int i3 = ToggleMessage + 63;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        super.onCreate();
        stockPositionGraphFragmentViewModel.WakelockPlusApi();
        stockPositionGraphFragmentViewModel.FlutterError.onNext(Boolean.FALSE);
        int iColorUtilsCompanion3 = u.b.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = u.b.ColorUtilsCompanion();
        stockPositionGraphFragmentViewModel.IsEnabledMessage.observeForever((Observer) ColorUtils(u.b.ColorUtilsCompanion(), 972140038, u.b.ColorUtilsCompanion(), iColorUtilsCompanion3, -972140037, new Object[]{stockPositionGraphFragmentViewModel}, iColorUtilsCompanion4));
        throw null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable<Pair<List<StockPositionGraph>, StockPositionMaxMinGraph>> observableIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = this.IsEnabledMessageCompanion;
                Pair pair = (Pair) obj;
                if (i4 != 0) {
                    return StockPositionGraphFragmentViewModel.ColorUtilsCompanion(stockPositionGraphFragmentViewModel, pair);
                }
                StockPositionGraphFragmentViewModel.ColorUtilsCompanion(stockPositionGraphFragmentViewModel, pair);
                throw null;
            }
        };
        Consumer<? super Pair<List<StockPositionGraph>, StockPositionMaxMinGraph>> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StockPositionGraphFragmentViewModel.IsEnabledMessage(function1, obj);
                    int i4 = 95 / 0;
                } else {
                    StockPositionGraphFragmentViewModel.IsEnabledMessage(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 105;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = this.FlutterError;
                Throwable th = (Throwable) obj;
                if (i4 == 0) {
                    return StockPositionGraphFragmentViewModel.ColorUtils(stockPositionGraphFragmentViewModel, th);
                }
                StockPositionGraphFragmentViewModel.ColorUtils(stockPositionGraphFragmentViewModel, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableIsEnabledMessage.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.graph.presentation.StockPositionGraphFragmentViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockPositionGraphFragmentViewModel.FlutterError(function12, obj);
                int i5 = IsEnabledMessage + 123;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionMaxMinGraph stockPositionMaxMinGraph;
        List<StockPositionGraph> list;
        StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = (StockPositionGraphFragmentViewModel) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionGraphFragmentViewModel, "");
            list = (List) pair.component1();
            stockPositionMaxMinGraph = (StockPositionMaxMinGraph) pair.component2();
            if (list.isEmpty()) {
                stockPositionGraphFragmentViewModel.ToggleMessage.postValue(new StockPositionGraphState.ShowGraph(list, stockPositionGraphFragmentViewModel.ColorUtils.IsEnabledMessageCompanion(list), stockPositionMaxMinGraph));
                stockPositionGraphFragmentViewModel.WakelockPlusApi.setValue(0);
            } else {
                stockPositionGraphFragmentViewModel.WakelockPlusApi.setValue(2);
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        } else {
            Intrinsics.checkNotNullParameter(stockPositionGraphFragmentViewModel, "");
            List<StockPositionGraph> list2 = (List) pair.component1();
            stockPositionMaxMinGraph = (StockPositionMaxMinGraph) pair.component2();
            if (true ^ list2.isEmpty()) {
                list = list2;
                stockPositionGraphFragmentViewModel.ToggleMessage.postValue(new StockPositionGraphState.ShowGraph(list, stockPositionGraphFragmentViewModel.ColorUtils.IsEnabledMessageCompanion(list), stockPositionMaxMinGraph));
                stockPositionGraphFragmentViewModel.WakelockPlusApi.setValue(0);
            }
            stockPositionGraphFragmentViewModel.WakelockPlusApi.setValue(2);
            int i32 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
            ToggleMessage = i32 % 128;
            int i42 = i32 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionGraphFragmentViewModel, "");
        stockPositionGraphFragmentViewModel.WakelockPlusApi.setValue(1);
        CrashReporter crashReporter = stockPositionGraphFragmentViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = u.b.ColorUtilsCompanion();
        this.IsEnabledMessage.removeObserver((Observer) ColorUtils(u.b.ColorUtilsCompanion(), 972140038, u.b.ColorUtilsCompanion(), iColorUtilsCompanion, -972140037, new Object[]{this}, iColorUtilsCompanion2));
        int i4 = ToggleMessage + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ToggleMessageCompanion();
            super.onCleared();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        ToggleMessageCompanion();
        super.onCleared();
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/graph/presentation/StockPositionGraphFragmentViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel = (StockPositionGraphFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Observer observerColorUtils = ColorUtils(stockPositionGraphFragmentViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return observerColorUtils;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = u.b.ColorUtilsCompanion();
        ColorUtils(u.b.ColorUtilsCompanion(), -447968523, u.b.ColorUtilsCompanion(), iColorUtilsCompanion, 447968523, new Object[]{this}, iColorUtilsCompanion2);
    }

    public final MutableLiveData<String> IsEnabledMessage() {
        MutableLiveData<String> mutableLiveData;
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            mutableLiveData = this.ToggleMessageCompanion;
            int i4 = 34 / 0;
        } else {
            mutableLiveData = this.ToggleMessageCompanion;
        }
        int i5 = i3 + 97;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<StockPositionGraphState> ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<StockPositionGraphState> mutableLiveData = this.ToggleMessage;
        int i5 = i2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        MutableLiveData<Integer> mutableLiveData = this.IsEnabledMessage;
        int i5 = i3 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Integer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel, Pair pair) {
        Object[] objArr = {stockPositionGraphFragmentViewModel, pair};
        return (Unit) ColorUtils(u.b.ColorUtilsCompanion(), -1425595545, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1425595548, objArr, u.b.ColorUtilsCompanion());
    }

    private final Observer<Integer> ColorUtilsCompanion() {
        Object[] objArr = {this};
        return (Observer) ColorUtils(u.b.ColorUtilsCompanion(), 972140038, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -972140037, objArr, u.b.ColorUtilsCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCodec + 33;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessage + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Observer FlutterError(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel) {
        Object[] objArr = {stockPositionGraphFragmentViewModel};
        return (Observer) ColorUtils(u.b.ColorUtilsCompanion(), -1963919396, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1963919398, objArr, u.b.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stockPositionGraphFragmentViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(stockPositionGraphFragmentViewModel, i);
        int i5 = ToggleMessage + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = ToggleMessage + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockPositionGraphFragmentViewModel stockPositionGraphFragmentViewModel, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        ToggleMessage = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = stockPositionGraphFragmentViewModel;
            objArr[1] = pair;
            int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
            int iColorUtilsCompanion2 = u.b.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        objArr[0] = stockPositionGraphFragmentViewModel;
        objArr[1] = pair;
        int iColorUtilsCompanion3 = u.b.ColorUtilsCompanion();
        int iColorUtilsCompanion4 = u.b.ColorUtilsCompanion();
        Unit unit = (Unit) ColorUtils(u.b.ColorUtilsCompanion(), -1425595545, u.b.ColorUtilsCompanion(), iColorUtilsCompanion3, 1425595548, objArr, iColorUtilsCompanion4);
        int i3 = ToggleMessage + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }
}
