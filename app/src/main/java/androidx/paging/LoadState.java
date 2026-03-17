package androidx.paging;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f"}, d2 = {"Landroidx/paging/LoadState;", "", "", "p0", "<init>", "(Z)V", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "()Z", "Error", "Loading", "NotLoading", "Landroidx/paging/LoadState$NotLoading;", "Landroidx/paging/LoadState$Loading;", "Landroidx/paging/LoadState$Error;"}, k = 1, mv = {1, 4, 2})
public abstract class LoadState {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    private LoadState(boolean z) {
        this.ColorUtilsCompanion = z;
    }

    public /* synthetic */ LoadState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/LoadState$NotLoading;", "Landroidx/paging/LoadState;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 4, 2})
    public static final class NotLoading extends LoadState {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final NotLoading FlutterError = new NotLoading(true);
        private static final NotLoading IsEnabledMessage = new NotLoading(false);

        public NotLoading(boolean z) {
            super(z, null);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NotLoading(endOfPaginationReached=");
            sb.append(getColorUtilsCompanion());
            sb.append(')');
            return sb.toString();
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof NotLoading) && getColorUtilsCompanion() == ((NotLoading) p0).getColorUtilsCompanion();
        }

        public final int hashCode() {
            return UByte$$ExternalSyntheticBackport0.m(getColorUtilsCompanion());
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\b"}, d2 = {"Landroidx/paging/LoadState$NotLoading$Companion;", "", "<init>", "()V", "Landroidx/paging/LoadState$NotLoading;", "FlutterError", "Landroidx/paging/LoadState$NotLoading;", "IsEnabledMessageCompanion", "()Landroidx/paging/LoadState$NotLoading;", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {1, 4, 2})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static NotLoading IsEnabledMessageCompanion() {
                return NotLoading.FlutterError;
            }

            public static NotLoading IsEnabledMessage() {
                return NotLoading.IsEnabledMessage;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/paging/LoadState$Loading;", "Landroidx/paging/LoadState;", "<init>", "()V", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 4, 2})
    public static final class Loading extends LoadState {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(false, null);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Loading(endOfPaginationReached=");
            sb.append(getColorUtilsCompanion());
            sb.append(')');
            return sb.toString();
        }

        public final boolean equals(Object p0) {
            return (p0 instanceof Loading) && getColorUtilsCompanion() == ((Loading) p0).getColorUtilsCompanion();
        }

        public final int hashCode() {
            return UByte$$ExternalSyntheticBackport0.m(getColorUtilsCompanion());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/paging/LoadState$Error;", "Landroidx/paging/LoadState;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/Throwable;", "ColorUtilsCompanion"}, k = 1, mv = {1, 4, 2})
    public static final class Error extends LoadState {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Throwable ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(Throwable th) {
            super(false, null);
            Intrinsics.checkNotNullParameter(th, "");
            this.ColorUtilsCompanion = th;
        }

        public final boolean equals(Object p0) {
            if (p0 instanceof Error) {
                Error error = (Error) p0;
                if (getColorUtilsCompanion() == error.getColorUtilsCompanion() && Intrinsics.areEqual(this.ColorUtilsCompanion, error.ColorUtilsCompanion)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return UByte$$ExternalSyntheticBackport0.m(getColorUtilsCompanion()) + this.ColorUtilsCompanion.hashCode();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Error(endOfPaginationReached=");
            sb.append(getColorUtilsCompanion());
            sb.append(", error=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
