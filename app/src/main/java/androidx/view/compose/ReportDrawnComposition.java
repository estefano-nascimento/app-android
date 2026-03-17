package androidx.view.compose;

import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.view.FullyDrawnReporter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015"}, d2 = {"Landroidx/activity/compose/ReportDrawnComposition;", "Lkotlin/Function0;", "", "Landroidx/activity/FullyDrawnReporter;", "p0", "", "p1", "<init>", "(Landroidx/activity/FullyDrawnReporter;Lkotlin/jvm/functions/Function0;)V", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function0;)V", "ColorUtilsCompanion", "()V", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "Landroidx/activity/FullyDrawnReporter;", "FlutterError", "IsEnabledMessage", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ReportDrawnComposition implements Function0<Unit> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FullyDrawnReporter FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SnapshotStateObserver IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Boolean> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<Function0<Boolean>, Unit> ColorUtilsCompanion;

    public ReportDrawnComposition(FullyDrawnReporter fullyDrawnReporter, Function0<Boolean> function0) {
        boolean z;
        this.FlutterError = fullyDrawnReporter;
        this.ColorUtils = function0;
        SnapshotStateObserver snapshotStateObserver = new SnapshotStateObserver(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.activity.compose.ReportDrawnComposition$snapshotStateObserver$1
            public final void ColorUtilsCompanion(Function0<Unit> function02) {
                function02.invoke();
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Function0<? extends Unit> function02) {
                ColorUtilsCompanion(function02);
                return Unit.INSTANCE;
            }
        });
        Snapshot.Companion companion = Snapshot.INSTANCE;
        snapshotStateObserver.IsEnabledMessage = Snapshot.Companion.ColorUtils(snapshotStateObserver.IsEnabledMessageCompanion);
        this.IsEnabledMessageCompanion = snapshotStateObserver;
        this.ColorUtilsCompanion = new ReportDrawnComposition$checkReporter$1(this);
        ReportDrawnComposition reportDrawnComposition = this;
        Intrinsics.checkNotNullParameter(reportDrawnComposition, "");
        synchronized (fullyDrawnReporter.IsEnabledMessageCompanion) {
            if (fullyDrawnReporter.Messages_gKt) {
                z = true;
            } else {
                fullyDrawnReporter.FlutterError.add(reportDrawnComposition);
                z = false;
            }
        }
        if (z) {
            reportDrawnComposition.invoke();
        }
        if (fullyDrawnReporter.IsEnabledMessage()) {
            return;
        }
        fullyDrawnReporter.ColorUtils();
        IsEnabledMessageCompanion(function0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        ObserverHandle observerHandle = this.IsEnabledMessageCompanion.IsEnabledMessage;
        if (observerHandle != null) {
            observerHandle.IsEnabledMessageCompanion();
        }
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion() {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ColorUtils);
        if (!this.FlutterError.IsEnabledMessage()) {
            this.FlutterError.ColorUtilsCompanion();
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        ObserverHandle observerHandle = this.IsEnabledMessageCompanion.IsEnabledMessage;
        if (observerHandle != null) {
            observerHandle.IsEnabledMessageCompanion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(final Function0<Boolean> p0) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0, this.ColorUtilsCompanion, new Function0<Unit>() { // from class: androidx.activity.compose.ReportDrawnComposition$observeReporter$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtilsCompanion();
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion() {
                booleanRef.element = p0.invoke().booleanValue();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        if (booleanRef.element) {
            ColorUtilsCompanion();
        }
    }
}
