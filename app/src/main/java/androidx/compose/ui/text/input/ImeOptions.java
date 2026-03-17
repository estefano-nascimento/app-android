package androidx.compose.ui.text.input;

import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 %2\u00020\u0001:\u0001%BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0013R\u001d\u0010\u001d\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001d\u0010\u001e\u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/input/ImeOptions;", "", "", "p0", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "p1", "p2", "Landroidx/compose/ui/text/input/KeyboardType;", "p3", "Landroidx/compose/ui/text/input/ImeAction;", "p4", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "p5", "<init>", "(ZIZIILandroidx/compose/ui/text/input/PlatformImeOptions;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Z", "ColorUtilsCompanion", "()Z", "FlutterError", "I", "IsEnabledMessage", "ColorUtils", "WakelockPlusApi", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "ToggleMessageCompanion", "()Landroidx/compose/ui/text/input/PlatformImeOptions;", "WakelockPlusApiCompanion", "Messages_gKt", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImeOptions {
    private final int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PlatformImeOptions ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean Messages_gKt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ImeOptions ColorUtilsCompanion = new ImeOptions(false, 0, false, 0, 0, null, 63, null);

    private ImeOptions(boolean z, int i, boolean z2, int i2, int i3, PlatformImeOptions platformImeOptions) {
        this.Messages_gKt = z;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = z2;
        this.ColorUtils = i2;
        this.IsEnabledMessage = i3;
        this.ColorUtilsCompanion = platformImeOptions;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ImeOptions(boolean z, int i, boolean z2, int i2, int i3, PlatformImeOptions platformImeOptions, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        int iIsEnabledMessageCompanion;
        int iToggleMessageCompanion;
        int iFlutterError;
        boolean z3 = (i4 & 1) != 0 ? false : z;
        if ((i4 & 2) != 0) {
            KeyboardCapitalization.Companion companion = KeyboardCapitalization.INSTANCE;
            iIsEnabledMessageCompanion = KeyboardCapitalization.Companion.IsEnabledMessageCompanion();
        } else {
            iIsEnabledMessageCompanion = i;
        }
        boolean z4 = (i4 & 4) != 0 ? true : z2;
        if ((i4 & 8) != 0) {
            KeyboardType.Companion companion2 = KeyboardType.INSTANCE;
            iToggleMessageCompanion = KeyboardType.Companion.ToggleMessageCompanion();
        } else {
            iToggleMessageCompanion = i2;
        }
        if ((i4 & 16) != 0) {
            ImeAction.Companion companion3 = ImeAction.INSTANCE;
            iFlutterError = ImeAction.Companion.FlutterError();
        } else {
            iFlutterError = i3;
        }
        this(z3, iIsEnabledMessageCompanion, z4, iToggleMessageCompanion, iFlutterError, (i4 & 32) != 0 ? null : platformImeOptions, null);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/text/input/ImeOptions$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/ImeOptions;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/input/ImeOptions;", "FlutterError", "()Landroidx/compose/ui/text/input/ImeOptions;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static ImeOptions FlutterError() {
            return ImeOptions.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ImeOptions)) {
            return false;
        }
        ImeOptions imeOptions = (ImeOptions) p0;
        return this.Messages_gKt == imeOptions.Messages_gKt && KeyboardCapitalization.ColorUtilsCompanion(this.IsEnabledMessageCompanion, imeOptions.IsEnabledMessageCompanion) && this.FlutterError == imeOptions.FlutterError && KeyboardType.FlutterError(this.ColorUtils, imeOptions.ColorUtils) && ImeAction.FlutterError(this.IsEnabledMessage, imeOptions.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, imeOptions.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt);
        int iFlutterError = KeyboardCapitalization.FlutterError(this.IsEnabledMessageCompanion);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        int iFlutterError2 = KeyboardType.FlutterError(this.ColorUtils);
        int iColorUtilsCompanion = ImeAction.ColorUtilsCompanion(this.IsEnabledMessage);
        PlatformImeOptions platformImeOptions = this.ColorUtilsCompanion;
        return (((((((((iM * 31) + iFlutterError) * 31) + iM2) * 31) + iFlutterError2) * 31) + iColorUtilsCompanion) * 31) + (platformImeOptions != null ? platformImeOptions.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImeOptions(singleLine=");
        sb.append(this.Messages_gKt);
        sb.append(", capitalization=");
        sb.append((Object) KeyboardCapitalization.IsEnabledMessage(this.IsEnabledMessageCompanion));
        sb.append(", autoCorrect=");
        sb.append(this.FlutterError);
        sb.append(", keyboardType=");
        sb.append((Object) KeyboardType.IsEnabledMessage(this.ColorUtils));
        sb.append(", imeAction=");
        sb.append((Object) ImeAction.IsEnabledMessageCompanion(this.IsEnabledMessage));
        sb.append(", platformImeOptions=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final boolean getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final PlatformImeOptions getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ ImeOptions(boolean z, int i, boolean z2, int i2, int i3, PlatformImeOptions platformImeOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, i, z2, i2, i3, platformImeOptions);
    }
}
