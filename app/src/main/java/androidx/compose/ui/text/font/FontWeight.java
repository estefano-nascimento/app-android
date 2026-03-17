package androidx.compose.ui.text.font;

import com.google.firebase.firestore.local.SQLitePersistence;
import com.google.logging.type.LogSeverity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000b"}, d2 = {"Landroidx/compose/ui/text/font/FontWeight;", "", "", "p0", "<init>", "(I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FontWeight implements Comparable<FontWeight> {
    private static final FontWeight ArtificialStackFrames;
    private static final FontWeight ColorUtils;
    private static final FontWeight ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final FontWeight CoroutineDebuggingKt;
    private static final List<FontWeight> ICustomTabsCallback;
    private static final FontWeight ICustomTabsCallbackDefault;
    private static final FontWeight IsEnabledMessage;
    private static final FontWeight IsEnabledMessageCompanion;
    private static final FontWeight Messages_gKt;
    private static final FontWeight ToggleMessage;
    private static final FontWeight ToggleMessageCompanion;
    private static final FontWeight WakelockPlusApi;
    private static final FontWeight WakelockPlusApiCodec;
    private static final FontWeight WakelockPlusApiCompanion;
    private static final FontWeight WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final FontWeight WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final FontWeight WakelockPlusApiCompanioncodec2;
    private static final FontWeight _BOUNDARY;
    private static final FontWeight _CREATION;
    final int FlutterError;

    public FontWeight(int i) {
        this.FlutterError = i;
        if (i <= 0 || i >= 1001) {
            StringBuilder sb = new StringBuilder("Font weight can be in range [1, 1000]. Current value: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(FontWeight fontWeight) {
        return Intrinsics.compare(this.FlutterError, fontWeight.FlutterError);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0005\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0007\u0010\nR\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0010\u0010\nR\u001a\u0010\u0014\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0006R\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c"}, d2 = {"Landroidx/compose/ui/text/font/FontWeight$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/FontWeight;", "ColorUtils", "Landroidx/compose/ui/text/font/FontWeight;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage", "()Landroidx/compose/ui/text/font/FontWeight;", "FlutterError", "ToggleMessageCompanion", "ToggleMessage", "Messages_gKt", "WakelockPlusApi", "WakelockPlusApiCompanion", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsCallbackDefault", "_CREATION", "ICustomTabsCallback", "CoroutineDebuggingKt", "_BOUNDARY", "", "Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static FontWeight ColorUtilsCompanion() {
            return FontWeight.ArtificialStackFrames;
        }

        public static FontWeight WakelockPlusApiCompanion() {
            return FontWeight.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }

        public static FontWeight ToggleMessageCompanion() {
            return FontWeight.ICustomTabsCallbackDefault;
        }

        public static FontWeight FlutterError() {
            return FontWeight.ToggleMessageCompanion;
        }

        public static FontWeight IsEnabledMessageCompanion() {
            return FontWeight.Messages_gKt;
        }

        public static FontWeight ColorUtils() {
            return FontWeight.ToggleMessage;
        }

        public static FontWeight IsEnabledMessage() {
            return FontWeight.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        FontWeight fontWeight = new FontWeight(100);
        WakelockPlusApiCompanioncodec2 = fontWeight;
        FontWeight fontWeight2 = new FontWeight(200);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = fontWeight2;
        FontWeight fontWeight3 = new FontWeight(300);
        WakelockPlusApiCodec = fontWeight3;
        FontWeight fontWeight4 = new FontWeight(400);
        ArtificialStackFrames = fontWeight4;
        FontWeight fontWeight5 = new FontWeight(500);
        WakelockPlusApiCompanionExternalSyntheticLambda1 = fontWeight5;
        FontWeight fontWeight6 = new FontWeight(600);
        ICustomTabsCallbackDefault = fontWeight6;
        FontWeight fontWeight7 = new FontWeight(LogSeverity.ALERT_VALUE);
        _CREATION = fontWeight7;
        FontWeight fontWeight8 = new FontWeight(LogSeverity.EMERGENCY_VALUE);
        CoroutineDebuggingKt = fontWeight8;
        FontWeight fontWeight9 = new FontWeight(SQLitePersistence.MAX_ARGS);
        _BOUNDARY = fontWeight9;
        WakelockPlusApi = fontWeight;
        ColorUtilsCompanion = fontWeight2;
        ToggleMessageCompanion = fontWeight3;
        Messages_gKt = fontWeight4;
        ToggleMessage = fontWeight5;
        WakelockPlusApiCompanion = fontWeight6;
        IsEnabledMessageCompanion = fontWeight7;
        IsEnabledMessage = fontWeight8;
        ColorUtils = fontWeight9;
        ICustomTabsCallback = CollectionsKt.listOf((Object[]) new FontWeight[]{fontWeight, fontWeight2, fontWeight3, fontWeight4, fontWeight5, fontWeight6, fontWeight7, fontWeight8, fontWeight9});
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof FontWeight) && this.FlutterError == ((FontWeight) p0).FlutterError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontWeight(weight=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
