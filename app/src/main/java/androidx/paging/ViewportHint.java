package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:\u0002\u0014\u0015B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\r\u0082\u0001\u0002\u0016\u0017"}, d2 = {"Landroidx/paging/ViewportHint;", "", "", "p0", "p1", "p2", "p3", "<init>", "(IIII)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "Access", "Initial", "Landroidx/paging/ViewportHint$Initial;", "Landroidx/paging/ViewportHint$Access;"}, k = 1, mv = {1, 4, 2})
public abstract class ViewportHint {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    private ViewportHint(int i, int i2, int i3, int i4) {
        this.FlutterError = i;
        this.IsEnabledMessage = i2;
        this.IsEnabledMessageCompanion = i3;
        this.ColorUtilsCompanion = i4;
    }

    public /* synthetic */ ViewportHint(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4);
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ViewportHint)) {
            return false;
        }
        ViewportHint viewportHint = (ViewportHint) p0;
        return this.FlutterError == viewportHint.FlutterError && this.IsEnabledMessage == viewportHint.IsEnabledMessage && this.IsEnabledMessageCompanion == viewportHint.IsEnabledMessageCompanion && this.ColorUtilsCompanion == viewportHint.ColorUtilsCompanion;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/paging/ViewportHint$Initial;", "Landroidx/paging/ViewportHint;", "", "p0", "p1", "p2", "p3", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 4, 2})
    public static final class Initial extends ViewportHint {
        public Initial(int i, int i2, int i3, int i4) {
            super(i, i2, i3, i4, null);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ViewportHint.Initial(\n            |    presentedItemsBefore=");
            sb.append(getFlutterError());
            sb.append(",\n            |    presentedItemsAfter=");
            sb.append(getIsEnabledMessage());
            sb.append(",\n            |    originalPageOffsetFirst=");
            sb.append(getIsEnabledMessageCompanion());
            sb.append(",\n            |    originalPageOffsetLast=");
            sb.append(getColorUtilsCompanion());
            sb.append(",\n            |)");
            return StringsKt.trimMargin$default(sb.toString(), null, 1, null);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010"}, d2 = {"Landroidx/paging/ViewportHint$Access;", "Landroidx/paging/ViewportHint;", "", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(IIIIII)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion", "ColorUtils", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 4, 2})
    public static final class Access extends ViewportHint {
        private final int ColorUtils;
        private final int ColorUtilsCompanion;

        public Access(int i, int i2, int i3, int i4, int i5, int i6) {
            super(i3, i4, i5, i6, null);
            this.ColorUtils = i;
            this.ColorUtilsCompanion = i2;
        }

        @Override // androidx.paging.ViewportHint
        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Access)) {
                return false;
            }
            Access access = (Access) p0;
            return this.ColorUtils == access.ColorUtils && this.ColorUtilsCompanion == access.ColorUtilsCompanion && getFlutterError() == access.getFlutterError() && getIsEnabledMessage() == access.getIsEnabledMessage() && getIsEnabledMessageCompanion() == access.getIsEnabledMessageCompanion() && getColorUtilsCompanion() == access.getColorUtilsCompanion();
        }

        @Override // androidx.paging.ViewportHint
        public final int hashCode() {
            return super.hashCode() + this.ColorUtils + this.ColorUtilsCompanion;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ViewportHint.Access(\n            |    pageOffset=");
            sb.append(this.ColorUtils);
            sb.append(",\n            |    indexInPage=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(",\n            |    presentedItemsBefore=");
            sb.append(getFlutterError());
            sb.append(",\n            |    presentedItemsAfter=");
            sb.append(getIsEnabledMessage());
            sb.append(",\n            |    originalPageOffsetFirst=");
            sb.append(getIsEnabledMessageCompanion());
            sb.append(",\n            |    originalPageOffsetLast=");
            sb.append(getColorUtilsCompanion());
            sb.append(",\n            |)");
            return StringsKt.trimMargin$default(sb.toString(), null, 1, null);
        }

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public int hashCode() {
        return this.FlutterError + this.IsEnabledMessage + this.IsEnabledMessageCompanion + this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
