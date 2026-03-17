package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087@\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b\u0088\u0001\u000b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/foundation/MarqueeAnimationMode;", "", "", "ColorUtils", "(I)I", "", "FlutterError", "(I)Ljava/lang/String;", "I", "IsEnabledMessage", "Companion", "value"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class MarqueeAnimationMode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final int IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int IsEnabledMessage = 0;
    private static final int FlutterError = 1;

    public static int ColorUtils(int i) {
        return i;
    }

    public static final boolean ColorUtilsCompanion(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    private /* synthetic */ MarqueeAnimationMode(int i) {
        this.IsEnabledMessage = i;
    }

    public final String toString() {
        return FlutterError(this.IsEnabledMessage);
    }

    public static String FlutterError(int i) {
        if (i == IsEnabledMessage) {
            return "Immediately";
        }
        if (i == FlutterError) {
            return "WhileFocused";
        }
        StringBuilder sb = new StringBuilder("invalid value: ");
        sb.append(i);
        throw new IllegalStateException(sb.toString().toString());
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\u00020\u00048GX\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/MarqueeAnimationMode$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/MarqueeAnimationMode;", "IsEnabledMessage", "I", "FlutterError", "ColorUtilsCompanion", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static int ColorUtilsCompanion() {
            return MarqueeAnimationMode.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MarqueeAnimationMode) && this.IsEnabledMessage == ((MarqueeAnimationMode) obj).IsEnabledMessage;
    }

    public static final /* synthetic */ MarqueeAnimationMode IsEnabledMessageCompanion(int i) {
        return new MarqueeAnimationMode(i);
    }
}
