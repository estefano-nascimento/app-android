package kotlinx.serialization.json.internal;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\r\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0010"}, d2 = {"Lkotlinx/serialization/json/internal/ComposerWithPrettyPrint;", "Lkotlinx/serialization/json/internal/Composer;", "Lkotlinx/serialization/json/internal/JsonWriter;", "p0", "Lkotlinx/serialization/json/Json;", "p1", "<init>", "(Lkotlinx/serialization/json/internal/JsonWriter;Lkotlinx/serialization/json/Json;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "Lkotlinx/serialization/json/Json;", "", "I"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ComposerWithPrettyPrint extends Composer {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Json FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerWithPrettyPrint(JsonWriter jsonWriter, Json json) {
        super(jsonWriter);
        Intrinsics.checkNotNullParameter(jsonWriter, "");
        Intrinsics.checkNotNullParameter(json, "");
        this.FlutterError = json;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void FlutterError() {
        this.IsEnabledMessage.IsEnabledMessage(' ');
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion = true;
        this.ColorUtils++;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void IsEnabledMessageCompanion() {
        this.ColorUtilsCompanion = false;
        Intrinsics.checkNotNullParameter(Global.NEWLINE, "");
        this.IsEnabledMessage.FlutterError(Global.NEWLINE);
        int i = this.ColorUtils;
        for (int i2 = 0; i2 < i; i2++) {
            String str = this.FlutterError.ColorUtils.ToggleMessageCompanion;
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage.FlutterError(str);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public final void ColorUtils() {
        this.ColorUtils--;
    }
}
