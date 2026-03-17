package androidx.compose.ui.platform;

import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.RenderEffect;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\r\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0014\u001a\u00020\u00038\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00038\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0016\u0010\u0018\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0011\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011R\u0011\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u0016\u0010\u001e\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u0016\u0010\u001f\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u000eR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0011\u0010$\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b#\u0010\u0011R\u0016\u0010%\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b%\u0010\u000eR\u0016\u0010&\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\"\u0010\u000eR\u0016\u0010'\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u0016\u0010(\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b$\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u0016\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b'\u0010\u0011R\u0011\u0010*\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b)\u0010\u0011R\u0016\u0010#\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b(\u0010\u000eR\u0016\u0010+\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b&\u0010\u000eR\u0011\u0010\u001c\u001a\u00020,8\u0006¢\u0006\u0006\n\u0004\b*\u0010-R\u0011\u0010)\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b+\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/DeviceRenderNodeData;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "ColorUtils", "I", "ICustomTabsCallbackDefault", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Z", "WakelockPlusApi", "Landroidx/compose/ui/graphics/CompositingStrategy;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "_BOUNDARY", "Messages_gKt", "ICustomTabsServiceDefault", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/graphics/RenderEffect;", "Landroidx/compose/ui/graphics/RenderEffect;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsCallbackStub", "WakelockPlusApiCodec", "ArtificialStackFrames", "ICustomTabsCallback", "CoroutineDebuggingKt", "_CREATION", "ICustomTabsCallback_Parcel", "ICustomTabsService", "ICustomTabsCallbackStubProxy", "", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DeviceRenderNodeData {
    public float ArtificialStackFrames;
    public int ColorUtils;
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    public int _BOUNDARY;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    public float ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final int ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final int ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final long ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public RenderEffect WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    public float _CREATION;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public float ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    public float ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    public float CoroutineDebuggingKt;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    public float ICustomTabsCallbackStub;

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceRenderNodeData(ICustomTabsServiceDefault=");
        sb.append(this.ICustomTabsServiceDefault);
        sb.append(", ToggleMessage=");
        sb.append(this.ToggleMessage);
        sb.append(", ICustomTabsService=");
        sb.append(this.ICustomTabsService);
        sb.append(", WakelockPlusApiCodec=");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ICustomTabsCallback_Parcel=");
        sb.append(this.ICustomTabsCallback_Parcel);
        sb.append(", Messages_gKt=");
        sb.append(this.Messages_gKt);
        sb.append(", _CREATION=");
        sb.append(this._CREATION);
        sb.append(", ICustomTabsCallbackDefault=");
        sb.append(this.ICustomTabsCallbackDefault);
        sb.append(", ICustomTabsCallbackStub=");
        sb.append(this.ICustomTabsCallbackStub);
        sb.append(", ICustomTabsCallbackStubProxy=");
        sb.append(this.ICustomTabsCallbackStubProxy);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", _BOUNDARY=");
        sb.append(this._BOUNDARY);
        sb.append(", CoroutineDebuggingKt=");
        sb.append(this.CoroutineDebuggingKt);
        sb.append(", ArtificialStackFrames=");
        sb.append(this.ArtificialStackFrames);
        sb.append(", ICustomTabsCallback=");
        sb.append(this.ICustomTabsCallback);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda1=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(", WakelockPlusApiCompanioncodec2=");
        sb.append(this.WakelockPlusApiCompanioncodec2);
        sb.append(", WakelockPlusApi=");
        sb.append(this.WakelockPlusApi);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda0=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(", ToggleMessageCompanion=");
        sb.append((Object) CompositingStrategy.IsEnabledMessage(this.ToggleMessageCompanion));
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ICustomTabsServiceDefault);
        int i = this.ToggleMessage;
        int i2 = this.ICustomTabsService;
        int i3 = this.WakelockPlusApiCodec;
        int i4 = this.IsEnabledMessage;
        int i5 = this.ICustomTabsCallback_Parcel;
        int i6 = this.Messages_gKt;
        int iFloatToIntBits = Float.floatToIntBits(this._CREATION);
        int iFloatToIntBits2 = Float.floatToIntBits(this.ICustomTabsCallbackDefault);
        int iFloatToIntBits3 = Float.floatToIntBits(this.ICustomTabsCallbackStub);
        int iFloatToIntBits4 = Float.floatToIntBits(this.ICustomTabsCallbackStubProxy);
        int iFloatToIntBits5 = Float.floatToIntBits(this.WakelockPlusApiCompanion);
        int i7 = this.ColorUtils;
        int i8 = this._BOUNDARY;
        int iFloatToIntBits6 = Float.floatToIntBits(this.CoroutineDebuggingKt);
        int iFloatToIntBits7 = Float.floatToIntBits(this.ArtificialStackFrames);
        int iFloatToIntBits8 = Float.floatToIntBits(this.ICustomTabsCallback);
        int iFloatToIntBits9 = Float.floatToIntBits(this.IsEnabledMessageCompanion);
        int iFloatToIntBits10 = Float.floatToIntBits(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iFloatToIntBits11 = Float.floatToIntBits(this.WakelockPlusApiCompanioncodec2);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApi);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
        int iFloatToIntBits12 = Float.floatToIntBits(this.FlutterError);
        RenderEffect renderEffect = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        return (((((((((((((((((((((((((((((((((((((((((((((((iM * 31) + i) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + iFloatToIntBits) * 31) + iFloatToIntBits2) * 31) + iFloatToIntBits3) * 31) + iFloatToIntBits4) * 31) + iFloatToIntBits5) * 31) + i7) * 31) + i8) * 31) + iFloatToIntBits6) * 31) + iFloatToIntBits7) * 31) + iFloatToIntBits8) * 31) + iFloatToIntBits9) * 31) + iFloatToIntBits10) * 31) + iFloatToIntBits11) * 31) + iM2) * 31) + iM3) * 31) + iFloatToIntBits12) * 31) + (renderEffect == null ? 0 : renderEffect.hashCode())) * 31) + CompositingStrategy.FlutterError(this.ToggleMessageCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DeviceRenderNodeData)) {
            return false;
        }
        DeviceRenderNodeData deviceRenderNodeData = (DeviceRenderNodeData) p0;
        return this.ICustomTabsServiceDefault == deviceRenderNodeData.ICustomTabsServiceDefault && this.ToggleMessage == deviceRenderNodeData.ToggleMessage && this.ICustomTabsService == deviceRenderNodeData.ICustomTabsService && this.WakelockPlusApiCodec == deviceRenderNodeData.WakelockPlusApiCodec && this.IsEnabledMessage == deviceRenderNodeData.IsEnabledMessage && this.ICustomTabsCallback_Parcel == deviceRenderNodeData.ICustomTabsCallback_Parcel && this.Messages_gKt == deviceRenderNodeData.Messages_gKt && Float.compare(this._CREATION, deviceRenderNodeData._CREATION) == 0 && Float.compare(this.ICustomTabsCallbackDefault, deviceRenderNodeData.ICustomTabsCallbackDefault) == 0 && Float.compare(this.ICustomTabsCallbackStub, deviceRenderNodeData.ICustomTabsCallbackStub) == 0 && Float.compare(this.ICustomTabsCallbackStubProxy, deviceRenderNodeData.ICustomTabsCallbackStubProxy) == 0 && Float.compare(this.WakelockPlusApiCompanion, deviceRenderNodeData.WakelockPlusApiCompanion) == 0 && this.ColorUtils == deviceRenderNodeData.ColorUtils && this._BOUNDARY == deviceRenderNodeData._BOUNDARY && Float.compare(this.CoroutineDebuggingKt, deviceRenderNodeData.CoroutineDebuggingKt) == 0 && Float.compare(this.ArtificialStackFrames, deviceRenderNodeData.ArtificialStackFrames) == 0 && Float.compare(this.ICustomTabsCallback, deviceRenderNodeData.ICustomTabsCallback) == 0 && Float.compare(this.IsEnabledMessageCompanion, deviceRenderNodeData.IsEnabledMessageCompanion) == 0 && Float.compare(this.WakelockPlusApiCompanionExternalSyntheticLambda1, deviceRenderNodeData.WakelockPlusApiCompanionExternalSyntheticLambda1) == 0 && Float.compare(this.WakelockPlusApiCompanioncodec2, deviceRenderNodeData.WakelockPlusApiCompanioncodec2) == 0 && this.WakelockPlusApi == deviceRenderNodeData.WakelockPlusApi && this.ColorUtilsCompanion == deviceRenderNodeData.ColorUtilsCompanion && Float.compare(this.FlutterError, deviceRenderNodeData.FlutterError) == 0 && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, deviceRenderNodeData.WakelockPlusApiCompanionExternalSyntheticLambda0) && CompositingStrategy.FlutterError(this.ToggleMessageCompanion, deviceRenderNodeData.ToggleMessageCompanion);
    }
}
