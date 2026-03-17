package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u00020\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0016\u0010\n\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0016\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0016\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0016\u0010\u0012\u001a\u00020\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0016\u0010\u0011\u001a\u00020\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0016\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0016\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0016\u0010\u0017\u001a\u00020\u00148\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\bR\u0016\u0010\u0019\u001a\u00020\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\b"}, d2 = {"Lkotlinx/serialization/json/JsonBuilder;", "", "Lkotlinx/serialization/json/Json;", "p0", "<init>", "(Lkotlinx/serialization/json/Json;)V", "", "ColorUtilsCompanion", "Z", "IsEnabledMessage", "FlutterError", "ColorUtils", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "WakelockPlusApi", "ToggleMessage", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "Lkotlinx/serialization/modules/SerializersModule;", "ArtificialStackFrames", "Lkotlinx/serialization/modules/SerializersModule;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonBuilder {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    SerializersModule WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public String FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    public boolean ToggleMessage;
    public String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    public boolean WakelockPlusApiCompanioncodec2;

    public JsonBuilder(Json json) {
        Intrinsics.checkNotNullParameter(json, "");
        this.IsEnabledMessageCompanion = json.ColorUtils.IsEnabledMessage;
        this.ToggleMessage = json.ColorUtils.ToggleMessage;
        this.Messages_gKt = json.ColorUtils.WakelockPlusApiCompanion;
        this.ToggleMessageCompanion = json.ColorUtils.Messages_gKt;
        this.ColorUtils = json.ColorUtils.ColorUtilsCompanion;
        this.WakelockPlusApi = json.ColorUtils.WakelockPlusApi;
        this.WakelockPlusApiCompanion = json.ColorUtils.ToggleMessageCompanion;
        this.ColorUtilsCompanion = json.ColorUtils.FlutterError;
        this.WakelockPlusApiCompanioncodec2 = json.ColorUtils.WakelockPlusApiCompanioncodec2;
        this.FlutterError = json.ColorUtils.ColorUtils;
        this.IsEnabledMessage = json.ColorUtils.IsEnabledMessageCompanion;
        this.ArtificialStackFrames = json.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = json.FlutterError;
    }
}
