package androidx.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0011\u0010\t\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0014\u0010\u000b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0016\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001e"}, d2 = {"Landroidx/activity/FullyDrawnReporter;", "", "Ljava/util/concurrent/Executor;", "p0", "Lkotlin/Function0;", "", "p1", "<init>", "(Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;)V", "ColorUtils", "()V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Ljava/util/concurrent/Executor;", "IsEnabledMessage", "", "()Z", "Ljava/lang/Object;", "", "Ljava/util/List;", "FlutterError", "Lkotlin/jvm/functions/Function0;", "Messages_gKt", "Z", "ToggleMessage", "Ljava/lang/Runnable;", "WakelockPlusApiCompanion", "Ljava/lang/Runnable;", "ToggleMessageCompanion", "", "I", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FullyDrawnReporter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Executor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final List<Function0<Unit>> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Runnable ToggleMessageCompanion;

    public FullyDrawnReporter(Executor executor, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(executor, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.IsEnabledMessage = executor;
        this.ColorUtilsCompanion = function0;
        this.IsEnabledMessageCompanion = new Object();
        this.FlutterError = new ArrayList();
        this.ToggleMessageCompanion = new Runnable() { // from class: androidx.activity.FullyDrawnReporter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FullyDrawnReporter.ColorUtils(this.ColorUtils);
            }
        };
    }

    public final boolean IsEnabledMessage() {
        boolean z;
        synchronized (this.IsEnabledMessageCompanion) {
            z = this.Messages_gKt;
        }
        return z;
    }

    public final void ColorUtils() {
        synchronized (this.IsEnabledMessageCompanion) {
            if (!this.Messages_gKt) {
                this.WakelockPlusApi++;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void ColorUtilsCompanion() {
        int i;
        synchronized (this.IsEnabledMessageCompanion) {
            if (!this.Messages_gKt && (i = this.WakelockPlusApi) > 0) {
                int i2 = i - 1;
                this.WakelockPlusApi = i2;
                if (!this.ToggleMessage && i2 == 0) {
                    this.ToggleMessage = true;
                    this.IsEnabledMessage.execute(this.ToggleMessageCompanion);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void IsEnabledMessageCompanion() {
        synchronized (this.IsEnabledMessageCompanion) {
            this.Messages_gKt = true;
            Iterator<T> it = this.FlutterError.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            this.FlutterError.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public static /* synthetic */ void ColorUtils(FullyDrawnReporter fullyDrawnReporter) {
        Intrinsics.checkNotNullParameter(fullyDrawnReporter, "");
        synchronized (fullyDrawnReporter.IsEnabledMessageCompanion) {
            fullyDrawnReporter.ToggleMessage = false;
            if (fullyDrawnReporter.WakelockPlusApi == 0 && !fullyDrawnReporter.Messages_gKt) {
                fullyDrawnReporter.ColorUtilsCompanion.invoke();
                fullyDrawnReporter.IsEnabledMessageCompanion();
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
