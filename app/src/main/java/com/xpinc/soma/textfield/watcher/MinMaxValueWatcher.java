package com.xpinc.soma.textfield.watcher;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bR\u0016\u0010\u0010\u001a\u00020\u000e8\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u000e8\u0007@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u000e8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\r\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00188\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u0017\u001a\u00020\u000e8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u000f"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/MinMaxValueWatcher;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "<init>", "()V", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "FlutterError", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "IsEnabledMessageCompanion", "", "D", "IsEnabledMessage", "Messages_gKt", "ColorUtilsCompanion", "", "ToggleMessage", "Z", "WakelockPlusApiCompanion", "ArtificialStackFrames", "Lcom/xpinc/soma/textfield/watcher/MinMaxValueWatcher$ErrorListener;", "Lcom/xpinc/soma/textfield/watcher/MinMaxValueWatcher$ErrorListener;", "Ljava/lang/String;", "WakelockPlusApi", "ToggleMessageCompanion", "ErrorListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MinMaxValueWatcher implements WatcherHandler {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    public boolean ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public ErrorListener WakelockPlusApiCompanion;
    public double FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public String WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public double IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public double ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public boolean IsEnabledMessageCompanion;
    public String ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public double ArtificialStackFrames = -1.0d;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public boolean ColorUtils;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/MinMaxValueWatcher$ErrorListener;", "", "", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "FlutterError", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ErrorListener {
        void ColorUtilsCompanion(String p0);

        void FlutterError();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        WatcherHandler.DefaultImpls.IsEnabledMessage();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final long IsEnabledMessageCompanion() {
        return WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        ErrorListener errorListener;
        ErrorListener errorListener2;
        ErrorListener errorListener3;
        Intrinsics.checkNotNullParameter(p0, "");
        double dIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        if (this.ArtificialStackFrames != dIsEnabledMessageCompanion) {
            this.ArtificialStackFrames = dIsEnabledMessageCompanion;
            if (dIsEnabledMessageCompanion == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                ErrorListener errorListener4 = this.WakelockPlusApiCompanion;
                if (errorListener4 != null) {
                    errorListener4.FlutterError();
                    return;
                }
                return;
            }
            if (this.IsEnabledMessageCompanion && dIsEnabledMessageCompanion < this.IsEnabledMessage) {
                String str = this.WakelockPlusApi;
                if (str == null || (errorListener3 = this.WakelockPlusApiCompanion) == null) {
                    return;
                }
                errorListener3.ColorUtilsCompanion(str);
                return;
            }
            if (this.ColorUtils && dIsEnabledMessageCompanion > this.FlutterError) {
                String str2 = this.Messages_gKt;
                if (str2 == null || (errorListener2 = this.WakelockPlusApiCompanion) == null) {
                    return;
                }
                errorListener2.ColorUtilsCompanion(str2);
                return;
            }
            if (this.ToggleMessage) {
                double d = this.FlutterError;
                if (d != dIsEnabledMessageCompanion && d - dIsEnabledMessageCompanion < this.ColorUtilsCompanion) {
                    String str3 = this.ToggleMessageCompanion;
                    if (str3 == null || (errorListener = this.WakelockPlusApiCompanion) == null) {
                        return;
                    }
                    errorListener.ColorUtilsCompanion(str3);
                    return;
                }
            }
            ErrorListener errorListener5 = this.WakelockPlusApiCompanion;
            if (errorListener5 != null) {
                errorListener5.FlutterError();
            }
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* bridge */ /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        return WatcherHandler.Priority.LOW.INSTANCE;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
