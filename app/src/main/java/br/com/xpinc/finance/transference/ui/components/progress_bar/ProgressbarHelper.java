package br.com.xpinc.finance.transference.ui.components.progress_bar;

import androidx.view.NavController;
import androidx.view.NavDestination;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.toolbar.SomaProgressBar;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lbr/com/xpinc/finance/transference/ui/components/progress_bar/ProgressbarHelper;", "", "somaProgressBar", "Lcom/xpinc/soma/toolbar/SomaProgressBar;", "navController", "Landroidx/navigation/NavController;", "<init>", "(Lcom/xpinc/soma/toolbar/SomaProgressBar;Landroidx/navigation/NavController;)V", "currentStep", "", "previousStep", "bindProgress", "", "navListener", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "step", "(Landroidx/navigation/NavController$OnDestinationChangedListener;Ljava/lang/Integer;)V", "removeProgress", "hide", "show", "setupProgress", FirebaseAnalytics.Param.DESTINATION, "Landroidx/navigation/NavDestination;", "ui-components_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProgressbarHelper {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private int ColorUtils;
    private final NavController ColorUtilsCompanion;
    private final SomaProgressBar FlutterError;
    private int IsEnabledMessage;

    public ProgressbarHelper(SomaProgressBar somaProgressBar, NavController navController) {
        Intrinsics.checkNotNullParameter(somaProgressBar, "");
        Intrinsics.checkNotNullParameter(navController, "");
        this.FlutterError = somaProgressBar;
        this.ColorUtilsCompanion = navController;
        somaProgressBar.setMax(CollectionsKt.count(navController.ToggleMessage()) + 1);
    }

    public static /* synthetic */ void FlutterError(ProgressbarHelper progressbarHelper, NavController.OnDestinationChangedListener onDestinationChangedListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        progressbarHelper.ColorUtilsCompanion(onDestinationChangedListener, null);
        if (i3 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void ColorUtilsCompanion(NavController.OnDestinationChangedListener onDestinationChangedListener, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
            this.FlutterError.setStep(this.IsEnabledMessage);
            this.ColorUtilsCompanion.ColorUtilsCompanion(onDestinationChangedListener);
        } else {
            Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
            this.FlutterError.setStep(this.IsEnabledMessage);
            this.ColorUtilsCompanion.ColorUtilsCompanion(onDestinationChangedListener);
            int i3 = 0 / 0;
        }
    }

    public final void FlutterError(NavController.OnDestinationChangedListener onDestinationChangedListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
            this.IsEnabledMessage = this.FlutterError.getProgress();
            NavController navController = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
            navController.ArtificialStackFrames.remove(onDestinationChangedListener);
            int i3 = 72 / 0;
        } else {
            Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
            this.IsEnabledMessage = this.FlutterError.getProgress();
            NavController navController2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
            navController2.ArtificialStackFrames.remove(onDestinationChangedListener);
        }
        int i4 = WakelockPlusApiCompanion + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.setVisibility(8);
        int i4 = IsEnabledMessageCompanion + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        (i2 % 2 != 0 ? this.FlutterError : this.FlutterError).setVisibility(0);
    }

    public final void ColorUtils(NavDestination navDestination) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(navDestination, "");
            int i3 = navDestination.Messages_gKt;
            throw null;
        }
        Intrinsics.checkNotNullParameter(navDestination, "");
        if (navDestination.Messages_gKt > this.ColorUtils) {
            SomaProgressBar somaProgressBar = this.FlutterError;
            somaProgressBar.FlutterError(somaProgressBar.getProgress() + 10);
        } else {
            this.FlutterError.FlutterError(r1.getProgress() - 10);
        }
        this.ColorUtils = navDestination.Messages_gKt;
        int i4 = WakelockPlusApiCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
