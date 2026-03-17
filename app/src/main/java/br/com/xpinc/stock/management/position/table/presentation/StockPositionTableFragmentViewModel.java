package br.com.xpinc.stock.management.position.table.presentation;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.table.domain.StockPositionTableInteractor;
import br.com.xpinc.stock.management.position.table.domain.model.TableVO;
import br.com.xpinc.stock.management.position.table.presentation.adapter.CellListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.JsonToStringWriter;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B/\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0007¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b\u0016\u0010!R \u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b\u001c\u0010!R \u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010 \u001a\u0004\b\u001a\u0010!R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020%0\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b\u0012\u0010!R!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0'8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b#\u0010(\u001a\u0004\b\u0018\u0010)"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragmentViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/management/position/table/presentation/adapter/CellListener;", "Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractor;", "p0", "Lio/reactivex/subjects/PublishSubject;", "", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Landroid/content/res/Resources;", "p3", "<init>", "(Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractor;Lio/reactivex/subjects/PublishSubject;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Landroid/content/res/Resources;)V", "", "onCreate", "()V", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "(Z)V", "ToggleMessage", "onCleared", "FlutterError", "Lbr/com/xpinc/stock/management/position/table/domain/StockPositionTableInteractor;", "IsEnabledMessage", "Lio/reactivex/subjects/PublishSubject;", "ColorUtils", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;", "Landroidx/lifecycle/MutableLiveData;", "", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/management/position/table/domain/model/TableVO;", "ToggleMessageCompanion", "Messages_gKt", "", "WakelockPlusApi", "Landroidx/lifecycle/Observer;", "Lkotlin/Lazy;", "()Landroidx/lifecycle/Observer;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionTableFragmentViewModel extends BaseViewModel implements CellListener {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CrashReporter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Integer> Messages_gKt;
    private final StockPositionTableInteractor FlutterError;
    private final PublishSubject<Boolean> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<TableVO> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableLiveData<String> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Integer> ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = ~i2;
        int i9 = ~i3;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i5 | i3);
        int i12 = (~(i3 | i5)) | (~(i7 | i9)) | i8;
        int i13 = i2 + i5 + i4 + (62936680 * i6) + ((-2032430997) * i);
        int i14 = i13 * i13;
        int i15 = ((-476632153) * i2) + 797966336 + (1756943451 * i5) + (i10 * (-1030695846)) + ((-1030695846) * i11) + (1030695846 * i12) + ((-1507328000) * i4) + ((-264241152) * i6) + ((-222822400) * i) + (2040594432 * i14);
        int i16 = ((i2 * 1175661207) - 43826732) + (i5 * 1175659659) + (i10 * (-774)) + (i11 * (-774)) + (i12 * 774) + (i4 * 1175660433) + (i6 * 1188219112) + (i * (-816965221)) + (i14 * 1798373376);
        int i17 = i15 + (i16 * i16 * 914292736);
        if (i17 == 1) {
            return IsEnabledMessage(objArr);
        }
        if (i17 == 2) {
            return FlutterError(objArr);
        }
        if (i17 != 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        final StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel = (StockPositionTableFragmentViewModel) objArr[0];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionTableFragmentViewModel, "");
        Observer observer = new Observer() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i19 = 2 % 2;
                int i20 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i20 % 128;
                if (i20 % 2 != 0) {
                    StockPositionTableFragmentViewModel.ColorUtils(this.FlutterError, ((Integer) obj).intValue());
                    throw null;
                }
                StockPositionTableFragmentViewModel.ColorUtils(this.FlutterError, ((Integer) obj).intValue());
                int i21 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i21 % 128;
                int i22 = i21 % 2;
            }
        };
        int i19 = Messages_gKt + 75;
        WakelockPlusApiCodec = i19 % 128;
        int i20 = i19 % 2;
        return observer;
    }

    @Inject
    public StockPositionTableFragmentViewModel(StockPositionTableInteractor stockPositionTableInteractor, PublishSubject<Boolean> publishSubject, CrashReporter crashReporter, Resources resources) {
        Intrinsics.checkNotNullParameter(stockPositionTableInteractor, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = stockPositionTableInteractor;
        this.IsEnabledMessage = publishSubject;
        this.IsEnabledMessageCompanion = crashReporter;
        this.ColorUtils = resources;
        this.ColorUtilsCompanion = new MutableLiveData<>();
        this.ToggleMessageCompanion = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(0);
        this.Messages_gKt = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(resources.getString(R.string.IEngagementSignalsCallbackDefault));
        this.ToggleMessage = mutableLiveData2;
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 11;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Observer observerIsEnabledMessage = StockPositionTableFragmentViewModel.IsEnabledMessage(this.ColorUtilsCompanion);
                if (i3 == 0) {
                    int i4 = 79 / 0;
                }
                return observerIsEnabledMessage;
            }
        });
    }

    private final Observer<Integer> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Observer<Integer> observer = (Observer) this.WakelockPlusApi.getValue();
        int i3 = Messages_gKt + 43;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return observer;
    }

    private static final void ColorUtilsCompanion(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 121;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(stockPositionTableFragmentViewModel, "");
        if (i != 0) {
            stockPositionTableFragmentViewModel.IsEnabledMessage.onNext(Boolean.TRUE);
            return;
        }
        int i5 = WakelockPlusApiCodec + 117;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            stockPositionTableFragmentViewModel.IsEnabledMessage.onNext(Boolean.FALSE);
        } else {
            stockPositionTableFragmentViewModel.IsEnabledMessage.onNext(Boolean.FALSE);
            int i6 = 1 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        WakelockPlusApiCompanion();
        this.IsEnabledMessage.onNext(Boolean.FALSE);
        this.ColorUtilsCompanion.observeForever(IsEnabledMessage());
        int i4 = WakelockPlusApiCodec + 29;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Observable<TableVO> observableIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StockPositionTableFragmentViewModel.ColorUtils(JsonToStringWriter.IsEnabledMessage(), 305769007, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), -305769005, new Object[]{this.IsEnabledMessage, (TableVO) obj}, JsonToStringWriter.IsEnabledMessage());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super TableVO> consumer = new Consumer() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionTableFragmentViewModel.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtils + 15;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StockPositionTableFragmentViewModel.FlutterError(this.IsEnabledMessage, (Throwable) obj);
                int i5 = ColorUtils + 49;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        };
        compositeDisposable.ColorUtilsCompanion(observableIsEnabledMessageCompanion.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.management.position.table.presentation.StockPositionTableFragmentViewModel$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockPositionTableFragmentViewModel.IsEnabledMessage(function12, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCodec + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = Messages_gKt + 53;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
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

    private static final Unit IsEnabledMessageCompanion(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel, TableVO tableVO) {
        int i = 2;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 69;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(stockPositionTableFragmentViewModel, "");
        stockPositionTableFragmentViewModel.ToggleMessageCompanion.setValue(tableVO);
        MutableLiveData<Integer> mutableLiveData = stockPositionTableFragmentViewModel.Messages_gKt;
        if (tableVO.getCell().isEmpty()) {
            int i5 = Messages_gKt + 97;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
        } else {
            i = 0;
        }
        mutableLiveData.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel = (StockPositionTableFragmentViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 23;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionTableFragmentViewModel, "");
        } else {
            Intrinsics.checkNotNullParameter(stockPositionTableFragmentViewModel, "");
        }
        stockPositionTableFragmentViewModel.Messages_gKt.setValue(1);
        CrashReporter crashReporter = stockPositionTableFragmentViewModel.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCodec + 91;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    @Override // br.com.xpinc.stock.management.position.table.presentation.adapter.CellListener
    public final void ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.onNext(Boolean.valueOf(p0));
            int i3 = 86 / 0;
        } else {
            this.IsEnabledMessage.onNext(Boolean.valueOf(p0));
        }
        int i4 = WakelockPlusApiCodec + 13;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.removeObserver(IsEnabledMessage());
        int i4 = WakelockPlusApiCodec + 17;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage();
        super.onCleared();
        int i4 = WakelockPlusApiCodec + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/StockPositionTableFragmentViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel = (StockPositionTableFragmentViewModel) objArr[0];
        TableVO tableVO = (TableVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stockPositionTableFragmentViewModel, tableVO);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockPositionTableFragmentViewModel, tableVO);
        int i3 = Messages_gKt + 69;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel = (StockPositionTableFragmentViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 123;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        MutableLiveData<String> mutableLiveData = stockPositionTableFragmentViewModel.ToggleMessage;
        int i5 = i3 + 93;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<String> ColorUtilsCompanion() {
        return (MutableLiveData) ColorUtils(JsonToStringWriter.IsEnabledMessage(), -816598991, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 816598991, new Object[]{this}, JsonToStringWriter.IsEnabledMessage());
    }

    public final MutableLiveData<TableVO> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 61;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<TableVO> mutableLiveData = this.ToggleMessageCompanion;
        int i5 = i2 + 83;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final MutableLiveData<Integer> FlutterError() {
        MutableLiveData<Integer> mutableLiveData;
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 == 0) {
            mutableLiveData = this.ColorUtilsCompanion;
            int i4 = 14 / 0;
        } else {
            mutableLiveData = this.ColorUtilsCompanion;
        }
        int i5 = i3 + 103;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Integer> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 67;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.Messages_gKt;
        int i5 = i2 + 27;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static final Observer IsEnabledMessageCompanion(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel) {
        return (Observer) ColorUtils(JsonToStringWriter.IsEnabledMessage(), -508689940, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 508689943, new Object[]{stockPositionTableFragmentViewModel}, JsonToStringWriter.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessageCompanion(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel, Throwable th) {
        return (Unit) ColorUtils(JsonToStringWriter.IsEnabledMessage(), 386500097, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), -386500096, new Object[]{stockPositionTableFragmentViewModel, th}, JsonToStringWriter.IsEnabledMessage());
    }

    static {
        int i = ArtificialStackFrames + 101;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit FlutterError(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Unit unit = (Unit) ColorUtils(JsonToStringWriter.IsEnabledMessage(), 386500097, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), -386500096, new Object[]{stockPositionTableFragmentViewModel, th}, JsonToStringWriter.IsEnabledMessage());
        int i3 = WakelockPlusApiCodec + 67;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 50 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Observer IsEnabledMessage(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Observer observer = (Observer) ColorUtils(JsonToStringWriter.IsEnabledMessage(), -508689940, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), 508689943, new Object[]{stockPositionTableFragmentViewModel}, JsonToStringWriter.IsEnabledMessage());
        int i4 = WakelockPlusApiCodec + 115;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return observer;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCodec + 93;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = Messages_gKt + 99;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel, TableVO tableVO) {
        return (Unit) ColorUtils(JsonToStringWriter.IsEnabledMessage(), 305769007, JsonToStringWriter.IsEnabledMessage(), JsonToStringWriter.IsEnabledMessage(), -305769005, new Object[]{stockPositionTableFragmentViewModel, tableVO}, JsonToStringWriter.IsEnabledMessage());
    }

    public static /* synthetic */ void ColorUtils(StockPositionTableFragmentViewModel stockPositionTableFragmentViewModel, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 25;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion(stockPositionTableFragmentViewModel, i);
        int i5 = WakelockPlusApiCodec + 63;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
