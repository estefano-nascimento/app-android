package br.com.xpinc.acquisition.components.inputvalue.watchers;

import br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionQuantityRoundType;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u000f\u001a\u00020\u00118\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\b\u0010\u0015R\"\u0010\u001a\u001a\u00020\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u000b\u0010\u0019"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler;", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionQuantityValuesListener;", "FlutterError", "Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionQuantityValuesListener;", "()Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionQuantityValuesListener;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/inputvalue/AcquisitionQuantityValuesListener;)V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "ToggleMessage", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;)V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "Messages_gKt", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionQuantityRoundType;)V", "", "D", "()D", "(D)V", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AcquisitionCustomWatcherControl implements WatcherHandler {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private AcquisitionQuantityRoundType IsEnabledMessage = AcquisitionQuantityRoundType.FLOOR;
    private AcquisitionInputValueRulesVO ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AcquisitionQuantityValuesListener ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private double IsEnabledMessageCompanion;

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.DefaultImpls.IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
        }
        WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
        throw null;
    }

    public final void IsEnabledMessage(AcquisitionInputValueRulesVO acquisitionInputValueRulesVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = acquisitionInputValueRulesVO;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(AcquisitionQuantityRoundType acquisitionQuantityRoundType) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionQuantityRoundType, "");
        this.IsEnabledMessage = acquisitionQuantityRoundType;
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void ColorUtils(AcquisitionQuantityValuesListener acquisitionQuantityValuesListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = acquisitionQuantityValuesListener;
        int i5 = i2 + 33;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
    }

    public final void ColorUtilsCompanion(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = d;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionInputValueRulesVO ToggleMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVO = this.ColorUtilsCompanion;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionInputValueRulesVO;
    }

    public final AcquisitionQuantityRoundType Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }

    public final AcquisitionQuantityValuesListener FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionQuantityValuesListener acquisitionQuantityValuesListener = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return acquisitionQuantityValuesListener;
    }

    public final double ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.IsEnabledMessageCompanion;
        int i5 = i3 + 55;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }
}
