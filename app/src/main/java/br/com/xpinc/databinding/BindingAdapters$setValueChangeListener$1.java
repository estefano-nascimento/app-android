package br.com.xpinc.databinding;

import com.xpinc.soma.inputtransaction.SomaInputTransaction;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/databinding/BindingAdapters$setValueChangeListener$1;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "FlutterError", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;", "IsEnabledMessage", "()Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$setValueChangeListener$1 implements WatcherHandler {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ SomaInputTransaction ColorUtils;
    final /* synthetic */ Function2<Double, Boolean, Unit> ColorUtilsCompanion;

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        WatcherHandler.DefaultImpls.IsEnabledMessage();
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        long jIsEnabledMessageCompanion = WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
        int i4 = FlutterError + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return jIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(com.xpinc.soma.textfield.SomaCurrencyEditText r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.functions.Function2<java.lang.Double, java.lang.Boolean, kotlin.Unit> r1 = r6.ColorUtilsCompanion
            com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r7 = r7.ColorUtilsCompanion
            if (r7 == 0) goto L26
            com.xpinc.soma.textfield.SomaCurrencyEditText r2 = r7.ColorUtilsCompanion
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            double r2 = r7.ColorUtils(r2)
            int r7 = br.com.xpinc.databinding.BindingAdapters$setValueChangeListener$1.IsEnabledMessage
            int r7 = r7 + 59
            int r4 = r7 % 128
            br.com.xpinc.databinding.BindingAdapters$setValueChangeListener$1.FlutterError = r4
            int r7 = r7 % r0
            goto L28
        L26:
            r2 = 0
        L28:
            java.lang.Double r7 = java.lang.Double.valueOf(r2)
            com.xpinc.soma.inputtransaction.SomaInputTransaction r2 = r6.ColorUtils
            java.lang.String r3 = r2.messageError
            if (r3 == 0) goto L4e
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 <= 0) goto L4e
            int r3 = br.com.xpinc.databinding.BindingAdapters$setValueChangeListener$1.FlutterError
            r4 = 1
            int r3 = r3 + r4
            int r5 = r3 % 128
            br.com.xpinc.databinding.BindingAdapters$setValueChangeListener$1.IsEnabledMessage = r5
            int r3 = r3 % r0
            com.xpinc.soma.inputtransaction.databinding.ValueEditTextBinding r0 = r2.IsEnabledMessageCompanion
            androidx.appcompat.widget.AppCompatTextView r0 = r0.IsEnabledMessage
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L4e
            goto L4f
        L4e:
            r4 = 0
        L4f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r1.invoke(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.databinding.BindingAdapters$setValueChangeListener$1.FlutterError(com.xpinc.soma.textfield.SomaCurrencyEditText):void");
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final WatcherHandler.Priority IsEnabledMessage() {
        int i = 2 % 2;
        WatcherHandler.Priority priority = new WatcherHandler.Priority(1);
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return priority;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
