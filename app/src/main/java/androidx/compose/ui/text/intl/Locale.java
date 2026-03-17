package androidx.compose.ui.text.intl;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/intl/Locale;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/text/intl/PlatformLocale;", "(Landroidx/compose/ui/text/intl/PlatformLocale;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/text/intl/PlatformLocale;", "FlutterError", "()Landroidx/compose/ui/text/intl/PlatformLocale;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Locale {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final PlatformLocale IsEnabledMessageCompanion;

    public Locale(PlatformLocale platformLocale) {
        this.IsEnabledMessageCompanion = platformLocale;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/text/intl/Locale$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/intl/Locale;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/text/intl/Locale;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Locale IsEnabledMessageCompanion() {
            return PlatformLocaleKt.ColorUtilsCompanion().IsEnabledMessage().IsEnabledMessage.get(0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Locale(String str) {
        this(PlatformLocaleKt.ColorUtilsCompanion().ColorUtilsCompanion(str));
    }

    public final boolean equals(Object p0) {
        if (p0 == null || !(p0 instanceof Locale)) {
            return false;
        }
        if (this == p0) {
            return true;
        }
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion.FlutterError(), ((Locale) p0).IsEnabledMessageCompanion.FlutterError());
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.FlutterError().hashCode();
    }

    public final String toString() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final PlatformLocale getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
