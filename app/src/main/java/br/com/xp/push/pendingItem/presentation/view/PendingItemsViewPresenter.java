package br.com.xp.push.pendingItem.presentation.view;

import android.content.Intent;
import android.os.Bundle;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.notificationcenter.domain.model.CentralVersion;
import br.com.xp.notificationcenter.domain.model.NotInitializedException;
import br.com.xp.notificationcenter.domain.model.XPAnswers;
import br.com.xp.notificationcenter.domain.model.XPAnswersItem;
import br.com.xp.notificationcenter.observer.ApprovalsAnswerObserver;
import br.com.xp.notificationcenter.observer.ApprovalsAnswerResult;
import br.com.xp.push.pendingItem.domain.PendingItemsViewContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import br.com.xp.push.summary.domain.model.PendingItemKt;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.rx2.RxSingleKt$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J1\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00142\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0019J/\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00132\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u0017\u001a\u00020\u000f2\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0015j\b\u0012\u0004\u0012\u00020\u0013`\u001cH\u0016¢\u0006\u0004\b\u0017\u0010\u001dJ\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0012\u0010\u001eJ)\u0010!\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u001f2\b\u0010\u0007\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020 H\u0002¢\u0006\u0004\b\u0017\u0010#J\u000f\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b!\u0010\u0011J+\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00160$2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00130%H\u0016¢\u0006\u0004\b\u0012\u0010&R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010!\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0014\u0010\u001a\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010,R\u0014\u0010/\u001a\u00020\u000b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010-\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u00101R\u001e\u0010)\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u0010\u00102\u0012\u0004\b3\u0010\u0011"}, d2 = {"Lbr/com/xp/push/pendingItem/presentation/view/PendingItemsViewPresenter;", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IPresenter;", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IView;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p1", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "p2", "Lio/reactivex/Scheduler;", "p3", "p4", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p5", "<init>", "(Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IView;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "ColorUtilsCompanion", "()V", "ColorUtils", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "FlutterError", "(Lbr/com/xp/push/summary/domain/model/PendingItem;ZLjava/util/ArrayList;)V", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Z)V", "IsEnabledMessage", "(ZLbr/com/xp/push/summary/domain/model/PendingItem;Ljava/util/ArrayList;)V", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;)V", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(IILandroid/content/Intent;)V", "(ILandroid/content/Intent;)V", "", "", "(Ljava/util/List;Ljava/util/List;)V", "WakelockPlusApi", "Lbr/com/xp/push/pendingItem/domain/PendingItemsViewContract$IView;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xp/notificationcenter/observer/ApprovalsAnswerObserver;", "Lio/reactivex/Scheduler;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApiCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "getCurrentPendingItem$annotations"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PendingItemsViewPresenter implements PendingItemsViewContract.IPresenter {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public PendingItem ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private CompositeDisposable Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ApprovalsAnswerObserver FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PendingItemsViewContract.IView ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i2);
        int i9 = ~i2;
        int i10 = i8 | (~(i9 | i5));
        int i11 = ~(i9 | i6);
        int i12 = i10 | i11;
        int i13 = ~i5;
        int i14 = i11 | (~(i13 | i6));
        int i15 = (~(i2 | i7 | i13)) | (~(i13 | i9 | i6));
        int i16 = i5 + i6 + i + ((-1369571145) * i3) + ((-720088171) * i4);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i5) - 252706816) + ((-260227018) * i6) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i) + (565182464 * i3) + (1611661312 * i4) + ((-409206784) * i17);
        int i19 = ((i5 * (-1931095572)) - 2087550970) + (i6 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i * (-1931095207)) + (i3 * (-789048161)) + (i4 * 356376013) + (i17 * 423362560);
        int i20 = i18 + (i19 * i19 * (-1901854720));
        return i20 != 1 ? i20 != 2 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public PendingItemsViewPresenter(PendingItemsViewContract.IView iView, RemoteConfig remoteConfig, ApprovalsAnswerObserver approvalsAnswerObserver, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iView, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(approvalsAnswerObserver, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iView;
        this.IsEnabledMessageCompanion = remoteConfig;
        this.FlutterError = approvalsAnswerObserver;
        this.IsEnabledMessage = scheduler;
        this.ColorUtils = scheduler2;
        this.WakelockPlusApiCompanion = iReporter;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        this.Messages_gKt = new CompositeDisposable();
        int i2 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        CompositeDisposable compositeDisposable = this.Messages_gKt;
        if (compositeDisposable != null) {
            int i5 = i3 + 123;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            compositeDisposable.dispose();
            if (i6 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void FlutterError(PendingItem p0, boolean p1, ArrayList<Key> p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 != null) {
            p0.setStatus(2);
            IsEnabledMessage(p1, p0, p2);
            int i4 = WakelockPlusApiCompanion + 15;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void FlutterError(PendingItem p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 != null) {
            int i4 = i3 + 23;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                p0.setStatus(2);
                IsEnabledMessage$default(this, p1, p0, null, 4, null);
            } else {
                p0.setStatus(3);
                IsEnabledMessage$default(this, p1, p0, null, 4, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void IsEnabledMessage$default(PendingItemsViewPresenter pendingItemsViewPresenter, boolean z, PendingItem pendingItem, ArrayList arrayList, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 4) != 0) {
            int i3 = WakelockPlusApiCompanion + 33;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            arrayList = null;
        }
        pendingItemsViewPresenter.IsEnabledMessage(z, pendingItem, arrayList);
        int i5 = ToggleMessage + 107;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private void IsEnabledMessage(boolean p0, PendingItem p1, ArrayList<Key> p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(p1);
        Object obj = null;
        if (!(!p0)) {
            int i4 = WakelockPlusApiCompanion + 21;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                this.ColorUtilsCompanion.IsEnabledMessage();
                return;
            } else {
                this.ColorUtilsCompanion.IsEnabledMessage();
                obj.hashCode();
                throw null;
            }
        }
        if (p2 == null) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            return;
        }
        this.ColorUtilsCompanion.ColorUtilsCompanion(p2);
        int i5 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Object next;
        PendingItemsViewPresenter pendingItemsViewPresenter = (PendingItemsViewPresenter) objArr[0];
        ArrayList arrayList = (ArrayList) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(arrayList, "");
            arrayList.iterator();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(arrayList, "");
        Iterator it = arrayList.iterator();
        int i3 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            int i5 = ToggleMessage + 119;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            next = it.next();
            PendingItem pendingItem = (PendingItem) next;
            if (pendingItem.getStatus() != 2 && pendingItem.getStatus() != 3) {
                break;
            }
        }
        PendingItem pendingItem2 = (PendingItem) next;
        if (pendingItem2 == null) {
            pendingItemsViewPresenter.ColorUtilsCompanion.ColorUtils();
            return null;
        }
        pendingItemsViewPresenter.ToggleMessageCompanion = pendingItem2;
        pendingItemsViewPresenter.ColorUtils(pendingItem2);
        return null;
    }

    private void ColorUtils(PendingItem p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getCategory() == 4) {
            this.ColorUtilsCompanion.ColorUtils(p0);
            return;
        }
        if (p0.getCategory() == 5) {
            this.ColorUtilsCompanion.WakelockPlusApiCompanion(p0);
            return;
        }
        String documentType = p0.getContent().getDocumentType();
        int iHashCode = documentType.hashCode();
        if (iHashCode == 110834) {
            if (documentType.equals(PendingItemContent.TYPE_PDF)) {
                this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
                return;
            }
            return;
        }
        if (iHashCode == 3213227) {
            if (!(!documentType.equals(PendingItemContent.TYPE_HTML))) {
                int i4 = ToggleMessage + 21;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                this.ColorUtilsCompanion.IsEnabledMessage(p0);
                return;
            }
            return;
        }
        if (iHashCode == 3271912) {
            int i6 = ToggleMessage + 79;
            WakelockPlusApiCompanion = i6 % 128;
            Object obj = null;
            if (i6 % 2 != 0) {
                documentType.equals(PendingItemContent.TYPE_JSON);
                throw null;
            }
            if (documentType.equals(PendingItemContent.TYPE_JSON)) {
                int i7 = WakelockPlusApiCompanion + 39;
                ToggleMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    this.ColorUtilsCompanion.FlutterError(p0);
                } else {
                    this.ColorUtilsCompanion.FlutterError(p0);
                    obj.hashCode();
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter r1 = (br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter) r1
            r2 = 1
            r2 = r8[r2]
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r3 = 2
            r4 = r8[r3]
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r5 = 3
            r8 = r8[r5]
            android.content.Intent r8 = (android.content.Intent) r8
            int r5 = r3 % r3
            int r5 = br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter.ToggleMessage
            int r6 = r5 + 55
            int r7 = r6 % 128
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter.WakelockPlusApiCompanion = r7
            int r6 = r6 % r3
            if (r6 == 0) goto L2f
            r6 = 29
            int r6 = r6 / r0
            if (r8 == 0) goto L3f
            goto L31
        L2f:
            if (r8 == 0) goto L3f
        L31:
            r0 = 1234(0x4d2, float:1.729E-42)
            if (r2 != r0) goto L3f
            int r5 = r5 + 87
            int r0 = r5 % 128
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter.WakelockPlusApiCompanion = r0
            int r5 = r5 % r3
            r1.FlutterError(r4, r8)
        L3f:
            int r8 = br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter.ToggleMessage
            int r8 = r8 + 97
            int r0 = r8 % 128
            br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter.WakelockPlusApiCompanion = r0
            int r8 = r8 % r3
            r0 = 0
            if (r8 != 0) goto L4c
            return r0
        L4c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private final void FlutterError(int p0, Intent p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0 == -1) {
            Bundle extras = p1.getExtras();
            ArrayList<Key> parcelableArrayList = extras != null ? extras.getParcelableArrayList("returnValue") : null;
            if (parcelableArrayList != null) {
                this.ColorUtilsCompanion.IsEnabledMessage(parcelableArrayList);
            }
        }
        int i3 = ToggleMessage + 53;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CompositeDisposable compositeDisposable = this.Messages_gKt;
        if (compositeDisposable != null) {
            Observable<ApprovalsAnswerResult> observableObserveOn = this.FlutterError.ColorUtilsCompanion().subscribeOn(this.ColorUtils).observeOn(this.IsEnabledMessage);
            final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws NotInitializedException {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 115;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unit$r8$lambda$7lx8SUJ6otFWx5XO1U34PtZIGrs = PendingItemsViewPresenter.$r8$lambda$7lx8SUJ6otFWx5XO1U34PtZIGrs(this.IsEnabledMessage, (ApprovalsAnswerResult) obj);
                    int i7 = ColorUtilsCompanion + 25;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        return unit$r8$lambda$7lx8SUJ6otFWx5XO1U34PtZIGrs;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            Consumer<? super ApprovalsAnswerResult> consumer = new Consumer() { // from class: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter$$ExternalSyntheticLambda3
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 97;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    PendingItemsViewPresenter.$r8$lambda$q3IG50wToKYKdmbu2hku_lh_a68(function1, obj);
                    int i7 = ColorUtils + 83;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                }
            };
            final Function1 function12 = new Function1() { // from class: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter$$ExternalSyntheticLambda4
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 5;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        PendingItemsViewPresenter.$r8$lambda$RPM7wj37eCiku6DGGMF_BpeCDlA(this.ColorUtilsCompanion, (Throwable) obj);
                        throw null;
                    }
                    Unit unit$r8$lambda$RPM7wj37eCiku6DGGMF_BpeCDlA = PendingItemsViewPresenter.$r8$lambda$RPM7wj37eCiku6DGGMF_BpeCDlA(this.ColorUtilsCompanion, (Throwable) obj);
                    int i6 = FlutterError + 75;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    return unit$r8$lambda$RPM7wj37eCiku6DGGMF_BpeCDlA;
                }
            };
            compositeDisposable.ColorUtilsCompanion(observableObserveOn.subscribe(consumer, new Consumer() { // from class: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter$$ExternalSyntheticLambda5
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 27;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    PendingItemsViewPresenter.$r8$lambda$kn52oEGlRqBReNW2nyAirdhO6e0(function12, obj);
                    int i7 = ColorUtilsCompanion + 103;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }));
        }
        int i4 = ToggleMessage + 103;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessage + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(PendingItemsViewPresenter pendingItemsViewPresenter, ApprovalsAnswerResult approvalsAnswerResult) throws NotInitializedException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pendingItemsViewPresenter, "");
        if (approvalsAnswerResult instanceof ApprovalsAnswerResult.Success) {
            int i2 = WakelockPlusApiCompanion + 39;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                PendingItem pendingItem = pendingItemsViewPresenter.ToggleMessageCompanion;
                throw null;
            }
            PendingItem pendingItem2 = pendingItemsViewPresenter.ToggleMessageCompanion;
            if (pendingItem2 != null) {
                pendingItem2.setStatus(2);
                PendingItemsViewContract.IView iView = pendingItemsViewPresenter.ColorUtilsCompanion;
                PendingItem pendingItem3 = pendingItemsViewPresenter.ToggleMessageCompanion;
                Intrinsics.checkNotNull(pendingItem3);
                iView.IsEnabledMessageCompanion(pendingItem3);
                List<String> listColorUtils = ((ApprovalsAnswerResult.Success) approvalsAnswerResult).ColorUtils();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listColorUtils, 10));
                Iterator<T> it = listColorUtils.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Key((String) it.next(), CollectionsKt.emptyList()));
                }
                pendingItemsViewPresenter.ColorUtils(arrayList, pendingItemsViewPresenter.ColorUtilsCompanion.FlutterError());
            }
        } else {
            if (!(approvalsAnswerResult instanceof ApprovalsAnswerResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = WakelockPlusApiCompanion + 51;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            pendingItemsViewPresenter.WakelockPlusApiCompanion.FlutterError(((ApprovalsAnswerResult.Error) approvalsAnswerResult).FlutterError());
            int i5 = ToggleMessage + 67;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 4;
            }
        }
        return Unit.INSTANCE;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 41;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PendingItemsViewPresenter pendingItemsViewPresenter = (PendingItemsViewPresenter) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pendingItemsViewPresenter, "");
        IReporter iReporter = pendingItemsViewPresenter.WakelockPlusApiCompanion;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 43;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void ColorUtils(List<Key> p0, List<PendingItem> p1) throws NotInitializedException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.showLoading();
        NotificationCenter notificationCenter = NotificationCenter.ColorUtils;
        List<XPAnswersItem> listColorUtilsCompanion = PendingItemKt.ColorUtilsCompanion(p1);
        List<Key> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Key) it.next()).getId());
            int i2 = WakelockPlusApiCompanion + 103;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        XPAnswers xPAnswers = new XPAnswers(listColorUtilsCompanion, arrayList);
        CentralVersion.Companion companion = CentralVersion.INSTANCE;
        RemoteConfig remoteConfig = this.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
        Object objFromJson = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i4 = ToggleMessage + 113;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                remoteConfig.IsEnabledMessageCompanion().getBoolean("notification_center_apim_version");
                int i5 = 73 / 0;
            } else {
                remoteConfig.IsEnabledMessageCompanion().getBoolean("notification_center_apim_version");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("notification_center_apim_version");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i6 = ToggleMessage + 91;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            remoteConfig.IsEnabledMessageCompanion().getDouble("notification_center_apim_version");
            int i8 = WakelockPlusApiCompanion + 21;
            ToggleMessage = i8 % 128;
            int i9 = i8 % 2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            remoteConfig.IsEnabledMessageCompanion().getString("notification_center_apim_version");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("notification_center_apim_version");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Integer.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Integer num = (Integer) objFromJson;
        NotificationCenter.IsEnabledMessageCompanion(xPAnswers, CentralVersion.Companion.IsEnabledMessageCompanion(num != null ? num.intValue() : 2), (Function1<? super Integer, Unit>) new Function1() { // from class: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessageCompanion + 71;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
                Unit unit$r8$lambda$KX8LjbogyiDljUBnmkLi170rn1U = PendingItemsViewPresenter.$r8$lambda$KX8LjbogyiDljUBnmkLi170rn1U(this.IsEnabledMessage, ((Integer) obj).intValue());
                int i13 = IsEnabledMessageCompanion + 77;
                ColorUtils = i13 % 128;
                int i14 = i13 % 2;
                return unit$r8$lambda$KX8LjbogyiDljUBnmkLi170rn1U;
            }
        }, (Function1<? super Exception, Unit>) new Function1() { // from class: br.com.xp.push.pendingItem.presentation.view.PendingItemsViewPresenter$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessage + 45;
                ColorUtils = i11 % 128;
                if (i11 % 2 == 0) {
                    PendingItemsViewPresenter.m375$r8$lambda$hJEZZa2ehhI6x0JNWWWeR6epg(this.FlutterError, (Exception) obj);
                    throw null;
                }
                Unit unitM375$r8$lambda$hJEZZa2ehhI6x0JNWWWeR6epg = PendingItemsViewPresenter.m375$r8$lambda$hJEZZa2ehhI6x0JNWWWeR6epg(this.FlutterError, (Exception) obj);
                int i12 = IsEnabledMessage + 27;
                ColorUtils = i12 % 128;
                int i13 = i12 % 2;
                return unitM375$r8$lambda$hJEZZa2ehhI6x0JNWWWeR6epg;
            }
        });
    }

    private static final Unit ColorUtilsCompanion(PendingItemsViewPresenter pendingItemsViewPresenter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pendingItemsViewPresenter, "");
            pendingItemsViewPresenter.ColorUtilsCompanion.hideLoadingNow();
            pendingItemsViewPresenter.ColorUtilsCompanion.IsEnabledMessageCompanion();
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(pendingItemsViewPresenter, "");
        pendingItemsViewPresenter.ColorUtilsCompanion.hideLoadingNow();
        pendingItemsViewPresenter.ColorUtilsCompanion.IsEnabledMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        int i3 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(PendingItemsViewPresenter pendingItemsViewPresenter, Exception exc) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pendingItemsViewPresenter, "");
            Intrinsics.checkNotNullParameter(exc, "");
            pendingItemsViewPresenter.ColorUtilsCompanion.hideLoadingNow();
            pendingItemsViewPresenter.ColorUtilsCompanion.IsEnabledMessage(exc.getMessage());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(pendingItemsViewPresenter, "");
        Intrinsics.checkNotNullParameter(exc, "");
        pendingItemsViewPresenter.ColorUtilsCompanion.hideLoadingNow();
        pendingItemsViewPresenter.ColorUtilsCompanion.IsEnabledMessage(exc.getMessage());
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void FlutterError(ArrayList<PendingItem> p0) {
        ColorUtils(new Object[]{this, p0}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -77299799, 77299801);
    }

    @Override // br.com.xp.push.pendingItem.domain.PendingItemsViewContract.IPresenter
    public final void IsEnabledMessageCompanion(int p0, int p1, Intent p2) {
        ColorUtils(new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1), p2}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), 1741924292, -1741924291);
    }

    private static final Unit IsEnabledMessage(PendingItemsViewPresenter pendingItemsViewPresenter, Throwable th) {
        return (Unit) ColorUtils(new Object[]{pendingItemsViewPresenter, th}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1036128254, 1036128254);
    }

    public static /* synthetic */ void getCurrentPendingItem$annotations() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void $r8$lambda$q3IG50wToKYKdmbu2hku_lh_a68(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$kn52oEGlRqBReNW2nyAirdhO6e0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$hJEZZa2e-hhI6x0J-NWWWeR6epg, reason: not valid java name */
    public static /* synthetic */ Unit m375$r8$lambda$hJEZZa2ehhI6x0JNWWWeR6epg(PendingItemsViewPresenter pendingItemsViewPresenter, Exception exc) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pendingItemsViewPresenter, exc);
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$RPM7wj37eCiku6DGGMF_BpeCDlA(PendingItemsViewPresenter pendingItemsViewPresenter, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtils(new Object[]{pendingItemsViewPresenter, th}, RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), RxSingleKt$$ExternalSyntheticLambda0.IsEnabledMessage(), -1036128254, 1036128254);
        int i3 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 19 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$KX8LjbogyiDljUBnmkLi170rn1U(PendingItemsViewPresenter pendingItemsViewPresenter, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(pendingItemsViewPresenter);
        int i5 = ToggleMessage + 47;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$7lx8SUJ6otFWx5XO1U34PtZIGrs(PendingItemsViewPresenter pendingItemsViewPresenter, ApprovalsAnswerResult approvalsAnswerResult) throws NotInitializedException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(pendingItemsViewPresenter, approvalsAnswerResult);
        int i4 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }
}
