package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import android.content.Intent;
import android.content.res.Resources;
import br.com.xp.push.R;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xp.push.summary.domain.model.EditPendingOrder;
import br.com.xp.push.summary.domain.model.PendingEditOrderItem;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.eventbus.Eventbus;
import br.com.xpinc.mobile.commons.session.eventbus.model.EventbusData;
import com.google.android.material.transition.FadeModeEvaluators;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 82\u00020\u0001:\u00018BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0015\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00170\u001e2\u0006\u0010\u0003\u001a\u00020\u001d2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0015\u0010\u001fJ)\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001d2\b\u0010\u0007\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\u001b\u0010!J!\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u001d2\b\u0010\u0005\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\u0015\u0010\"J!\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\u001b\u0010#J!\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\u0019\u0010#J!\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u000f\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020%H\u0016¢\u0006\u0004\b\u0019\u0010&J\u000f\u0010'\u001a\u00020\u0011H\u0016¢\u0006\u0004\b'\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0016R\u0014\u0010*\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010+R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0015\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u00100R\u0014\u0010,\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0014\u00102\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u00101R\u0018\u00103\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010.\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b2\u00105R\u0014\u0010(\u001a\u0002068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u00107"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewPresenter;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IView;", "p0", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IInteractor;", "p1", "Landroid/content/res/Resources;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "p6", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IView;Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IInteractor;Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;)V", "", "attachView", "()V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "IsEnabledMessageCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "", "(Ljava/lang/String;Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "IsEnabledMessage", "", "FlutterError", "(Z)V", "", "Lkotlin/Pair;", "(ILjava/lang/String;)Lkotlin/Pair;", "Landroid/content/Intent;", "(IILandroid/content/Intent;)V", "(ILandroid/content/Intent;)V", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Landroid/content/Intent;)V", "ColorUtilsCompanion", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "(Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;)V", "detachView", "WakelockPlusApi", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IView;", "ColorUtils", "Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/EditOrderViewContract$IInteractor;", "WakelockPlusApiCompanion", "Landroid/content/res/Resources;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/mobile/commons/session/eventbus/Eventbus;", "ToggleMessageCompanion", "Messages_gKt", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "Lbr/com/xp/push/summary/domain/model/PendingEditOrderItem;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditOrderViewPresenter implements EditOrderViewContract.IPresenter {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Eventbus ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final EditOrderViewContract.IInteractor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Scheduler WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApi;
    private PendingItem Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private PendingEditOrderItem ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final EditOrderViewContract.IView ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00bf, code lost:
    
        if (r8 != 10851) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00c7, code lost:
    
        if (r8 != 1238) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00cb, code lost:
    
        if (r8 != 1255) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00cd, code lost:
    
        r6.ColorUtils.IsEnabledMessageCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d3, code lost:
    
        r6.IsEnabledMessageCompanion(r0, r9);
        r6 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCodec = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00df, code lost:
    
        if ((r6 % 2) == 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e1, code lost:
    
        r7 = 4 % 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e3, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object ColorUtilsCompanion(int r6, int r7, int r8, java.lang.Object[] r9, int r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.ColorUtilsCompanion(int, int, int, java.lang.Object[], int, int, int):java.lang.Object");
    }

    @Inject
    public EditOrderViewPresenter(EditOrderViewContract.IView iView, EditOrderViewContract.IInteractor iInteractor, Resources resources, IReporter iReporter, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, Eventbus eventbus) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(iInteractor, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(eventbus, "");
        this.ColorUtils = iView;
        this.FlutterError = iInteractor;
        this.ColorUtilsCompanion = resources;
        this.IsEnabledMessage = iReporter;
        this.IsEnabledMessageCompanion = scheduler;
        this.WakelockPlusApiCompanion = scheduler2;
        this.ToggleMessageCompanion = eventbus;
        this.WakelockPlusApi = new CompositeDisposable();
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IPresenter
    public final void IsEnabledMessageCompanion(PendingItem p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FlutterError(p0);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError(p0);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(EditOrderViewPresenter editOrderViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(editOrderViewPresenter, "");
        editOrderViewPresenter.ColorUtils.showLoading();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return unit;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 17;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void FlutterError(EditOrderViewPresenter editOrderViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(editOrderViewPresenter, "");
        editOrderViewPresenter.ColorUtils.hideLoadingNow();
        int i4 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        EditOrderViewPresenter editOrderViewPresenter = (EditOrderViewPresenter) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(editOrderViewPresenter, "");
        if (!(!KotlinExtensionsKt.ToggleMessageCompanion(((Number) pair.getFirst()).intValue()))) {
            int i2 = WakelockPlusApiCodec + 79;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                editOrderViewPresenter.ColorUtils.IsEnabledMessage((PendingEditOrderItem) pair.getSecond());
                int i3 = 74 / 0;
            } else {
                editOrderViewPresenter.ColorUtils.IsEnabledMessage((PendingEditOrderItem) pair.getSecond());
            }
            int i4 = WakelockPlusApiCodec + 115;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            editOrderViewPresenter.ColorUtils.ToggleMessage();
        }
        return Unit.INSTANCE;
    }

    private static final void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        EditOrderViewPresenter editOrderViewPresenter = (EditOrderViewPresenter) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(editOrderViewPresenter, "");
        editOrderViewPresenter.ColorUtils.ToggleMessage();
        IReporter iReporter = editOrderViewPresenter.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return unit;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IPresenter
    public final void IsEnabledMessageCompanion(String p0, PendingItem p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.Messages_gKt = p1;
        ColorUtilsCompanion();
        if (p0 != null) {
            CompositeDisposable compositeDisposable = this.WakelockPlusApi;
            Single<Pair<Integer, PendingEditOrderItem>> singleSubscribeOn = this.FlutterError.IsEnabledMessageCompanion(p0).observeOn(this.IsEnabledMessageCompanion).subscribeOn(this.WakelockPlusApiCompanion);
            final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda5
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 91;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unit$r8$lambda$D2dzbu5PgzACnRpH1Z0j_f0Wr1I = EditOrderViewPresenter.$r8$lambda$D2dzbu5PgzACnRpH1Z0j_f0Wr1I(this.FlutterError, (Disposable) obj);
                    int i7 = IsEnabledMessageCompanion + 31;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return unit$r8$lambda$D2dzbu5PgzACnRpH1Z0j_f0Wr1I;
                }
            };
            Single<Pair<Integer, PendingEditOrderItem>> singleDoFinally = singleSubscribeOn.doOnSubscribe(new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda6
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 43;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    EditOrderViewPresenter.$r8$lambda$SRxn05bnnLQ3cy3CXOdftPWU6go(function1, obj);
                    int i7 = FlutterError + 81;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 98 / 0;
                    }
                }
            }).doFinally(new Action() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda7
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Action
                public final void run() {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 111;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    EditOrderViewPresenter.$r8$lambda$w_91_oFQNbEU65ZbcxRMO1539xc(this.FlutterError);
                    if (i6 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            final Function1 function12 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda8
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 89;
                    FlutterError = i5 % 128;
                    Object obj2 = null;
                    if (i5 % 2 != 0) {
                        EditOrderViewPresenter.$r8$lambda$CkFKZmSlrZB7sjsM5GWejvxQloY(this.IsEnabledMessageCompanion, (Pair) obj);
                        obj2.hashCode();
                        throw null;
                    }
                    Unit unit$r8$lambda$CkFKZmSlrZB7sjsM5GWejvxQloY = EditOrderViewPresenter.$r8$lambda$CkFKZmSlrZB7sjsM5GWejvxQloY(this.IsEnabledMessageCompanion, (Pair) obj);
                    int i6 = ColorUtils + 5;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        return unit$r8$lambda$CkFKZmSlrZB7sjsM5GWejvxQloY;
                    }
                    obj2.hashCode();
                    throw null;
                }
            };
            Consumer<? super Pair<Integer, PendingEditOrderItem>> consumer = new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda9
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 123;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    EditOrderViewPresenter.m359$r8$lambda$HmpbCm8HmFawsJfiWRC3LtUSeE(function12, obj);
                    if (i6 == 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            final Function1 function13 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda10
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 93;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitM358$r8$lambda$7nF86LDWaKTLaH9Nx2Z5u_xQCg = EditOrderViewPresenter.m358$r8$lambda$7nF86LDWaKTLaH9Nx2Z5u_xQCg(this.FlutterError, (Throwable) obj);
                    int i7 = ColorUtilsCompanion + 97;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return unitM358$r8$lambda$7nF86LDWaKTLaH9Nx2Z5u_xQCg;
                }
            };
            compositeDisposable.ColorUtilsCompanion(singleDoFinally.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 15;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    EditOrderViewPresenter.$r8$lambda$JzjT7LCyKNL1Q4JkYv3B4n5bsx8(function13, obj);
                    int i7 = FlutterError + 87;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        throw null;
                    }
                }
            }));
            int i4 = WakelockPlusApiCodec + 41;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        }
        IsEnabledMessage();
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit ColorUtils(EditOrderViewPresenter editOrderViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(editOrderViewPresenter, "");
        editOrderViewPresenter.ColorUtils.ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCodec + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtils(EditOrderViewPresenter editOrderViewPresenter, Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(editOrderViewPresenter, "");
            IReporter iReporter = editOrderViewPresenter.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            iReporter.FlutterError(th);
            unit = Unit.INSTANCE;
            int i3 = 18 / 0;
        } else {
            Intrinsics.checkNotNullParameter(editOrderViewPresenter, "");
            IReporter iReporter2 = editOrderViewPresenter.IsEnabledMessage;
            Intrinsics.checkNotNull(th);
            iReporter2.FlutterError(th);
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCodec + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        Observable<EventbusData> observableObserveOn = this.ToggleMessageCompanion.IsEnabledMessage("investments_checkout_pop_flutter").subscribeOn(this.WakelockPlusApiCompanion).observeOn(this.IsEnabledMessageCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM360$r8$lambda$Qmh6gQQGmLHb3jeCglGlKVkNU = EditOrderViewPresenter.m360$r8$lambda$Qmh6gQQGmLHb3jeCglGlKVkNU(this.ColorUtilsCompanion, (EventbusData) obj);
                int i5 = FlutterError + 97;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 19 / 0;
                }
                return unitM360$r8$lambda$Qmh6gQQGmLHb3jeCglGlKVkNU;
            }
        };
        Consumer<? super EventbusData> consumer = new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                EditOrderViewPresenter.$r8$lambda$acaf7wDaOoRy7Wu82EVaWTKKUdg(function1, obj);
                int i5 = IsEnabledMessage + 31;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$q6sN_TAK9c5mUoJcxhjLdGTA8rE = EditOrderViewPresenter.$r8$lambda$q6sN_TAK9c5mUoJcxhjLdGTA8rE(this.ColorUtilsCompanion, (Throwable) obj);
                int i5 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$q6sN_TAK9c5mUoJcxhjLdGTA8rE;
            }
        };
        this.WakelockPlusApi.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                EditOrderViewPresenter.m361$r8$lambda$u2bjiPb5gh_METwTig4rurisCc(function12, obj);
                if (i4 != 0) {
                    throw null;
                }
            }
        }));
        int i2 = WakelockPlusApiCodec + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IPresenter
    public final void FlutterError(boolean p0) {
        int i = 2 % 2;
        PendingItem pendingItem = this.Messages_gKt;
        if (pendingItem != null) {
            int i2 = WakelockPlusApiCodec + 69;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (!p0) {
                this.ColorUtils.FlutterError(pendingItem);
                return;
            }
            EditOrderViewContract.IView.DefaultImpls.ColorUtils$default(this.ColorUtils, pendingItem, null, 2, null);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IPresenter
    public final Pair<Boolean, String> IsEnabledMessageCompanion(int p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.ColorUtilsCompanion(p0, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Pair<Boolean, String> pairColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1);
        int i3 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return pairColorUtilsCompanion;
    }

    private final void IsEnabledMessageCompanion(int p0, Intent p1) {
        int i = 2 % 2;
        PendingItem pendingItem = this.Messages_gKt;
        if (pendingItem != null) {
            if (p0 == -1) {
                FlutterError(pendingItem, p1);
                return;
            }
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i3 = i2 + 71;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            if (p0 == 0) {
                IsEnabledMessage(pendingItem);
                return;
            }
            int i5 = i2 + 121;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private final void FlutterError(PendingItem p0, Intent p1) {
        int i = 2 % 2;
        PendingEditOrderItem pendingEditOrderItem = this.ToggleMessage;
        if (pendingEditOrderItem != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            EditPendingOrder order = pendingEditOrderItem.getOrder();
            if (order != null) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
                WakelockPlusApiCodec = i4 % 128;
                Object obj = null;
                if (i4 % 2 != 0) {
                    order.getCloseMobileNotification();
                    throw null;
                }
                Boolean closeMobileNotification = order.getCloseMobileNotification();
                if (closeMobileNotification != null) {
                    int i5 = WakelockPlusApiCodec + 119;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                    if (i5 % 2 == 0) {
                        closeMobileNotification.booleanValue();
                        obj.hashCode();
                        throw null;
                    }
                    if (!closeMobileNotification.booleanValue()) {
                        this.ColorUtils.ColorUtils();
                        return;
                    }
                    IsEnabledMessage(p0, p1);
                    int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
                    WakelockPlusApiCodec = i6 % 128;
                    int i7 = i6 % 2;
                    return;
                }
            }
        }
        IsEnabledMessage(p0, p1);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xp.push.summary.domain.model.PendingItem r5, android.content.Intent r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            if (r6 == 0) goto L22
            int r2 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r2 = r2 + 55
            int r3 = r2 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCodec = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L1e
            android.os.Bundle r6 = r6.getExtras()
            if (r6 == 0) goto L22
            java.lang.String r0 = "returnValue"
            java.util.ArrayList r1 = r6.getParcelableArrayList(r0)
            goto L2b
        L1e:
            r6.getExtras()
            throw r1
        L22:
            int r6 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r6 = r6 + 51
            int r2 = r6 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCodec = r2
            int r6 = r6 % r0
        L2b:
            if (r1 == 0) goto L32
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r6 = r4.ColorUtils
            r6.ColorUtils(r5, r1)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.IsEnabledMessage(br.com.xp.push.summary.domain.model.PendingItem, android.content.Intent):void");
    }

    private final void IsEnabledMessage(PendingItem pendingItem) {
        EditPendingOrder order;
        Boolean closeMobileNotification;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        PendingEditOrderItem pendingEditOrderItem = this.ToggleMessage;
        if (pendingEditOrderItem == null || (order = pendingEditOrderItem.getOrder()) == null || (closeMobileNotification = order.getCloseMobileNotification()) == null) {
            this.ColorUtils.FlutterError(pendingItem);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        if (closeMobileNotification.booleanValue()) {
            this.ColorUtils.FlutterError(pendingItem);
            return;
        }
        this.ColorUtils.ColorUtils();
        int i5 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xp.push.summary.domain.model.PendingItem) = (r1v4 br.com.xp.push.summary.domain.model.PendingItem), (r1v23 br.com.xp.push.summary.domain.model.PendingItem) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCodec
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            br.com.xp.push.summary.domain.model.PendingItem r1 = r5.Messages_gKt
            r3 = 37
            int r3 = r3 / r2
            if (r1 == 0) goto L73
            goto L1b
        L17:
            br.com.xp.push.summary.domain.model.PendingItem r1 = r5.Messages_gKt
            if (r1 == 0) goto L73
        L1b:
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IInteractor r3 = r5.FlutterError
            java.lang.String r4 = r1.getNotificationId()
            boolean r3 = r3.ColorUtilsCompanion(r4)
            if (r3 == 0) goto L73
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IInteractor r3 = r5.FlutterError
            java.lang.String r1 = r1.getNotificationId()
            boolean r1 = r3.FlutterError(r1)
            r3 = 1
            r1 = r1 ^ r3
            if (r1 == r3) goto L59
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            java.lang.String r2 = "Aceitar"
            r1.FlutterError(r2, r3)
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            r1.IsEnabledMessage()
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            r1.FlutterError()
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            int r2 = br.com.xp.push.R.string._CREATION
            int r3 = br.com.xp.push.R.string.CoroutineDebuggingKt
            r1.IsEnabledMessage(r2, r3)
            int r1 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            return
        L59:
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            java.lang.String r3 = "Rejeitar"
            r1.FlutterError(r3, r2)
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            r1.IsEnabledMessage()
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            r1.FlutterError()
            br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract$IView r1 = r5.ColorUtils
            int r3 = br.com.xp.push.R.string.ICustomTabsServiceDefault
            int r4 = br.com.xp.push.R.string.ICustomTabsCallback
            r1.IsEnabledMessage(r3, r4)
        L73:
            int r1 = br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 73
            int r3 = r1 % 128
            br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.WakelockPlusApiCodec = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L81
            r0 = 31
            int r0 = r0 / r2
        L81:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewPresenter.ColorUtilsCompanion():void");
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IPresenter
    public final void IsEnabledMessage(PendingEditOrderItem p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ToggleMessage = p0;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessage = p0;
        PendingItem pendingItem = this.Messages_gKt;
        if (pendingItem != null) {
            if (p0.getOrder().getProductType() == 10) {
                this.ColorUtils.ColorUtils(p0, pendingItem.getNotificationId());
                return;
            }
            if (p0.getOrder().getProductType() == 14) {
                int i3 = WakelockPlusApiCodec + 63;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
                int i4 = i3 % 2;
                this.ColorUtils.ColorUtilsCompanion("accountMaintenance", pendingItem.getNotificationId());
                int i5 = WakelockPlusApiCodec + 51;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
                int i6 = i5 % 2;
                return;
            }
            if (p0.getOrder().getProductType() == 15) {
                int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
                WakelockPlusApiCodec = i7 % 128;
                int i8 = i7 % 2;
                this.ColorUtils.ColorUtilsCompanion("wireTransfer", pendingItem.getNotificationId());
                return;
            }
            if (p0.getOrder().getProductType() == 16) {
                this.ColorUtils.ColorUtilsCompanion("acats", pendingItem.getNotificationId());
                return;
            }
            if (p0.getOrder().getProductType() == 8) {
                this.ColorUtils.IsEnabledMessageCompanion(p0, pendingItem.getNotificationId());
                return;
            }
            if (this.FlutterError.ColorUtilsCompanion(pendingItem.getNotificationId())) {
                int i9 = WakelockPlusApiCodec + 47;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
                int i10 = i9 % 2;
                EditOrderViewContract.IView.DefaultImpls.ColorUtils$default(this.ColorUtils, pendingItem, null, 2, null);
                int i11 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
                WakelockPlusApiCodec = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
                return;
            }
            if (StringsKt.equals(p0.getOrder().getOrderType(), PendingItemContent.TYPE_REDEMPTION, true)) {
                this.ColorUtils.IsEnabledMessage(p0, pendingItem.getNotificationId());
                return;
            }
            this.ColorUtils.FlutterError(p0, pendingItem.getNotificationId());
            int i12 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
            WakelockPlusApiCodec = i12 % 128;
            int i13 = i12 % 2;
        }
        int i14 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i14 % 128;
        int i15 = i14 % 2;
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void detachView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi.dispose();
        int i4 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(PendingItem p0) {
        int i = 2 % 2;
        String string = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.ColorUtilsCompanion.getString(R.string.WakelockPlusApiCodec);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String rightButtonTitle = p0.getContent().getRightButtonTitle();
        if (rightButtonTitle == null) {
            rightButtonTitle = "";
        }
        String leftButtonTitle = p0.getContent().getLeftButtonTitle();
        String str = leftButtonTitle != null ? leftButtonTitle : "";
        if (!StringsKt.isBlank(rightButtonTitle)) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            int i3 = i2 % 128;
            WakelockPlusApiCodec = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 3;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            string = rightButtonTitle;
        }
        if (!StringsKt.isBlank(str)) {
            string2 = str;
        }
        this.ColorUtils.ColorUtils(string, string2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/presentation/EditOrderViewPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract.IPresenter
    public final void FlutterError(int p0, int p1, Intent p2) {
        Object[] objArr = {this, Integer.valueOf(p0), Integer.valueOf(p1), p2};
        ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1188651441, objArr, -1188651440, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    @Override // br.com.xp.base.BaseMvpPresenter
    public final void attachView() {
        ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1729557214, new Object[]{this}, -1729557212, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1816437553, new Object[]{function1, obj}, -1816437550, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private static final Unit ColorUtilsCompanion(EditOrderViewPresenter editOrderViewPresenter, Throwable th) {
        Object[] objArr = {editOrderViewPresenter, th};
        return (Unit) ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 15136584, objArr, -15136584, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    private static final Unit IsEnabledMessageCompanion(EditOrderViewPresenter editOrderViewPresenter, Pair pair) {
        Object[] objArr = {editOrderViewPresenter, pair};
        return (Unit) ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1190160113, objArr, -1190160109, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ArtificialStackFrames + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$w_91_oFQNbEU65ZbcxRMO1539xc(EditOrderViewPresenter editOrderViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(editOrderViewPresenter);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$u2bjiPb5gh_METwTig-4rurisCc, reason: not valid java name */
    public static /* synthetic */ void m361$r8$lambda$u2bjiPb5gh_METwTig4rurisCc(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1816437553, new Object[]{function1, obj}, -1816437550, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 12 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$q6sN_TAK9c5mUoJcxhjLdGTA8rE(EditOrderViewPresenter editOrderViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(editOrderViewPresenter, th);
        }
        ColorUtils(editOrderViewPresenter, th);
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$acaf7wDaOoRy7Wu82EVaWTKKUdg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$SRxn05bnnLQ3cy3CXOdftPWU6go(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$Qmh6gQQGmLHb3-jeCglG-lKVkNU, reason: not valid java name */
    public static /* synthetic */ Unit m360$r8$lambda$Qmh6gQQGmLHb3jeCglGlKVkNU(EditOrderViewPresenter editOrderViewPresenter, EventbusData eventbusData) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(editOrderViewPresenter);
        int i4 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$JzjT7LCyKNL1Q4JkYv3B4n5bsx8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$HmpbCm8HmFawsJfiWRC3Lt-USeE, reason: not valid java name */
    public static /* synthetic */ void m359$r8$lambda$HmpbCm8HmFawsJfiWRC3LtUSeE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$D2dzbu5PgzACnRpH1Z0j_f0Wr1I(EditOrderViewPresenter editOrderViewPresenter, Disposable disposable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(editOrderViewPresenter);
        }
        ColorUtilsCompanion(editOrderViewPresenter);
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$CkFKZmSlrZB7sjsM5GWejvxQloY(EditOrderViewPresenter editOrderViewPresenter, Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 1190160113, new Object[]{editOrderViewPresenter, pair}, -1190160109, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$7nF86LDWaKTLaH9Nx2Z5-u_xQCg, reason: not valid java name */
    public static /* synthetic */ Unit m358$r8$lambda$7nF86LDWaKTLaH9Nx2Z5u_xQCg(EditOrderViewPresenter editOrderViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) ColorUtilsCompanion(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), 15136584, new Object[]{editOrderViewPresenter, th}, -15136584, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }
}
