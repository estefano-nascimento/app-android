package androidx.paging;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017"}, d2 = {"Landroidx/paging/GenerationalViewportHint;", "", "", "p0", "Landroidx/paging/ViewportHint;", "p1", "<init>", "(ILandroidx/paging/ViewportHint;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroidx/paging/LoadType;", "IsEnabledMessage", "(Landroidx/paging/LoadType;)I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessageCompanion", "Landroidx/paging/ViewportHint;", "()Landroidx/paging/ViewportHint;"}, k = 1, mv = {1, 4, 2})
public final /* data */ class GenerationalViewportHint {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    private final ViewportHint IsEnabledMessage;

    public GenerationalViewportHint(int i, ViewportHint viewportHint) {
        Intrinsics.checkNotNullParameter(viewportHint, "");
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = viewportHint;
    }

    public final int IsEnabledMessage(LoadType p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException("Cannot get presentedItems for loadType: REFRESH");
        }
        if (i == 2) {
            return this.IsEnabledMessage.getFlutterError();
        }
        if (i == 3) {
            return this.IsEnabledMessage.getIsEnabledMessage();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GenerationalViewportHint(IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int i = this.IsEnabledMessageCompanion;
        ViewportHint viewportHint = this.IsEnabledMessage;
        return (i * 31) + (viewportHint != null ? viewportHint.hashCode() : 0);
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final ViewportHint getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof GenerationalViewportHint)) {
            return false;
        }
        GenerationalViewportHint generationalViewportHint = (GenerationalViewportHint) p0;
        return this.IsEnabledMessageCompanion == generationalViewportHint.IsEnabledMessageCompanion && Intrinsics.areEqual(this.IsEnabledMessage, generationalViewportHint.IsEnabledMessage);
    }
}
