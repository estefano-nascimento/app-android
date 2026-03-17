package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u0012R\u001d\u0010\u0018\u001a\u00020\b8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001b\u0010\u0012R\u001d\u0010\u001d\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/KeyboardOptions;", "", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "p0", "", "p1", "Landroidx/compose/ui/text/input/KeyboardType;", "p2", "Landroidx/compose/ui/text/input/ImeAction;", "p3", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "p4", "<init>", "(IZIILandroidx/compose/ui/text/input/PlatformImeOptions;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Z", "IsEnabledMessage", "()Z", "FlutterError", "IsEnabledMessageCompanion", "I", "ColorUtils", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KeyboardOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KeyboardOptions WakelockPlusApiCompanion = new KeyboardOptions(0, false, 0, 0, null, 31, null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final PlatformImeOptions ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final int ColorUtils;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    private KeyboardOptions(int i, boolean z, int i2, int i3, PlatformImeOptions platformImeOptions) {
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = z;
        this.ColorUtils = i2;
        this.IsEnabledMessage = i3;
        this.ColorUtilsCompanion = platformImeOptions;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyboardOptions(int i, boolean z, int i2, int i3, PlatformImeOptions platformImeOptions, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i4 & 1) != 0) {
            KeyboardCapitalization.Companion companion = KeyboardCapitalization.INSTANCE;
            i = KeyboardCapitalization.Companion.IsEnabledMessageCompanion();
        }
        int i5 = i;
        boolean z2 = (i4 & 2) != 0 ? true : z;
        if ((i4 & 4) != 0) {
            KeyboardType.Companion companion2 = KeyboardType.INSTANCE;
            i2 = KeyboardType.Companion.ToggleMessageCompanion();
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            ImeAction.Companion companion3 = ImeAction.INSTANCE;
            i3 = ImeAction.Companion.FlutterError();
        }
        this(i5, z2, i6, i3, (i4 & 16) != 0 ? null : platformImeOptions, null);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/text/KeyboardOptions$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/KeyboardOptions;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/text/KeyboardOptions;", "IsEnabledMessageCompanion", "()Landroidx/compose/foundation/text/KeyboardOptions;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static KeyboardOptions IsEnabledMessageCompanion() {
            return KeyboardOptions.WakelockPlusApiCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof KeyboardOptions)) {
            return false;
        }
        KeyboardOptions keyboardOptions = (KeyboardOptions) p0;
        return KeyboardCapitalization.ColorUtilsCompanion(this.IsEnabledMessageCompanion, keyboardOptions.IsEnabledMessageCompanion) && this.FlutterError == keyboardOptions.FlutterError && KeyboardType.FlutterError(this.ColorUtils, keyboardOptions.ColorUtils) && ImeAction.FlutterError(this.IsEnabledMessage, keyboardOptions.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, keyboardOptions.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iFlutterError = KeyboardCapitalization.FlutterError(this.IsEnabledMessageCompanion);
        int iM = UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
        int iFlutterError2 = KeyboardType.FlutterError(this.ColorUtils);
        int iColorUtilsCompanion = ImeAction.ColorUtilsCompanion(this.IsEnabledMessage);
        PlatformImeOptions platformImeOptions = this.ColorUtilsCompanion;
        return (((((((iFlutterError * 31) + iM) * 31) + iFlutterError2) * 31) + iColorUtilsCompanion) * 31) + (platformImeOptions != null ? platformImeOptions.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyboardOptions(capitalization=");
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

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ KeyboardOptions(int i, boolean z, int i2, int i3, PlatformImeOptions platformImeOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, z, i2, i3, platformImeOptions);
    }
}
