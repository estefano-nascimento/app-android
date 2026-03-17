package br.com.xpinc.acquisition.components.inputvalue.watchers;

import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0005\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000bR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00118\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0012\"\u0004\b\u0005\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionButtonValidationWatcherControl;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "<init>", "()V", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "ColorUtils", "()Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "ColorUtilsCompanion", "FlutterError", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionButtonValidationWatcherControl$InputValueButtonValidationListener;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionButtonValidationWatcherControl$InputValueButtonValidationListener;", "(Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionButtonValidationWatcherControl$InputValueButtonValidationListener;)V", "InputValueButtonValidationListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionButtonValidationWatcherControl implements WatcherHandler {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private InputValueButtonValidationListener ColorUtilsCompanion;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionButtonValidationWatcherControl$InputValueButtonValidationListener;", "", "", "ColorUtilsCompanion", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface InputValueButtonValidationListener {
        void ColorUtilsCompanion();
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normalColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return normalColorUtils;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        long jIsEnabledMessageCompanion = WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return jIsEnabledMessageCompanion;
    }

    private static WatcherHandler.Priority.NORMAL ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return normal;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        InputValueButtonValidationListener inputValueButtonValidationListener = this.ColorUtilsCompanion;
        if (inputValueButtonValidationListener != null) {
            int i4 = ColorUtils + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            inputValueButtonValidationListener.ColorUtilsCompanion();
            int i6 = IsEnabledMessage + 77;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final void ColorUtils(InputValueButtonValidationListener inputValueButtonValidationListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = inputValueButtonValidationListener;
        int i5 = i3 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
