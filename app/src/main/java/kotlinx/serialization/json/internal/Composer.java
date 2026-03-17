package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0007\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bR\u0014\u0010\r\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00168\u0007@EX\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017"}, d2 = {"Lkotlinx/serialization/json/internal/Composer;", "", "Lkotlinx/serialization/json/internal/JsonWriter;", "p0", "<init>", "(Lkotlinx/serialization/json/internal/JsonWriter;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "", "(B)V", "", "IsEnabledMessage", "(I)V", "", "(J)V", "", "FlutterError", "(S)V", "ColorUtils", "Lkotlinx/serialization/json/internal/JsonWriter;", "", "Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class Composer {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final JsonWriter IsEnabledMessage;

    public void ColorUtils() {
    }

    public void FlutterError() {
    }

    public Composer(JsonWriter jsonWriter) {
        Intrinsics.checkNotNullParameter(jsonWriter, "");
        this.IsEnabledMessage = jsonWriter;
        this.ColorUtilsCompanion = true;
    }

    public void ColorUtilsCompanion(byte p0) {
        this.IsEnabledMessage.FlutterError(p0);
    }

    public void FlutterError(short p0) {
        this.IsEnabledMessage.FlutterError(p0);
    }

    public void IsEnabledMessage(int p0) {
        this.IsEnabledMessage.FlutterError(p0);
    }

    public void ColorUtilsCompanion(long p0) {
        this.IsEnabledMessage.FlutterError(p0);
    }

    public void IsEnabledMessageCompanion() {
        this.ColorUtilsCompanion = false;
    }

    public void ColorUtilsCompanion() {
        this.ColorUtilsCompanion = true;
    }
}
