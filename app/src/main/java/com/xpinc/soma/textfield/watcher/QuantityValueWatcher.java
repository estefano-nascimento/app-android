package com.xpinc.soma.textfield.watcher;

import android.content.res.Resources;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.utils.DoubleExtentionKt;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0002,+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0007\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00158\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\r8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0011\u001a\u00020\u001a8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u001a8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001e8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0016\u0010$\u001a\u00020\u001a8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0016\u0010(\u001a\u00020&8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b#\u0010'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010)"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/QuantityValueWatcher;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "IsEnabledMessageCompanion", "()J", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "", "FlutterError", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "ColorUtilsCompanion", "()V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/content/res/Resources;", "", "IsEnabledMessage", "I", "WakelockPlusApiCompanioncodec2", "Ljava/lang/String;", "", "Messages_gKt", "D", "ToggleMessage", "Lcom/xpinc/soma/textfield/watcher/QuantityValueWatcher$ValuesListener;", "Lcom/xpinc/soma/textfield/watcher/QuantityValueWatcher$ValuesListener;", "Lcom/xpinc/soma/textfield/watcher/RoundType;", "WakelockPlusApi", "Lcom/xpinc/soma/textfield/watcher/RoundType;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Ljava/lang/Double;", "", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda1", "J", "WakelockPlusApiCodec", "Companion", "ValuesListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuantityValueWatcher implements WatcherHandler {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public double ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Double ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public ValuesListener Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public long WakelockPlusApiCodec;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public double ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public double ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public double WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public RoundType WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Resources FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    public String IsEnabledMessage;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&¢\u0006\u0004\b\u0003\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/xpinc/soma/textfield/watcher/QuantityValueWatcher$ValuesListener;", "", "", "IsEnabledMessageCompanion", "()V", "", "p0", "p1", "(D)V", "", "FlutterError", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ValuesListener {
        void FlutterError(String p0);

        void IsEnabledMessageCompanion();

        void IsEnabledMessageCompanion(double d);
    }

    public QuantityValueWatcher(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = resources;
        this.WakelockPlusApiCompanion = RoundType.FlutterError;
        this.WakelockPlusApiCodec = 1200L;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        Pair pair;
        double d;
        ValuesListener valuesListener;
        String str;
        ValuesListener valuesListener2;
        Intrinsics.checkNotNullParameter(p0, "");
        double dIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
        Double d2 = this.ToggleMessage;
        boolean z = false;
        if (dIsEnabledMessageCompanion == this.ToggleMessageCompanion && d2 != null) {
            this.WakelockPlusApi = d2.doubleValue();
            d = this.ToggleMessageCompanion;
        } else {
            double dColorUtils = DoubleExtentionKt.ColorUtils(dIsEnabledMessageCompanion, this.ColorUtilsCompanion);
            int i = WhenMappings.$EnumSwitchMapping$0[this.WakelockPlusApiCompanion.ordinal()];
            if (i == 1) {
                pair = new Pair(Double.valueOf(dColorUtils), Boolean.FALSE);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                Pair<Boolean, Double> pairColorUtilsCompanion = DoubleExtentionKt.ColorUtilsCompanion(dColorUtils, this.ColorUtils);
                boolean zBooleanValue = pairColorUtilsCompanion.component1().booleanValue();
                double dDoubleValue = pairColorUtilsCompanion.component2().doubleValue();
                if (!zBooleanValue && (valuesListener = this.Messages_gKt) != null) {
                    String string = this.FlutterError.getString(this.IsEnabledMessageCompanion, Integer.valueOf((int) this.ColorUtils));
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    valuesListener.FlutterError(string);
                }
                pair = new Pair(Double.valueOf(dDoubleValue), Boolean.valueOf(!zBooleanValue));
            }
            double dDoubleValue2 = ((Number) pair.component1()).doubleValue();
            boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
            if (DoubleExtentionKt.IsEnabledMessageCompanion(this.ColorUtils)) {
                dDoubleValue2 = Math.floor(dDoubleValue2);
            }
            this.WakelockPlusApi = dDoubleValue2;
            double dIsEnabledMessage = DoubleExtentionKt.IsEnabledMessage(dDoubleValue2 * this.ColorUtilsCompanion, 2, RoundingMode.HALF_UP);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 && dIsEnabledMessage > this.ToggleMessageCompanion) {
                while (dIsEnabledMessage > this.ToggleMessageCompanion) {
                    double d3 = this.WakelockPlusApi;
                    if (d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        break;
                    }
                    double d4 = d3 - this.ColorUtils;
                    this.WakelockPlusApi = d4;
                    dIsEnabledMessage = DoubleExtentionKt.IsEnabledMessage(d4 * this.ColorUtilsCompanion, 2, RoundingMode.HALF_UP);
                }
            }
            if (!zBooleanValue2 && dIsEnabledMessage != dIsEnabledMessageCompanion) {
                z = true;
            }
            d = dIsEnabledMessage;
        }
        ValuesListener valuesListener3 = this.Messages_gKt;
        if (valuesListener3 != null) {
            valuesListener3.IsEnabledMessageCompanion(d);
        }
        if (!z || (str = this.IsEnabledMessage) == null || (valuesListener2 = this.Messages_gKt) == null) {
            return;
        }
        valuesListener2.FlutterError(str);
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        ValuesListener valuesListener = this.Messages_gKt;
        if (valuesListener != null) {
            valuesListener.IsEnabledMessageCompanion();
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* bridge */ /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        return WatcherHandler.Priority.NORMAL.INSTANCE;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RoundType.values().length];
            try {
                iArr[RoundType.FlutterError.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoundType.IsEnabledMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
