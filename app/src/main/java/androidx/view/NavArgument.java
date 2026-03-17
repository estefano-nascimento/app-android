package androidx.view;

import android.os.Bundle;
import androidx.view.NavType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001 B3\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u0012\u0010\u001cR\"\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u0016\u0010\u001f"}, d2 = {"Landroidx/navigation/NavArgument;", "", "Landroidx/navigation/NavType;", "p0", "", "p1", "p2", "p3", "<init>", "(Landroidx/navigation/NavType;ZLjava/lang/Object;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "Landroid/os/Bundle;", "", "IsEnabledMessage", "(Ljava/lang/String;Landroid/os/Bundle;)V", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "ColorUtils", "Ljava/lang/Object;", "FlutterError", "Z", "()Z", "IsEnabledMessageCompanion", "Landroidx/navigation/NavType;", "()Landroidx/navigation/NavType;", "Builder"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavArgument {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Object ColorUtilsCompanion;
    private final boolean FlutterError;
    private final NavType<Object> IsEnabledMessage;
    private final boolean IsEnabledMessageCompanion;

    public NavArgument(NavType<Object> navType, boolean z, Object obj, boolean z2) {
        Intrinsics.checkNotNullParameter(navType, "");
        if (!navType.getColorUtilsCompanion() && z) {
            StringBuilder sb = new StringBuilder();
            sb.append(navType.getIsEnabledMessageCompanion());
            sb.append(" does not allow nullable values");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (!z && z2 && obj == null) {
            StringBuilder sb2 = new StringBuilder("Argument with type ");
            sb2.append(navType.getIsEnabledMessageCompanion());
            sb2.append(" has null value but is not nullable.");
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        this.IsEnabledMessage = navType;
        this.IsEnabledMessageCompanion = z;
        this.ColorUtilsCompanion = obj;
        this.FlutterError = z2;
    }

    public final void IsEnabledMessage(String p0, Bundle p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.FlutterError) {
            this.IsEnabledMessage.FlutterError(p1, p0, this.ColorUtilsCompanion);
        }
    }

    public final boolean ColorUtilsCompanion(String p0, Bundle p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!this.IsEnabledMessageCompanion && p1.containsKey(p0) && p1.get(p0) == null) {
            return false;
        }
        try {
            this.IsEnabledMessage.IsEnabledMessageCompanion(p1, p0);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        StringBuilder sb2 = new StringBuilder(" Type: ");
        sb2.append(this.IsEnabledMessage);
        sb.append(sb2.toString());
        StringBuilder sb3 = new StringBuilder(" Nullable: ");
        sb3.append(this.IsEnabledMessageCompanion);
        sb.append(sb3.toString());
        if (this.FlutterError) {
            StringBuilder sb4 = new StringBuilder(" DefaultValue: ");
            sb4.append(this.ColorUtilsCompanion);
            sb.append(sb4.toString());
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !Intrinsics.areEqual(getClass(), p0.getClass())) {
            return false;
        }
        NavArgument navArgument = (NavArgument) p0;
        if (this.IsEnabledMessageCompanion != navArgument.IsEnabledMessageCompanion || this.FlutterError != navArgument.FlutterError || !Intrinsics.areEqual(this.IsEnabledMessage, navArgument.IsEnabledMessage)) {
            return false;
        }
        Object obj = this.ColorUtilsCompanion;
        if (obj != null) {
            return Intrinsics.areEqual(obj, navArgument.ColorUtilsCompanion);
        }
        return navArgument.ColorUtilsCompanion == null;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        boolean z = this.IsEnabledMessageCompanion;
        boolean z2 = this.FlutterError;
        Object obj = this.ColorUtilsCompanion;
        return (((((iHashCode * 31) + (z ? 1 : 0)) * 31) + (z2 ? 1 : 0)) * 31) + (obj != null ? obj.hashCode() : 0);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\nR\u0016\u0010\r\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR \u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000f"}, d2 = {"Landroidx/navigation/NavArgument$Builder;", "", "<init>", "()V", "Landroidx/navigation/NavArgument;", "IsEnabledMessageCompanion", "()Landroidx/navigation/NavArgument;", "IsEnabledMessage", "Ljava/lang/Object;", "", "Z", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "Landroidx/navigation/NavType;", "Landroidx/navigation/NavType;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        NavType<Object> FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        boolean ColorUtils;
        Object IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        boolean ColorUtilsCompanion;

        public final NavArgument IsEnabledMessageCompanion() {
            NavType<Object> navTypeIsEnabledMessageCompanion = this.FlutterError;
            if (navTypeIsEnabledMessageCompanion == null) {
                NavType.Companion companion = NavType.INSTANCE;
                navTypeIsEnabledMessageCompanion = NavType.Companion.IsEnabledMessageCompanion(this.IsEnabledMessage);
            }
            return new NavArgument(navTypeIsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion);
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    public final NavType<Object> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
