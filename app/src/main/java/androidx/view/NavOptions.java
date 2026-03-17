package androidx.view;

import androidx.view.NavDestination;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\u0018\u00002\u00020\u0001:\u0001\"BS\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fBQ\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\t\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001c\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\u001f\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0087\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 "}, d2 = {"Landroidx/navigation/NavOptions;", "", "", "p0", "p1", "", "p2", "p3", "p4", "", "p5", "p6", "p7", "p8", "<init>", "(ZZLjava/lang/String;ZZIIII)V", "(ZZIZZIIII)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "WakelockPlusApi", "I", "IsEnabledMessage", "ColorUtilsCompanion", "Messages_gKt", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "FlutterError", "ToggleMessage", "WakelockPlusApiCompanion", "ColorUtils", "Z", "Ljava/lang/String;", "Builder"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavOptions {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final boolean Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    public NavOptions(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, int i3, int i4, int i5) {
        this.WakelockPlusApi = z;
        this.WakelockPlusApiCompanion = z2;
        this.ColorUtils = i;
        this.Messages_gKt = z3;
        this.ToggleMessageCompanion = z4;
        this.ColorUtilsCompanion = i2;
        this.IsEnabledMessage = i3;
        this.FlutterError = i4;
        this.IsEnabledMessageCompanion = i5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavOptions(boolean z, boolean z2, String str, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, NavDestination.Companion.IsEnabledMessageCompanion(str).hashCode(), z3, z4, i, i2, i3, i4);
        NavDestination.Companion companion = NavDestination.IsEnabledMessageCompanion;
        this.ToggleMessage = str;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !Intrinsics.areEqual(getClass(), p0.getClass())) {
            return false;
        }
        NavOptions navOptions = (NavOptions) p0;
        return this.WakelockPlusApi == navOptions.WakelockPlusApi && this.WakelockPlusApiCompanion == navOptions.WakelockPlusApiCompanion && this.ColorUtils == navOptions.ColorUtils && Intrinsics.areEqual(this.ToggleMessage, navOptions.ToggleMessage) && this.Messages_gKt == navOptions.Messages_gKt && this.ToggleMessageCompanion == navOptions.ToggleMessageCompanion && this.ColorUtilsCompanion == navOptions.ColorUtilsCompanion && this.IsEnabledMessage == navOptions.IsEnabledMessage && this.FlutterError == navOptions.FlutterError && this.IsEnabledMessageCompanion == navOptions.IsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0016\u0010\f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u0016\u0010\u0015\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f"}, d2 = {"Landroidx/navigation/NavOptions$Builder;", "", "<init>", "()V", "Landroidx/navigation/NavOptions;", "FlutterError", "()Landroidx/navigation/NavOptions;", "", "IsEnabledMessageCompanion", "I", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "", "ToggleMessageCompanion", "Z", "Messages_gKt", "", "WakelockPlusApiCompanion", "Ljava/lang/String;", "ToggleMessage", "WakelockPlusApi"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        public boolean WakelockPlusApi;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        public boolean WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        public boolean Messages_gKt;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        public boolean ToggleMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        public String ToggleMessage;
        public int ColorUtilsCompanion = -1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public int ColorUtils = -1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public int IsEnabledMessage = -1;
        public int FlutterError = -1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public int IsEnabledMessageCompanion = -1;

        public final NavOptions FlutterError() {
            String str = this.ToggleMessage;
            if (str != null) {
                return new NavOptions(this.WakelockPlusApiCompanion, this.WakelockPlusApi, str, this.Messages_gKt, this.ToggleMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion);
            }
            return new NavOptions(this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.ColorUtilsCompanion, this.Messages_gKt, this.ToggleMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion);
        }

        public static /* synthetic */ Builder ColorUtils(Builder builder, int i, boolean z) {
            builder.ColorUtilsCompanion = i;
            builder.ToggleMessage = null;
            builder.Messages_gKt = z;
            builder.ToggleMessageCompanion = false;
            return builder;
        }
    }

    public final int hashCode() {
        boolean z = this.WakelockPlusApi;
        boolean z2 = this.WakelockPlusApiCompanion;
        int i = this.ColorUtils;
        String str = this.ToggleMessage;
        return ((((((((((((((((((z ? 1 : 0) * 31) + (z2 ? 1 : 0)) * 31) + i) * 31) + (str != null ? str.hashCode() : 0)) * 31) + (this.Messages_gKt ? 1 : 0)) * 31) + (this.ToggleMessageCompanion ? 1 : 0)) * 31) + this.ColorUtilsCompanion) * 31) + this.IsEnabledMessage) * 31) + this.FlutterError) * 31) + this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
