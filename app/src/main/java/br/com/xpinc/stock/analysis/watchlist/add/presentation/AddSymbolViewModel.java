package br.com.xpinc.stock.analysis.watchlist.add.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.stock.analysis.watchlist.add.data.AddSymbolRepository;
import br.com.xpinc.stock.analysis.watchlist.add.domain.AddSymbolAnalytics;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolButtonState;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModelState;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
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
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\u0014\b\u0001\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010#\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0+8\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b \u0010.R \u0010,\u001a\b\u0012\u0004\u0012\u00020/0+8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b\u001f\u0010.R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\"\u00100R\"\u00103\u001a\b\u0012\u0004\u0012\u0002010+8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b\u001b\u0010.R\u001c\u00102\u001a\u00020\u00198\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u001b\u00104\"\u0004\b\"\u00105"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepository;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/add/domain/AddSymbolAnalytics;", "p1", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "Lio/reactivex/subjects/PublishSubject;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "p6", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepository;Lbr/com/xpinc/stock/analysis/watchlist/add/domain/AddSymbolAnalytics;Lbr/com/xpinc/commons/shared/reporter/CrashReporter;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lio/reactivex/subjects/PublishSubject;)V", "", "onCreate", "()V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "", "", "FlutterError", "(I)Z", "WakelockPlusApiCodec", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepository;", "ColorUtils", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/add/domain/AddSymbolAnalytics;", "IsEnabledMessage", "ToggleMessage", "Lbr/com/xpinc/commons/shared/reporter/CrashReporter;", "WakelockPlusApi", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "Messages_gKt", "Lio/reactivex/subjects/PublishSubject;", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanion", "Landroidx/lifecycle/MutableLiveData;", "()Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolButtonState;", "Ljava/util/List;", "Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolViewModelState;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "I", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AddSymbolViewModel extends BaseViewModel {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private MutableLiveData<AddSymbolViewModelState> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableLiveData<AddSymbolButtonState> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ArtificialStackFrames;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<QuoteSearchItem> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AddSymbolAnalytics IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final PublishSubject<List<QuoteSearchItem>> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final CrashReporter ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final AddSymbolRepository ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private MutableLiveData<Boolean> WakelockPlusApi;

    @Inject
    public AddSymbolViewModel(AddSymbolRepository addSymbolRepository, AddSymbolAnalytics addSymbolAnalytics, CrashReporter crashReporter, RemoteConfigRepository remoteConfigRepository, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, @Named(IsEnabledMessage = "PublisherSubjectList") PublishSubject<List<QuoteSearchItem>> publishSubject) {
        Intrinsics.checkNotNullParameter(addSymbolRepository, "");
        Intrinsics.checkNotNullParameter(addSymbolAnalytics, "");
        Intrinsics.checkNotNullParameter(crashReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(publishSubject, "");
        this.ColorUtils = addSymbolRepository;
        this.IsEnabledMessage = addSymbolAnalytics;
        this.ColorUtilsCompanion = crashReporter;
        this.FlutterError = remoteConfigRepository;
        this.IsEnabledMessageCompanion = scheduler;
        this.ToggleMessage = scheduler2;
        this.ToggleMessageCompanion = publishSubject;
        this.WakelockPlusApi = new MutableLiveData<>();
        this.WakelockPlusApiCompanion = new MutableLiveData<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new MutableLiveData<>();
    }

    private static final void WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
    }

    private static final Unit IsEnabledMessage(AddSymbolViewModel addSymbolViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
        CrashReporter crashReporter = addSymbolViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessage(AddSymbolViewModel addSymbolViewModel, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Boolean boolValueOf = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
            addSymbolViewModel.Messages_gKt = list;
            MutableLiveData<Boolean> mutableLiveData = addSymbolViewModel.WakelockPlusApi;
            boolValueOf.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
        addSymbolViewModel.Messages_gKt = list;
        MutableLiveData<Boolean> mutableLiveData2 = addSymbolViewModel.WakelockPlusApi;
        if (list != null) {
            boolValueOf = Boolean.valueOf(!list.isEmpty());
        } else {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        }
        mutableLiveData2.setValue(boolValueOf);
        return Unit.INSTANCE;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 37 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        PublishSubject<List<QuoteSearchItem>> publishSubject = this.ToggleMessageCompanion;
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) AddSymbolViewModel.IsEnabledMessageCompanion(-106370762, 106370764, DecodedChar.FlutterError(), new Object[]{this.IsEnabledMessageCompanion, (List) obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
                int i4 = ColorUtils + 105;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        };
        Consumer<? super List<QuoteSearchItem>> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AddSymbolViewModel.IsEnabledMessage(function1, obj);
                if (i4 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    AddSymbolViewModel.ColorUtilsCompanion(this.ColorUtils, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = AddSymbolViewModel.ColorUtilsCompanion(this.ColorUtils, (Throwable) obj);
                int i4 = ColorUtilsCompanion + 111;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(publishSubject.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AddSymbolViewModel.ColorUtilsCompanion(function12, obj);
                int i5 = IsEnabledMessage + 27;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }));
        this.WakelockPlusApi.setValue(Boolean.FALSE);
        this.IsEnabledMessage.FlutterError();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(AddSymbolViewModel addSymbolViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
        addSymbolViewModel.WakelockPlusApiCompanion.setValue(new AddSymbolButtonState.Loading(true));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final void ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void FlutterError(AddSymbolViewModel addSymbolViewModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
        addSymbolViewModel.WakelockPlusApiCompanion.setValue(new AddSymbolButtonState.Loading(false));
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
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

    private static final Unit FlutterError(AddSymbolViewModel addSymbolViewModel, List list, String str, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(str, "");
            bool.booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        if (bool.booleanValue()) {
            MutableLiveData<AddSymbolViewModelState> mutableLiveData = addSymbolViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0;
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                int i3 = WakelockPlusApiCompanioncodec2 + 107;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                int i4 = i3 % 2;
                arrayList.add(((QuoteSearchItem) it.next()).getName());
            }
            mutableLiveData.setValue(new AddSymbolViewModelState.Success(arrayList));
            addSymbolViewModel.IsEnabledMessage.ColorUtilsCompanion(str);
        } else {
            addSymbolViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(AddSymbolViewModelState.Failure.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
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

    private static final Unit ColorUtils(AddSymbolViewModel addSymbolViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(addSymbolViewModel, "");
        CrashReporter crashReporter = addSymbolViewModel.ColorUtilsCompanion;
        Intrinsics.checkNotNull(th);
        crashReporter.FlutterError(th);
        addSymbolViewModel.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(AddSymbolViewModelState.Failure.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        final List<QuoteSearchItem> list = this.Messages_gKt;
        if (list == null) {
            this.WakelockPlusApiCompanion.setValue(new AddSymbolButtonState.Loading(false));
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(AddSymbolViewModelState.Failure.INSTANCE);
            return;
        }
        if (((Boolean) IsEnabledMessageCompanion(-404456063, 404456067, DecodedChar.FlutterError(), new Object[]{this, Integer.valueOf(list.size())}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError())).booleanValue()) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.setValue(new AddSymbolViewModelState.SymbolsListLimitReached(this.FlutterError.WakelockPlusApiCompanioncodec2()));
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        Single<Boolean> singleObserveOn = this.ColorUtils.FlutterError(list).subscribeOn(this.ToggleMessage).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtils;
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 91;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    unitColorUtils = AddSymbolViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                    int i7 = 81 / 0;
                } else {
                    unitColorUtils = AddSymbolViewModel.ColorUtils(this.IsEnabledMessageCompanion);
                }
                int i8 = ColorUtils + 21;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return unitColorUtils;
            }
        };
        Single<Boolean> singleDoFinally = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 83;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                AddSymbolViewModel.IsEnabledMessageCompanion(-221858750, 221858751, DecodedChar.FlutterError(), new Object[]{function1, obj}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
                int i8 = FlutterError + 31;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
        }).doFinally(new Action() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 117;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                AddSymbolViewModel.IsEnabledMessageCompanion(138247423, -138247420, DecodedChar.FlutterError(), new Object[]{this.IsEnabledMessage}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
                int i8 = IsEnabledMessageCompanion + 89;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 23;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                Unit unitIsEnabledMessageCompanion = AddSymbolViewModel.IsEnabledMessageCompanion(this.ColorUtils, list, p0, (Boolean) obj);
                int i8 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Consumer<? super Boolean> consumer = new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 107;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                AddSymbolViewModel.ColorUtils(function12, obj);
                if (i7 != 0) {
                    int i8 = 66 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 15;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    AddSymbolViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = AddSymbolViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Throwable) obj);
                int i7 = ColorUtils + 23;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 22 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                AddSymbolViewModel.IsEnabledMessageCompanion(function13, obj);
                if (i7 == 0) {
                    throw null;
                }
            }
        }));
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        boolean z = false;
        AddSymbolViewModel addSymbolViewModel = (AddSymbolViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        if (addSymbolViewModel.ArtificialStackFrames + iIntValue >= addSymbolViewModel.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1()) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
        int i9 = i8 % 2;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = (~(i | i5)) | i2;
        int i8 = ~i;
        int i9 = ~((~i2) | i8 | i5);
        int i10 = (~(i5 | i2)) | (~(i8 | (~i5)));
        int i11 = i + i2 + i6 + (1616745821 * i4) + (2077170981 * i3);
        int i12 = i11 * i11;
        int i13 = ((-162656556) * i) + 1587019776 + (806482222 * i2) + ((-484569389) * i7) + (i9 * 484569389) + (484569389 * i10) + (321912832 * i6) + ((-395313152) * i4) + (904921088 * i3) + (345505792 * i12);
        int i14 = (i * (-1558553916)) + 318941677 + (i2 * (-1558553002)) + (i7 * (-457)) + (i9 * 457) + (i10 * 457) + (i6 * (-1558553459)) + (i4 * 397062201) + (i3 * 609114465) + (i12 * (-138936320));
        int i15 = i13 + (i14 * i14 * 1630011392);
        if (i15 == 1) {
            Function1 function1 = (Function1) objArr[0];
            Object obj = objArr[1];
            int i16 = 2 % 2;
            int i17 = WakelockPlusApiCompanioncodec2 + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i17 % 128;
            int i18 = i17 % 2;
            ToggleMessageCompanion(function1, obj);
            int i19 = WakelockPlusApiCompanioncodec2 + 105;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i19 % 128;
            int i20 = i19 % 2;
            return null;
        }
        if (i15 == 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i15 == 3) {
            return ColorUtilsCompanion(objArr);
        }
        if (i15 == 4) {
            return IsEnabledMessage(objArr);
        }
        AddSymbolViewModel addSymbolViewModel = (AddSymbolViewModel) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i21 = 2 % 2;
        int i22 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i23 = i22 + 31;
        WakelockPlusApiCompanioncodec2 = i23 % 128;
        int i24 = i23 % 2;
        addSymbolViewModel.ArtificialStackFrames = iIntValue;
        int i25 = i22 + 113;
        WakelockPlusApiCompanioncodec2 = i25 % 128;
        int i26 = i25 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AddSymbolViewModel addSymbolViewModel = (AddSymbolViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(addSymbolViewModel);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        AddSymbolViewModel addSymbolViewModel = (AddSymbolViewModel) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(addSymbolViewModel, list);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(int i) {
        IsEnabledMessageCompanion(1568000593, -1568000593, DecodedChar.FlutterError(), new Object[]{this, Integer.valueOf(i)}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    public final MutableLiveData<Boolean> IsEnabledMessageCompanion() {
        MutableLiveData<Boolean> mutableLiveData;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            mutableLiveData = this.WakelockPlusApi;
            int i4 = 71 / 0;
        } else {
            mutableLiveData = this.WakelockPlusApi;
        }
        int i5 = i2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<AddSymbolViewModelState> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<AddSymbolViewModelState> mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return mutableLiveData;
    }

    public final MutableLiveData<AddSymbolButtonState> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        MutableLiveData<AddSymbolButtonState> mutableLiveData = this.WakelockPlusApiCompanion;
        int i4 = i3 + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private final boolean FlutterError(int p0) {
        return ((Boolean) IsEnabledMessageCompanion(-404456063, 404456067, DecodedChar.FlutterError(), new Object[]{this, Integer.valueOf(p0)}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError())).booleanValue();
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(AddSymbolViewModel addSymbolViewModel) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(addSymbolViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(addSymbolViewModel);
        int i3 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AddSymbolViewModel addSymbolViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(addSymbolViewModel, th);
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AddSymbolViewModel addSymbolViewModel, List list, String str, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(addSymbolViewModel, list, str, bool);
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(AddSymbolViewModel addSymbolViewModel, List list) {
        return (Unit) IsEnabledMessageCompanion(-106370762, 106370764, DecodedChar.FlutterError(), new Object[]{addSymbolViewModel, list}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError());
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(AddSymbolViewModel addSymbolViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(addSymbolViewModel, th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
    }
}
