package androidx.view;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\t\u0010\u000fJ\u0017\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\rR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R#\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00110\u00168\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\f\u001a\u00020\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\u0018\u001a\u00020\u000e8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\t\u0010\u001cR&\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00150\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\t\u0010\u0019"}, d2 = {"Landroidx/navigation/NavigatorState;", "", "<init>", "()V", "Landroidx/navigation/NavDestination;", "p0", "Landroid/os/Bundle;", "p1", "Landroidx/navigation/NavBackStackEntry;", "IsEnabledMessage", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Landroidx/navigation/NavBackStackEntry;", "", "ColorUtils", "(Landroidx/navigation/NavBackStackEntry;)V", "", "(Landroidx/navigation/NavBackStackEntry;Z)V", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "FlutterError", "Lkotlinx/coroutines/flow/MutableStateFlow;", "IsEnabledMessageCompanion", "", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "ColorUtilsCompanion", "()Lkotlinx/coroutines/flow/StateFlow;", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "Z", "Messages_gKt", "ToggleMessage"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class NavigatorState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableStateFlow<Set<NavBackStackEntry>> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ReentrantLock ColorUtils = new ReentrantLock(true);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final MutableStateFlow<List<NavBackStackEntry>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final StateFlow<List<NavBackStackEntry>> FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final StateFlow<Set<NavBackStackEntry>> ToggleMessage;

    public abstract NavBackStackEntry IsEnabledMessage(NavDestination p0, Bundle p1);

    public NavigatorState() {
        MutableStateFlow<List<NavBackStackEntry>> mutableStateFlowIsEnabledMessage = StateFlowKt.IsEnabledMessage(CollectionsKt.emptyList());
        this.IsEnabledMessageCompanion = mutableStateFlowIsEnabledMessage;
        MutableStateFlow<Set<NavBackStackEntry>> mutableStateFlowIsEnabledMessage2 = StateFlowKt.IsEnabledMessage(SetsKt.emptySet());
        this.IsEnabledMessage = mutableStateFlowIsEnabledMessage2;
        this.FlutterError = FlowKt.IsEnabledMessage((MutableStateFlow) mutableStateFlowIsEnabledMessage);
        this.ToggleMessage = FlowKt.IsEnabledMessage((MutableStateFlow) mutableStateFlowIsEnabledMessage2);
    }

    public void IsEnabledMessage(NavBackStackEntry p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ReentrantLock reentrantLock = this.ColorUtils;
        reentrantLock.lock();
        try {
            MutableStateFlow<List<NavBackStackEntry>> mutableStateFlow = this.IsEnabledMessageCompanion;
            mutableStateFlow.ColorUtilsCompanion(CollectionsKt.plus((Collection<? extends NavBackStackEntry>) mutableStateFlow.ColorUtilsCompanion(), p0));
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void IsEnabledMessage(NavBackStackEntry p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        ReentrantLock reentrantLock = this.ColorUtils;
        reentrantLock.lock();
        try {
            MutableStateFlow<List<NavBackStackEntry>> mutableStateFlow = this.IsEnabledMessageCompanion;
            List<NavBackStackEntry> listColorUtilsCompanion = mutableStateFlow.ColorUtilsCompanion();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listColorUtilsCompanion) {
                if (!(!Intrinsics.areEqual((NavBackStackEntry) obj, p0))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            mutableStateFlow.ColorUtilsCompanion(arrayList);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void ColorUtils(NavBackStackEntry p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        MutableStateFlow<Set<NavBackStackEntry>> mutableStateFlow = this.IsEnabledMessage;
        mutableStateFlow.ColorUtilsCompanion(SetsKt.minus(mutableStateFlow.ColorUtilsCompanion(), p0));
    }

    public final StateFlow<Set<NavBackStackEntry>> IsEnabledMessage() {
        return this.ToggleMessage;
    }

    public final StateFlow<List<NavBackStackEntry>> ColorUtilsCompanion() {
        return this.FlutterError;
    }
}
