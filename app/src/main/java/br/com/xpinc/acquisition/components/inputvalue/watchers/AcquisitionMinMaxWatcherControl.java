package br.com.xpinc.acquisition.components.inputvalue.watchers;

import br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator;
import br.com.xpinc.acquisition.components.adapter.ValueStateMessage;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import com.google.android.gms.measurement.internal.zzga;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0005\u0010\u000bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00118\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0012\"\u0004\b\u0010\u0010\u0013R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00148\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\"\u0004\b\u0010\u0010\u0017R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00188\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0019\"\u0004\b\u0015\u0010\u001aR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u001b8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\u001c\"\u0004\b\u0010\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionMinMaxWatcherControl;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "<init>", "()V", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "FlutterError", "()Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionMinMaxWatcherControl$MinMaxListener;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionMinMaxWatcherControl$MinMaxListener;", "(Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionMinMaxWatcherControl$MinMaxListener;)V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;)V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;)V", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "(Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;)V", "MinMaxListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionMinMaxWatcherControl implements WatcherHandler {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AcquisitionInputFeedbackVO IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private MinMaxListener FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private AcquisitionInputValueRulesVO IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private AcquisitionInputValueValidator ColorUtils;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionMinMaxWatcherControl$MinMaxListener;", "", "", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "", "IsEnabledMessage", "(D)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface MinMaxListener {
        void ColorUtilsCompanion(String p0);

        void IsEnabledMessage(double p0);
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i5);
        int i9 = ~(i4 | i5);
        int i10 = ~i4;
        int i11 = ~i5;
        int i12 = i8 | i9 | (~(i10 | i11 | i2));
        int i13 = i8 | (~(i7 | i4)) | i9;
        int i14 = (~(i5 | i2)) | (~(i10 | i5)) | (~(i7 | i11 | i4));
        int i15 = i2 + i4 + i6 + (1880080305 * i3) + (458392769 * i);
        int i16 = i15 * i15;
        int i17 = ((766573918 * i2) - Integer.MIN_VALUE) + (1582236324 * i4) + (i12 * (-407831203)) + (815662406 * i13) + ((-407831203) * i14) + (1174405120 * i6) + (1711276032 * i3) + ((-973078528) * i) + (68288512 * i16);
        int i18 = ((i2 * 319678698) - 2002258816) + (i4 * 319678284) + (i12 * 207) + (i13 * (-414)) + (i14 * 207) + (i6 * 319678491) + (i3 * (-161570901)) + (i * (-1160779685)) + (i16 * (-1109000192));
        return i17 + ((i18 * i18) * (-1432485888)) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normalFlutterError = FlutterError();
        int i4 = FlutterError + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 88 / 0;
        }
        return normalFlutterError;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long jIsEnabledMessageCompanion = WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 21;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
        return jIsEnabledMessageCompanion;
    }

    private static WatcherHandler.Priority.NORMAL FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
        int i4 = FlutterError + 57;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return normal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionInputValueValidator acquisitionInputValueValidator = this.ColorUtils;
        if (acquisitionInputValueValidator != null) {
            AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = this.IsEnabledMessageCompanion;
            AcquisitionInputFeedbackVO acquisitionInputFeedbackVO = this.IsEnabledMessage;
            NumberFormatterWatcher numberFormatterWatcher = p0.ColorUtilsCompanion;
            double dColorUtils = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            ValueStateMessage valueStateMessageFlutterError = acquisitionInputValueValidator.FlutterError(acquisitionInputValueRulesVO, acquisitionInputFeedbackVO, numberFormatterWatcher != null ? numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText())) : 0.0d);
            if (valueStateMessageFlutterError.ColorUtilsCompanion()) {
                MinMaxListener minMaxListener = this.FlutterError;
                if (minMaxListener != null) {
                    minMaxListener.ColorUtilsCompanion(valueStateMessageFlutterError.IsEnabledMessage());
                    int i4 = FlutterError + 53;
                    ToggleMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return;
                }
                return;
            }
            if (valueStateMessageFlutterError.IsEnabledMessage().length() > 0) {
                MinMaxListener minMaxListener2 = this.FlutterError;
                if (minMaxListener2 != null) {
                    NumberFormatterWatcher numberFormatterWatcher2 = p0.ColorUtilsCompanion;
                    if (numberFormatterWatcher2 != null) {
                        dColorUtils = numberFormatterWatcher2.ColorUtils(String.valueOf(numberFormatterWatcher2.ColorUtilsCompanion.getText()));
                    }
                    minMaxListener2.IsEnabledMessage(dColorUtils);
                    int i6 = ToggleMessageCompanion + 71;
                    FlutterError = i6 % 128;
                    if (i6 % 2 != 0) {
                        int i7 = 69 / 0;
                        return;
                    }
                    return;
                }
                return;
            }
            MinMaxListener minMaxListener3 = this.FlutterError;
            if (minMaxListener3 != null) {
                NumberFormatterWatcher numberFormatterWatcher3 = p0.ColorUtilsCompanion;
                if (numberFormatterWatcher3 != null) {
                    int i8 = ToggleMessageCompanion + 57;
                    FlutterError = i8 % 128;
                    if (i8 % 2 != 0) {
                        numberFormatterWatcher3.ColorUtils(String.valueOf(numberFormatterWatcher3.ColorUtilsCompanion.getText()));
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    dColorUtils = numberFormatterWatcher3.ColorUtils(String.valueOf(numberFormatterWatcher3.ColorUtilsCompanion.getText()));
                }
                minMaxListener3.IsEnabledMessage(dColorUtils);
            }
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AcquisitionMinMaxWatcherControl acquisitionMinMaxWatcherControl = (AcquisitionMinMaxWatcherControl) objArr[0];
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = (AcquisitionInputValueRulesVO) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        acquisitionMinMaxWatcherControl.IsEnabledMessageCompanion = acquisitionInputValueRulesVO;
        if (i3 != 0) {
            return null;
        }
        int i4 = 33 / 0;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 54 / 0;
        }
        return null;
    }

    public final void ColorUtilsCompanion(AcquisitionInputValueRulesVO acquisitionInputValueRulesVO) {
        int iColorUtils = zzga.ColorUtils();
        int iColorUtils2 = zzga.ColorUtils();
        ColorUtilsCompanion(zzga.ColorUtils(), -1097986087, zzga.ColorUtils(), 1097986088, iColorUtils, new Object[]{this, acquisitionInputValueRulesVO}, iColorUtils2);
    }

    public final void ColorUtilsCompanion(MinMaxListener minMaxListener) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.FlutterError = minMaxListener;
        int i5 = i3 + 13;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
    }

    public final void ColorUtilsCompanion(AcquisitionInputValueValidator acquisitionInputValueValidator) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils = acquisitionInputValueValidator;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(AcquisitionInputFeedbackVO acquisitionInputFeedbackVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = acquisitionInputFeedbackVO;
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        int iColorUtils = zzga.ColorUtils();
        int iColorUtils2 = zzga.ColorUtils();
        ColorUtilsCompanion(zzga.ColorUtils(), -28879486, zzga.ColorUtils(), 28879486, iColorUtils, new Object[]{this}, iColorUtils2);
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 121;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ToggleMessageCompanion + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
