package androidx.compose.ui.text;

import androidx.compose.ui.text.EmojiSupportMatch;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0004\u0010\tJ\u001a\u0010\n\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u00068\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u00028GX\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/PlatformParagraphStyle;", "", "", "p0", "<init>", "(Z)V", "Landroidx/compose/ui/text/EmojiSupportMatch;", "p1", "(IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "()V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "ColorUtils", "Z", "()Z", "IsEnabledMessage", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlatformParagraphStyle {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PlatformParagraphStyle ColorUtils = new PlatformParagraphStyle();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/text/PlatformParagraphStyle$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "ColorUtils", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "FlutterError", "()Landroidx/compose/ui/text/PlatformParagraphStyle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static PlatformParagraphStyle FlutterError() {
            return PlatformParagraphStyle.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlatformParagraphStyle(boolean z) {
        this.IsEnabledMessage = false;
        EmojiSupportMatch.Companion companion = EmojiSupportMatch.INSTANCE;
        this.ColorUtils = EmojiSupportMatch.Companion.FlutterError();
    }

    private PlatformParagraphStyle(int i, boolean z) {
        this.IsEnabledMessage = z;
        this.ColorUtils = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlatformParagraphStyle() {
        this(EmojiSupportMatch.Companion.FlutterError(), false, null);
        EmojiSupportMatch.Companion companion = EmojiSupportMatch.INSTANCE;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof PlatformParagraphStyle)) {
            return false;
        }
        PlatformParagraphStyle platformParagraphStyle = (PlatformParagraphStyle) p0;
        return this.IsEnabledMessage == platformParagraphStyle.IsEnabledMessage && EmojiSupportMatch.IsEnabledMessage(this.ColorUtils, platformParagraphStyle.ColorUtils);
    }

    public final int hashCode() {
        return (UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) * 31) + EmojiSupportMatch.IsEnabledMessageCompanion(this.ColorUtils);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformParagraphStyle(includeFontPadding=");
        sb.append(this.IsEnabledMessage);
        sb.append(", emojiSupportMatch=");
        sb.append((Object) EmojiSupportMatch.ColorUtilsCompanion(this.ColorUtils));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ PlatformParagraphStyle(int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z);
    }
}
