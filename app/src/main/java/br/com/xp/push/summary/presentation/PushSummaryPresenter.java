package br.com.xp.push.summary.presentation;

import android.content.Intent;
import android.os.Bundle;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.notificationcenter.domain.model.XPNotificationContent;
import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 02\u00020\u0001:\u00010B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u0012\u001a\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001aj\b\u0012\u0004\u0012\u00020\u001b`\u001cH\u0016¢\u0006\u0004\b\u0012\u0010\u001dJ)\u0010 \u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001e2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\"\u0010#J#\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\u0004\b\u0017\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010'R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010 \u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0014\u0010-\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0014\u0010%\u001a\u00020.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010/"}, d2 = {"Lbr/com/xp/push/summary/presentation/PushSummaryPresenter;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IPresenter;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IView;", "p0", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IInteractor;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "<init>", "(Lbr/com/xp/push/summary/domain/PushSummaryContract$IView;Lbr/com/xp/push/summary/domain/PushSummaryContract$IInteractor;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "attachView", "()V", "Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;", "ColorUtils", "(Lbr/com/xp/notificationcenter/domain/model/XPNotificationContent;)V", "", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/List;Ljava/util/ArrayList;)V", "", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(IILandroid/content/Intent;)V", "FlutterError", "(ILjava/util/ArrayList;)V", "detachView", "ToggleMessage", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IView;", "Lbr/com/xp/push/summary/domain/PushSummaryContract$IInteractor;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lio/reactivex/Scheduler;", "Messages_gKt", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushSummaryPresenter implements PushSummaryContract.IPresenter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable ToggleMessage;
    private final RemoteConfig IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PushSummaryContract.IInteractor ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final PushSummaryContract.IView ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final IReporter FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i2)) | i9 | (~(i8 | i2));
        int i11 = ~i2;
        int i12 = (~(i11 | i8 | i4)) | (~(i7 | i11 | i5));
        int i13 = i4 + i5 + i6 + ((-195996979) * i) + ((-904719387) * i3);
        int i14 = i13 * i13;
        int i15 = (i4 * 1886715248) + 940376064 + (1886715248 * i5) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i6) + ((-1389494272) * i) + (1623064576 * i3) + (1510801408 * i14);
        int i16 = (i4 * 1590984816) + 1398186415 + (i5 * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i6 * 1590985553) + (i * (-1025631779)) + (i3 * 1121679989) + (i14 * 622657536);
        int i17 = i15 + (i16 * i16 * (-1928134656));
        return i17 != 1 ? i17 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public PushSummaryPresenter(PushSummaryContract.IView iView, PushSummaryContract.IInteractor iInteractor, IReporter iReporter, RemoteConfig remoteConfig, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.ColorUtilsCompanion = iView;
        this.ColorUtils = iInteractor;
        this.FlutterError = iReporter;
        this.IsEnabledMessage = remoteConfig;
        this.IsEnabledMessageCompanion = scheduler;
        this.Messages_gKt = scheduler2;
        this.ToggleMessage = new CompositeDisposable();
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IPresenter
    public final void ColorUtilsCompanion(List<PendingItem> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : p0) {
            PendingItem pendingItem = (PendingItem) obj;
            if (pendingItem.getStatus() != 2) {
                int i2 = ToggleMessageCompanion + 17;
                WakelockPlusApiCompanion = i2 % 128;
                int i3 = i2 % 2;
                if (pendingItem.getStatus() != 3) {
                    int i4 = WakelockPlusApiCompanion + 59;
                    ToggleMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        arrayList.add(obj);
                        throw null;
                    }
                    arrayList.add(obj);
                } else {
                    continue;
                }
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            this.ColorUtilsCompanion.ColorUtils(arrayList2);
        }
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IPresenter
    public final void ColorUtils(final XPNotificationContent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            CompositeDisposable compositeDisposable = this.ToggleMessage;
            Single<Pair<Integer, List<PendingItem>>> singleSubscribeOn = this.ColorUtils.IsEnabledMessageCompanion(p0.getUrl()).observeOn(this.IsEnabledMessageCompanion).subscribeOn(this.Messages_gKt);
            final Function1 function1 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryPresenter$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessage + 117;
                    ColorUtils = i4 % 128;
                    if (i4 % 2 != 0) {
                        PushSummaryPresenter.$r8$lambda$wG5yzEIHiZaxKIjSOzeFcgPOLk4(this.FlutterError, (Disposable) obj2);
                        Object obj3 = null;
                        obj3.hashCode();
                        throw null;
                    }
                    Unit unit$r8$lambda$wG5yzEIHiZaxKIjSOzeFcgPOLk4 = PushSummaryPresenter.$r8$lambda$wG5yzEIHiZaxKIjSOzeFcgPOLk4(this.FlutterError, (Disposable) obj2);
                    int i5 = ColorUtils + 5;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return unit$r8$lambda$wG5yzEIHiZaxKIjSOzeFcgPOLk4;
                }
            };
            Single<Pair<Integer, List<PendingItem>>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryPresenter$$ExternalSyntheticLambda3
                private static int FlutterError = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 89;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    PushSummaryPresenter.$r8$lambda$GFHtsNNbkOOyTLMY0D0Z9gC4tas(function1, obj2);
                    int i6 = IsEnabledMessage + 101;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                }
            }).doFinally(new Action() { // from class: br.com.xp.push.summary.presentation.PushSummaryPresenter$$ExternalSyntheticLambda4
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Action
                public final void run() {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 125;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    PushSummaryPresenter.$r8$lambda$BKFh6OvcegK7kE1P86mdqhUXz1M(this.IsEnabledMessageCompanion);
                    int i6 = IsEnabledMessage + 65;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 99 / 0;
                    }
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryPresenter$$ExternalSyntheticLambda5
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 79;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    Unit unitM397$r8$lambda$CvcEdakz1mh9sczIBLwZXvRIko = PushSummaryPresenter.m397$r8$lambda$CvcEdakz1mh9sczIBLwZXvRIko(this.ColorUtils, p0, (Pair) obj2);
                    int i6 = IsEnabledMessageCompanion + 123;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        return unitM397$r8$lambda$CvcEdakz1mh9sczIBLwZXvRIko;
                    }
                    throw null;
                }
            };
            Consumer<? super Pair<Integer, List<PendingItem>>> consumer = new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryPresenter$$ExternalSyntheticLambda6
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 43;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    PushSummaryPresenter.$r8$lambda$mAoMAKxS7_lPMV42_TpUJ_gRG4E(function12, obj2);
                    int i6 = IsEnabledMessageCompanion + 91;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xp.push.summary.presentation.PushSummaryPresenter$$ExternalSyntheticLambda7
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 9;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    PushSummaryPresenter pushSummaryPresenter = this.ColorUtilsCompanion;
                    Throwable th = (Throwable) obj2;
                    if (i5 != 0) {
                        return PushSummaryPresenter.m398$r8$lambda$ETCLWKv00_J82Waa6oufeIQsbQ(pushSummaryPresenter, th);
                    }
                    PushSummaryPresenter.m398$r8$lambda$ETCLWKv00_J82Waa6oufeIQsbQ(pushSummaryPresenter, th);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.summary.presentation.PushSummaryPresenter$$ExternalSyntheticLambda8
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 79;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    PushSummaryPresenter.m401$r8$lambda$si2jYggN9LNUJS5n6npMyToOaY(function13, obj2);
                    int i6 = ColorUtilsCompanion + 47;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                }
            }));
            int i3 = WakelockPlusApiCompanion + 13;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 / 4;
            }
        }
    }

    private static final Unit ColorUtilsCompanion(PushSummaryPresenter pushSummaryPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
        pushSummaryPresenter.ColorUtilsCompanion.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 53;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessageCompanion = i2 % 128;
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

    private static final void FlutterError(PushSummaryPresenter pushSummaryPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
            pushSummaryPresenter.ColorUtilsCompanion.hideLoadingNow();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
        pushSummaryPresenter.ColorUtilsCompanion.hideLoadingNow();
        int i3 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            return null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        throw null;
    }

    private static final Unit ColorUtils(PushSummaryPresenter pushSummaryPresenter, XPNotificationContent xPNotificationContent, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
        Intrinsics.checkNotNullParameter(xPNotificationContent, "");
        if (!KotlinExtensionsKt.ToggleMessageCompanion(((Number) pair.getFirst()).intValue())) {
            PushSummaryContract.IView iView = pushSummaryPresenter.ColorUtilsCompanion;
        } else {
            int i2 = WakelockPlusApiCompanion + 119;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            pushSummaryPresenter.ColorUtilsCompanion.IsEnabledMessageCompanion((List) pair.getSecond());
            pushSummaryPresenter.ColorUtilsCompanion.FlutterError(xPNotificationContent.getTitle());
            int i4 = ToggleMessageCompanion + 111;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit IsEnabledMessageCompanion(PushSummaryPresenter pushSummaryPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
            IReporter iReporter = pushSummaryPresenter.FlutterError;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            PushSummaryContract.IView iView = pushSummaryPresenter.ColorUtilsCompanion;
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
        IReporter iReporter2 = pushSummaryPresenter.FlutterError;
        Intrinsics.checkNotNull(th);
        iReporter2.FlutterError(th);
        PushSummaryContract.IView iView2 = pushSummaryPresenter.ColorUtilsCompanion;
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fc  */
    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(java.util.List<br.com.xp.push.summary.domain.model.PendingItem> r8, java.util.ArrayList<br.com.xp.components.keyboard.model.Key> r9) throws br.com.xp.notificationcenter.domain.model.NotInitializedException {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.summary.presentation.PushSummaryPresenter.ColorUtilsCompanion(java.util.List, java.util.ArrayList):void");
    }

    private static final Unit IsEnabledMessageCompanion(PushSummaryPresenter pushSummaryPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
            pushSummaryPresenter.ColorUtilsCompanion.hideLoadingNow();
            pushSummaryPresenter.ColorUtilsCompanion.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
        pushSummaryPresenter.ColorUtilsCompanion.hideLoadingNow();
        pushSummaryPresenter.ColorUtilsCompanion.FlutterError();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit IsEnabledMessage(PushSummaryPresenter pushSummaryPresenter, Exception exc) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            pushSummaryPresenter.ColorUtilsCompanion.hideLoadingNow();
            pushSummaryPresenter.ColorUtilsCompanion.IsEnabledMessage(exc.getMessage());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(pushSummaryPresenter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        pushSummaryPresenter.ColorUtilsCompanion.hideLoadingNow();
        pushSummaryPresenter.ColorUtilsCompanion.IsEnabledMessage(exc.getMessage());
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 79;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 29 / 0;
        }
        return unit2;
    }

    @Override // br.com.xp.push.summary.domain.PushSummaryContract.IPresenter
    public final void IsEnabledMessageCompanion(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 91;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p2 != null) {
            if (p0 == 987) {
                Bundle extras = p2.getExtras();
                ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 183779631, new Object[]{this, Integer.valueOf(p1), extras != null ? extras.getParcelableArrayList("returnValue") : null}, -183779631, WebSocketReader.ColorUtils());
                return;
            }
            int i5 = i2 + 17;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (p0 == 63782) {
                ArrayList<PendingItem> parcelableArrayListExtra = p2.getParcelableArrayListExtra("pendingItemResponse");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = new ArrayList<>();
                    int i7 = ToggleMessageCompanion + 31;
                    WakelockPlusApiCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }
                ColorUtils(p1, parcelableArrayListExtra);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            br.com.xp.push.summary.presentation.PushSummaryPresenter r1 = (br.com.xp.push.summary.presentation.PushSummaryPresenter) r1
            r2 = 1
            r2 = r6[r2]
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = 2
            r6 = r6[r3]
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            int r4 = r3 % r3
            int r4 = br.com.xp.push.summary.presentation.PushSummaryPresenter.ToggleMessageCompanion
            int r4 = r4 + 9
            int r5 = r4 % 128
            br.com.xp.push.summary.presentation.PushSummaryPresenter.WakelockPlusApiCompanion = r5
            int r4 = r4 % r3
            r5 = -1
            if (r4 != 0) goto L26
            r4 = 3
            int r4 = r4 / r0
            if (r2 != r5) goto L2f
            goto L28
        L26:
            if (r2 != r5) goto L2f
        L28:
            if (r6 == 0) goto L2f
            br.com.xp.push.summary.domain.PushSummaryContract$IView r1 = r1.ColorUtilsCompanion
            r1.IsEnabledMessage(r6)
        L2f:
            int r6 = br.com.xp.push.summary.presentation.PushSummaryPresenter.WakelockPlusApiCompanion
            int r6 = r6 + 9
            int r1 = r6 % 128
            br.com.xp.push.summary.presentation.PushSummaryPresenter.ToggleMessageCompanion = r1
            int r6 = r6 % r3
            r1 = 0
            if (r6 == 0) goto L3e
            r6 = 95
            int r6 = r6 / r0
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.summary.presentation.PushSummaryPresenter.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private void ColorUtils(int p0, ArrayList<PendingItem> p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            int i3 = 41 / 0;
            if (p0 != -1) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0 != -1) {
                return;
            }
        }
        this.ColorUtilsCompanion.IsEnabledMessage(p1);
        if (!(!p1.isEmpty())) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
            return;
        }
        int i4 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i6 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 45 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage.dispose();
        int i4 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/summary/presentation/PushSummaryPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private void FlutterError(int p0, ArrayList<Key> p1) {
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 183779631, new Object[]{this, Integer.valueOf(p0), p1}, -183779631, WebSocketReader.ColorUtils());
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1086088962, new Object[]{function1, obj}, 1086088963, WebSocketReader.ColorUtils());
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1049861089, new Object[]{function1, obj}, -1049861087, WebSocketReader.ColorUtils());
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        Messages_gKt = i % 128;
        if (i % 2 != 0) {
            int i2 = 53 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$wG5yzEIHiZaxKIjSOzeFcgPOLk4(PushSummaryPresenter pushSummaryPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(pushSummaryPresenter);
        int i4 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return unitColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$si2jYggN9LNUJS5n6npMy-ToOaY, reason: not valid java name */
    public static /* synthetic */ void m401$r8$lambda$si2jYggN9LNUJS5n6npMyToOaY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1086088962, new Object[]{function1, obj}, 1086088963, WebSocketReader.ColorUtils());
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), -1086088962, new Object[]{function1, obj}, 1086088963, WebSocketReader.ColorUtils());
        int i3 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ void $r8$lambda$mAoMAKxS7_lPMV42_TpUJ_gRG4E(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1049861089, new Object[]{function1, obj}, -1049861087, WebSocketReader.ColorUtils());
        } else {
            ColorUtilsCompanion(WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1049861089, new Object[]{function1, obj}, -1049861087, WebSocketReader.ColorUtils());
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$Izmiz1A-hj1Dum79JKKVbOTm2uM, reason: not valid java name */
    public static /* synthetic */ Unit m400$r8$lambda$Izmiz1Ahj1Dum79JKKVbOTm2uM(PushSummaryPresenter pushSummaryPresenter, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pushSummaryPresenter);
        int i5 = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void $r8$lambda$GFHtsNNbkOOyTLMY0D0Z9gC4tas(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        int i4 = ToggleMessageCompanion + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$GCEOtswzHdcgk_t85co7-mUGrEs, reason: not valid java name */
    public static /* synthetic */ Unit m399$r8$lambda$GCEOtswzHdcgk_t85co7mUGrEs(PushSummaryPresenter pushSummaryPresenter, Exception exc) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(pushSummaryPresenter, exc);
        int i4 = WakelockPlusApiCompanion + 73;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    /* JADX INFO: renamed from: $r8$lambda$ETCLWKv00_J8-2Waa6oufeIQsbQ, reason: not valid java name */
    public static /* synthetic */ Unit m398$r8$lambda$ETCLWKv00_J82Waa6oufeIQsbQ(PushSummaryPresenter pushSummaryPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(pushSummaryPresenter, th);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pushSummaryPresenter, th);
        int i3 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$CvcEdakz1m-h9sczIBLwZXvRIko, reason: not valid java name */
    public static /* synthetic */ Unit m397$r8$lambda$CvcEdakz1mh9sczIBLwZXvRIko(PushSummaryPresenter pushSummaryPresenter, XPNotificationContent xPNotificationContent, Pair pair) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(pushSummaryPresenter, xPNotificationContent, pair);
        int i4 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$BKFh6OvcegK7kE1P86mdqhUXz1M(PushSummaryPresenter pushSummaryPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pushSummaryPresenter);
        int i4 = ToggleMessageCompanion + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }
}
