package br.com.xp.push.pendingItem.fragments.pdf.presentation.normal;

import android.content.res.Resources;
import br.com.xp.push.R;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import io.ktor.client.request.BuildersKt;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.io.InputStream;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0014\u0010#\u001a\u00020!8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\""}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "p0", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "p1", "Landroid/content/res/Resources;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;Landroid/content/res/Resources;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "", "FlutterError", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "attachView", "()V", "", "ColorUtils", "(Ljava/lang/String;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/Boolean;)V", "detachView", "ColorUtilsCompanion", "ToggleMessageCompanion", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "IsEnabledMessage", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "Landroid/content/res/Resources;", "Lio/reactivex/Scheduler;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewPresenter implements PdfViewContract.IPresenter {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Resources FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PdfViewContract.IInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PdfViewContract.IView IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~(i6 | i4 | i2);
        int i8 = ~i6;
        int i9 = ~i4;
        int i10 = ~(i8 | i9);
        int i11 = ~i2;
        int i12 = (~(i8 | i11)) | i10 | (~(i9 | i11));
        int i13 = i11 | i10;
        int i14 = i6 + i4 + i3 + (105149790 * i) + ((-719480883) * i5);
        int i15 = i14 * i14;
        int i16 = (i6 * (-424837635)) + 281018368 + ((-424837635) * i4) + (1798143484 * i7) + (i12 * (-1798143484)) + ((-1798143484) * i13) + (2071986176 * i3) + ((-654311424) * i) + (1702887424 * i5) + ((-155189248) * i15);
        int i17 = (i6 * 910058005) + 1460508013 + (i4 * 910058005) + (i7 * (-484)) + (i12 * 484) + (i13 * 484) + (i3 * 910058489) + (i * (-759332242)) + (i5 * (-1121784475)) + (i15 * 1086324736);
        return i16 + ((i17 * i17) * (-1925185536)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public PdfViewPresenter(PdfViewContract.IView iView, PdfViewContract.IInteractor iInteractor, Resources resources, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.IsEnabledMessage = iView;
        this.IsEnabledMessageCompanion = iInteractor;
        this.FlutterError = resources;
        this.ColorUtilsCompanion = scheduler;
        this.ColorUtils = scheduler2;
        this.WakelockPlusApiCompanion = new CompositeDisposable();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PdfViewPresenter pdfViewPresenter = (PdfViewPresenter) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pendingItem, "");
        pdfViewPresenter.ColorUtilsCompanion(pendingItem);
        int i4 = ToggleMessage + 29;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
        pdfViewPresenter.IsEnabledMessage.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 59;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void FlutterError(PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
        pdfViewPresenter.IsEnabledMessage.hideLoadingNow();
        int i4 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PdfViewPresenter pdfViewPresenter = (PdfViewPresenter) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
            ((Boolean) pair.getFirst()).booleanValue();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
        if (!((Boolean) pair.getFirst()).booleanValue()) {
            pdfViewPresenter.IsEnabledMessage.ColorUtils();
        } else {
            pdfViewPresenter.IsEnabledMessage.FlutterError((InputStream) pair.getSecond());
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 117;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 8 / 0;
        }
        return unit;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 16 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
            pdfViewPresenter.IsEnabledMessage.ColorUtils();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
        pdfViewPresenter.IsEnabledMessage.ColorUtils();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 11;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 == null) {
            this.IsEnabledMessage.ColorUtils();
            int i3 = WakelockPlusApiCompanion + 125;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        CompositeDisposable compositeDisposable = this.WakelockPlusApiCompanion;
        Single<Pair<Boolean, InputStream>> singleSubscribeOn = this.IsEnabledMessageCompanion.IsEnabledMessage(p0).observeOn(this.ColorUtilsCompanion).subscribeOn(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Unit unit$r8$lambda$JxGlRf5_5P59s6AysR3wqL0LV10 = PdfViewPresenter.$r8$lambda$JxGlRf5_5P59s6AysR3wqL0LV10(this.ColorUtils, (Disposable) obj2);
                int i7 = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return unit$r8$lambda$JxGlRf5_5P59s6AysR3wqL0LV10;
            }
        };
        Single<Pair<Boolean, InputStream>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 9;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                PdfViewPresenter.$r8$lambda$_YM67c9xtNKzDGXoS2MWu5xBkTU(function1, obj2);
                int i7 = FlutterError + 19;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return;
                }
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
        }).doFinally(new Action() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 111;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                PdfViewPresenter.$r8$lambda$1PwdQWltZA202zX784m86yEMPuo(this.IsEnabledMessageCompanion);
                int i7 = ColorUtils + 55;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 53;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Unit unit$r8$lambda$ljJepjuBEvrrUiUqSnV_rf8yLTo = PdfViewPresenter.$r8$lambda$ljJepjuBEvrrUiUqSnV_rf8yLTo(this.ColorUtilsCompanion, (Pair) obj2);
                int i7 = ColorUtils + 7;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return unit$r8$lambda$ljJepjuBEvrrUiUqSnV_rf8yLTo;
            }
        };
        Consumer<? super Pair<Boolean, InputStream>> consumer = new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 53;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                PdfViewPresenter.$r8$lambda$2pDTMNxgja88bkSwqpu012KPS7Q(function12, obj2);
                if (i6 == 0) {
                    int i7 = 22 / 0;
                }
            }
        };
        final Function1 function13 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 123;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    PdfViewPresenter.$r8$lambda$i1bGn6Z3srnFBCqPVIAGqg3y14M(this.FlutterError, (Throwable) obj2);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$i1bGn6Z3srnFBCqPVIAGqg3y14M = PdfViewPresenter.$r8$lambda$i1bGn6Z3srnFBCqPVIAGqg3y14M(this.FlutterError, (Throwable) obj2);
                int i6 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 26 / 0;
                }
                return unit$r8$lambda$i1bGn6Z3srnFBCqPVIAGqg3y14M;
            }
        };
        compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 23;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                PdfViewPresenter.$r8$lambda$ocSTxfgJSTUM2w2sN5VF9u8ZRHQ(function13, obj2);
                int i7 = IsEnabledMessageCompanion + 7;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    throw null;
                }
            }
        }));
    }

    public final void IsEnabledMessageCompanion(Boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (Intrinsics.areEqual(p0, Boolean.TRUE)) {
            this.IsEnabledMessage.FlutterError();
            int i4 = WakelockPlusApiCompanion + 29;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanion.dispose();
            return;
        }
        this.WakelockPlusApiCompanion.dispose();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(PendingItem p0) {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        String str = "";
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.WakelockPlusApiCompanioncodec2);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String rightButtonTitle = p0.getContent().getRightButtonTitle();
        if (rightButtonTitle == null) {
            int i2 = WakelockPlusApiCompanion + 85;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            rightButtonTitle = "";
        }
        String leftButtonTitle = p0.getContent().getLeftButtonTitle();
        if (leftButtonTitle == null) {
            int i3 = ToggleMessage + 11;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str = leftButtonTitle;
        }
        if (!StringsKt.isBlank(rightButtonTitle)) {
            string = rightButtonTitle;
        }
        if (!StringsKt.isBlank(str)) {
            string2 = str;
        }
        this.IsEnabledMessage.IsEnabledMessageCompanion(string, string2);
    }

    public final void FlutterError(PendingItem p0) {
        FlutterError(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 1753715929, new Object[]{this, p0}, BuildersKt.IsEnabledMessage(), -1753715929);
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(PdfViewPresenter pdfViewPresenter, Pair pair) {
        return (Unit) FlutterError(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 169796265, new Object[]{pdfViewPresenter, pair}, BuildersKt.IsEnabledMessage(), -169796264);
    }

    public static /* synthetic */ void $r8$lambda$ocSTxfgJSTUM2w2sN5VF9u8ZRHQ(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$ljJepjuBEvrrUiUqSnV_rf8yLTo(PdfViewPresenter pdfViewPresenter, Pair pair) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            unit = (Unit) FlutterError(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 169796265, new Object[]{pdfViewPresenter, pair}, BuildersKt.IsEnabledMessage(), -169796264);
            int i3 = 6 / 0;
        } else {
            unit = (Unit) FlutterError(BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), BuildersKt.IsEnabledMessage(), 169796265, new Object[]{pdfViewPresenter, pair}, BuildersKt.IsEnabledMessage(), -169796264);
        }
        int i4 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$i1bGn6Z3srnFBCqPVIAGqg3y14M(PdfViewPresenter pdfViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(pdfViewPresenter);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(pdfViewPresenter);
        int i3 = WakelockPlusApiCompanion + 17;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void $r8$lambda$_YM67c9xtNKzDGXoS2MWu5xBkTU(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 81;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$JxGlRf5_5P59s6AysR3wqL0LV10(PdfViewPresenter pdfViewPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(pdfViewPresenter);
        }
        IsEnabledMessageCompanion(pdfViewPresenter);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$2pDTMNxgja88bkSwqpu012KPS7Q(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$1PwdQWltZA202zX784m86yEMPuo(PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pdfViewPresenter);
        int i4 = ToggleMessage + 59;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
