package com.xpinc.soma.textfield.watcher;

import android.content.res.Resources;
import android.graphics.Paint;
import android.util.SparseArray;
import android.util.TypedValue;
import android.widget.EditText;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00128\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\u00128\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0014\u0010\f\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0010\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/ResizableWatcher;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "", "FlutterError", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "IsEnabledMessageCompanion", "Landroid/widget/EditText;", "IsEnabledMessage", "(Ljava/lang/String;Landroid/widget/EditText;)V", "", CoreConstants.Wrapper.Type.FLUTTER, "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "Landroid/util/SparseArray;", "ColorUtilsCompanion", "Landroid/util/SparseArray;", "", "I", "ToggleMessage", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ResizableWatcher implements WatcherHandler {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int IsEnabledMessage;
    public final SparseArray<Float> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Paint ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float FlutterError;
    public float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private float WakelockPlusApiCompanion;

    public ResizableWatcher(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = new Paint();
        this.ColorUtilsCompanion = new SparseArray<>();
        this.WakelockPlusApiCompanion = TypedValue.applyDimension(2, 1.0f, resources.getDisplayMetrics());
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
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(String.valueOf(p0.getText()), p0);
    }

    public final void IsEnabledMessage(String p0, EditText p1) {
        float fFloatValue;
        if (this.IsEnabledMessage > 0) {
            Float f = this.ColorUtilsCompanion.get(p0.length());
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                float f2 = this.IsEnabledMessageCompanion;
                boolean z = false;
                while (!z) {
                    this.ColorUtils.setTextSize(f2);
                    if (this.ColorUtils.measureText(p0) < this.IsEnabledMessage || f2 <= this.FlutterError) {
                        z = true;
                    } else {
                        f2 -= this.WakelockPlusApiCompanion;
                    }
                }
                this.ColorUtilsCompanion.put(p0.length(), Float.valueOf(f2));
                fFloatValue = f2;
            }
            p1.setTextSize(0, fFloatValue);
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
