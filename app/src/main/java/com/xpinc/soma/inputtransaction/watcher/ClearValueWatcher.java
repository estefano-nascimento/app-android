package com.xpinc.soma.inputtransaction.watcher;

import android.view.View;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.inputtransaction.SomaInputTransaction;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.utils.DoubleExtentionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012"}, d2 = {"Lcom/xpinc/soma/inputtransaction/watcher/ClearValueWatcher;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "Landroid/view/View;", "p0", "Lcom/xpinc/soma/inputtransaction/SomaInputTransaction;", "p1", "<init>", "(Landroid/view/View;Lcom/xpinc/soma/inputtransaction/SomaInputTransaction;)V", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "", "FlutterError", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroid/view/View;", "Lcom/xpinc/soma/inputtransaction/SomaInputTransaction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClearValueWatcher implements WatcherHandler {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final View IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SomaInputTransaction ColorUtilsCompanion;

    public ClearValueWatcher(View view, SomaInputTransaction somaInputTransaction) {
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(somaInputTransaction, "");
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = somaInputTransaction;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        WatcherHandler.DefaultImpls.IsEnabledMessage();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        return WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (Intrinsics.areEqual(String.valueOf(p1.getText()), p0)) {
            return;
        }
        SomaInputTransaction somaInputTransaction = this.ColorUtilsCompanion;
        somaInputTransaction.WakelockPlusApi.removeCallbacks(somaInputTransaction.ToggleMessage);
        somaInputTransaction.IsEnabledMessageCompanion.IsEnabledMessage.setText("");
        somaInputTransaction.IsEnabledMessageCompanion.IsEnabledMessage.setVisibility(4);
        somaInputTransaction.ColorUtilsCompanion();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        NumberFormatterWatcher numberFormatterWatcher = p0.ColorUtilsCompanion;
        if (DoubleExtentionKt.FlutterError(Double.valueOf(numberFormatterWatcher != null ? numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText())) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ViewExtentionKt.FlutterError(this.IsEnabledMessageCompanion);
        } else {
            ViewExtentionKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* bridge */ /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        return WatcherHandler.Priority.HIGH.INSTANCE;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
