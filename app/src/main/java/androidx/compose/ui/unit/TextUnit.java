package androidx.compose.ui.unit;

import androidx.compose.ui.unit.TextUnitType;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0005R\u0014\u0010\u0011\u001a\u00020\u000f8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\f\u0010\u0013\u0088\u0001\u0015\u0092\u0001\u00020\u0002\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/TextUnit;", "", "", "p0", "ColorUtils", "(J)J", "", "ToggleMessageCompanion", "(J)I", "", "WakelockPlusApiCompanion", "(J)Ljava/lang/String;", "IsEnabledMessage", "J", "FlutterError", "Landroidx/compose/ui/unit/TextUnitType;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "(J)F", "Companion", "packedValue"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class TextUnit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long FlutterError;
    private static final TextUnitType[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final long FlutterError;

    public static long ColorUtils(long j) {
        return j;
    }

    public static final long FlutterError(long j) {
        return j & 1095216660480L;
    }

    public static final boolean FlutterError(long j, long j2) {
        return j == j2;
    }

    private /* synthetic */ TextUnit(long j) {
        this.FlutterError = j;
    }

    public final String toString() {
        return WakelockPlusApiCompanion(this.FlutterError);
    }

    public static String WakelockPlusApiCompanion(long j) {
        long j2 = IsEnabledMessageCompanion[(int) ((1095216660480L & j) >>> 32)].FlutterError;
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (TextUnitType.IsEnabledMessage(j2, TextUnitType.Companion.FlutterError())) {
            return "Unspecified";
        }
        TextUnitType.Companion companion2 = TextUnitType.INSTANCE;
        if (!TextUnitType.IsEnabledMessage(j2, TextUnitType.Companion.IsEnabledMessage())) {
            TextUnitType.Companion companion3 = TextUnitType.INSTANCE;
            if (!TextUnitType.IsEnabledMessage(j2, TextUnitType.Companion.ColorUtilsCompanion())) {
                return "Invalid";
            }
            StringBuilder sb = new StringBuilder();
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
            sb.append(Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask)));
            sb.append(".em");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
        sb2.append(Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask)));
        sb2.append(".sp");
        return sb2.toString();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\n\u001a\u0004\b\b\u0010\u000b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/TextUnit$Companion;", "", "<init>", "()V", "", "Landroidx/compose/ui/unit/TextUnitType;", "IsEnabledMessageCompanion", "[Landroidx/compose/ui/unit/TextUnitType;", "FlutterError", "Landroidx/compose/ui/unit/TextUnit;", "J", "()J", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long FlutterError() {
            return TextUnit.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        TextUnitType textUnitTypeIsEnabledMessage = TextUnitType.IsEnabledMessage(TextUnitType.Companion.FlutterError());
        TextUnitType.Companion companion2 = TextUnitType.INSTANCE;
        TextUnitType textUnitTypeIsEnabledMessage2 = TextUnitType.IsEnabledMessage(TextUnitType.Companion.IsEnabledMessage());
        TextUnitType.Companion companion3 = TextUnitType.INSTANCE;
        IsEnabledMessageCompanion = new TextUnitType[]{textUnitTypeIsEnabledMessage, textUnitTypeIsEnabledMessage2, TextUnitType.IsEnabledMessage(TextUnitType.Companion.ColorUtilsCompanion())};
        FlutterError = TextUnitKt.FlutterError(0L, Float.NaN);
    }

    public static final long ColorUtilsCompanion(long j) {
        return IsEnabledMessageCompanion[(int) ((j & 1095216660480L) >>> 32)].FlutterError;
    }

    public static final float IsEnabledMessage(long j) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j & KeyboardMap.kValueMask));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextUnit) && this.FlutterError == ((TextUnit) obj).FlutterError;
    }

    public final int hashCode() {
        return UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
    }

    public static int ToggleMessageCompanion(long j) {
        return UByte$$ExternalSyntheticBackport0.m(j);
    }

    public static final /* synthetic */ TextUnit IsEnabledMessageCompanion(long j) {
        return new TextUnit(j);
    }
}
