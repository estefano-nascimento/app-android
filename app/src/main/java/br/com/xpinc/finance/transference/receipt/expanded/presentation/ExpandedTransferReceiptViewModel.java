package br.com.xpinc.finance.transference.receipt.expanded.presentation;

import androidx.view.MutableLiveData;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import br.com.xpinc.financecomponenents.patterns.RXExtKt;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptState;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/expanded/presentation/ExpandedTransferReceiptViewModel;", "Lbr/com/xpinc/financecomponenents/success/base/BaseExpandedReceiptViewModel;", "Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "<init>", "(Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "onCreate", "()V", "", "IsEnabledMessageCompanion", "(Ljava/lang/Throwable;)V", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/transference/receipt/expanded/domain/model/TransferReceiptInformation;", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExpandedTransferReceiptViewModel extends BaseExpandedReceiptViewModel {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TransferReceiptInformation IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = i | i7 | i8;
        int i10 = ~(i4 | i7);
        int i11 = (~(i7 | i8)) | (~i);
        int i12 = i + i3 + i2 + ((-1537480081) * i5) + ((-1176924877) * i6);
        int i13 = i12 * i12;
        int i14 = (((-324914750) * i) - 1179058176) + ((-1443770816) * i3) + (1588055615 * i9) + (i10 * (-1588055615)) + ((-1588055615) * i11) + (1263140864 * i2) + (1226178560 * i5) + ((-1044512768) * i6) + (1201733632 * i13);
        int i15 = (i * 1018573086) + 1206756779 + (i3 * 1018572224) + (i9 * (-431)) + (i10 * 431) + (i11 * 431) + (i2 * 1018572655) + (i5 * (-758184159)) + (i6 * (-595421667)) + (i13 * (-1647378432));
        int i16 = i14 + (i15 * i15 * 1518272512);
        if (i16 == 1) {
            return ColorUtils(objArr);
        }
        if (i16 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        final ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel = (ExpandedTransferReceiptViewModel) objArr[0];
        int i17 = 2 % 2;
        Single singleDelay = Single.just(Boolean.TRUE).delay(2L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleDelay, "");
        Single singleFlutterError = RXExtKt.FlutterError(singleDelay, expandedTransferReceiptViewModel.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i18 = 2 % 2;
                int i19 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i19 % 128;
                if (i19 % 2 == 0) {
                    ExpandedTransferReceiptViewModel.IsEnabledMessage(this.FlutterError);
                    throw null;
                }
                Unit unitIsEnabledMessage = ExpandedTransferReceiptViewModel.IsEnabledMessage(this.FlutterError);
                int i20 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i20 % 128;
                if (i20 % 2 == 0) {
                    int i21 = 63 / 0;
                }
                return unitIsEnabledMessage;
            }
        };
        Single singleDoOnSubscribe = singleFlutterError.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i18 = 2 % 2;
                int i19 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                ExpandedTransferReceiptViewModel.IsEnabledMessageCompanion(function1, obj);
                int i21 = IsEnabledMessage + 125;
                IsEnabledMessageCompanion = i21 % 128;
                int i22 = i21 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i18 = 2 % 2;
                int i19 = ColorUtils + 91;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                Unit unitColorUtils = ExpandedTransferReceiptViewModel.ColorUtils(this.FlutterError);
                int i21 = ColorUtils + 125;
                IsEnabledMessageCompanion = i21 % 128;
                if (i21 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i18 = 2 % 2;
                int i19 = IsEnabledMessage + 27;
                ColorUtils = i19 % 128;
                int i20 = i19 % 2;
                ExpandedTransferReceiptViewModel.ColorUtils(function12, obj);
                int i21 = IsEnabledMessage + 11;
                ColorUtils = i21 % 128;
                int i22 = i21 % 2;
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i18 = 2 % 2;
                int i19 = ColorUtils + 63;
                ColorUtilsCompanion = i19 % 128;
                int i20 = i19 % 2;
                Unit unitFlutterError = ExpandedTransferReceiptViewModel.FlutterError(this.IsEnabledMessage, (Throwable) obj);
                int i21 = ColorUtilsCompanion + 23;
                ColorUtils = i21 % 128;
                if (i21 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        expandedTransferReceiptViewModel.getCompositeDisposable().ColorUtilsCompanion(singleDoOnSubscribe.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptViewModel$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i18 = 2 % 2;
                int i19 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i19 % 128;
                if (i19 % 2 == 0) {
                    ExpandedTransferReceiptViewModel.IsEnabledMessage(957579962, a.IsEnabledMessageCompanion(), -957579961, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{function13, obj});
                    int i20 = 53 / 0;
                } else {
                    ExpandedTransferReceiptViewModel.IsEnabledMessage(957579962, a.IsEnabledMessageCompanion(), -957579961, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{function13, obj});
                }
                int i21 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i21 % 128;
                int i22 = i21 % 2;
            }
        }));
        int i18 = FlutterError + 49;
        ColorUtilsCompanion = i18 % 128;
        int i19 = i18 % 2;
        return null;
    }

    @Inject
    public ExpandedTransferReceiptViewModel(TransferReceiptInformation transferReceiptInformation, SchedulerFacade schedulerFacade, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessage = transferReceiptInformation;
        this.ColorUtilsCompanion = schedulerFacade;
        this.FlutterError = iReporter;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        int i = 2 % 2;
        super.onCreate();
        TransferReceiptInformation transferReceiptInformation = this.IsEnabledMessage;
        if (transferReceiptInformation != null) {
            ToggleMessage().setValue(new BaseExpandedReceiptState.PopulateView(transferReceiptInformation.getReceiptVO()));
            if (this.IsEnabledMessage.getStartsReceiptShared()) {
                int i2 = FlutterError + 117;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                IsEnabledMessage(-1051501906, a.IsEnabledMessageCompanion(), 1051501906, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this});
            }
        }
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptViewModel
    public final void IsEnabledMessageCompanion(Throwable p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ToggleMessage().setValue(BaseExpandedReceiptState.ShowShareReceiptError.INSTANCE);
        this.FlutterError.FlutterError(p0);
        int i4 = ColorUtilsCompanion + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 12 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = FlutterError + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit FlutterError(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel) {
        MutableLiveData<Integer> mutableLiveDataColorUtils;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 29;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptViewModel, "");
            mutableLiveDataColorUtils = expandedTransferReceiptViewModel.ColorUtils();
            i = 2;
        } else {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptViewModel, "");
            mutableLiveDataColorUtils = expandedTransferReceiptViewModel.ColorUtils();
            i = 2;
        }
        mutableLiveDataColorUtils.setValue(i);
        return Unit.INSTANCE;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 91 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel) {
        MutableLiveData<BaseExpandedReceiptState> mutableLiveDataToggleMessage;
        BaseExpandedReceiptState.ShareReceipt shareReceipt;
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptViewModel, "");
            expandedTransferReceiptViewModel.ColorUtils().setValue(0);
            mutableLiveDataToggleMessage = expandedTransferReceiptViewModel.ToggleMessage();
            shareReceipt = BaseExpandedReceiptState.ShareReceipt.INSTANCE;
        } else {
            Intrinsics.checkNotNullParameter(expandedTransferReceiptViewModel, "");
            expandedTransferReceiptViewModel.ColorUtils().setValue(1);
            mutableLiveDataToggleMessage = expandedTransferReceiptViewModel.ToggleMessage();
            shareReceipt = BaseExpandedReceiptState.ShareReceipt.INSTANCE;
        }
        mutableLiveDataToggleMessage.setValue(shareReceipt);
        Unit unit = Unit.INSTANCE;
        int i3 = FlutterError + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ColorUtils(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(expandedTransferReceiptViewModel, "");
        Intrinsics.checkNotNull(th);
        expandedTransferReceiptViewModel.IsEnabledMessageCompanion(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 57 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(-1302436629, a.IsEnabledMessageCompanion(), 1302436631, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{function1, obj});
        int i4 = FlutterError + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void IsEnabledMessage() {
        IsEnabledMessage(-1051501906, a.IsEnabledMessageCompanion(), 1051501906, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{this});
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        IsEnabledMessage(-1302436629, a.IsEnabledMessageCompanion(), 1302436631, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), new Object[]{function1, obj});
    }

    public static /* synthetic */ void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = ColorUtilsCompanion + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(expandedTransferReceiptViewModel);
        int i4 = FlutterError + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(expandedTransferReceiptViewModel, th);
        }
        ColorUtils(expandedTransferReceiptViewModel, th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(ExpandedTransferReceiptViewModel expandedTransferReceiptViewModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(expandedTransferReceiptViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(expandedTransferReceiptViewModel);
        int i3 = ColorUtilsCompanion + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
