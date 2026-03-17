package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.LoadStates;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u001a\u0010\u0014\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a"}, d2 = {"Landroidx/paging/CombinedLoadStates;", "", "Landroidx/paging/LoadState;", "p0", "p1", "p2", "Landroidx/paging/LoadStates;", "p3", "p4", "<init>", "(Landroidx/paging/LoadState;Landroidx/paging/LoadState;Landroidx/paging/LoadState;Landroidx/paging/LoadStates;Landroidx/paging/LoadStates;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/paging/LoadState;", "IsEnabledMessage", "()Landroidx/paging/LoadState;", "IsEnabledMessageCompanion", "Landroidx/paging/LoadStates;", "()Landroidx/paging/LoadStates;", "ColorUtils", "FlutterError", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {1, 4, 2})
public final class CombinedLoadStates {
    private static final CombinedLoadStates ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LoadState IsEnabledMessageCompanion;
    private final LoadState FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final LoadStates ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final LoadStates ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LoadState IsEnabledMessage;

    public CombinedLoadStates(LoadState loadState, LoadState loadState2, LoadState loadState3, LoadStates loadStates, LoadStates loadStates2) {
        Intrinsics.checkNotNullParameter(loadState, "");
        Intrinsics.checkNotNullParameter(loadState2, "");
        Intrinsics.checkNotNullParameter(loadState3, "");
        Intrinsics.checkNotNullParameter(loadStates, "");
        this.IsEnabledMessage = loadState;
        this.FlutterError = loadState2;
        this.IsEnabledMessageCompanion = loadState3;
        this.ColorUtilsCompanion = loadStates;
        this.ColorUtils = loadStates2;
    }

    public /* synthetic */ CombinedLoadStates(LoadState loadState, LoadState loadState2, LoadState loadState3, LoadStates loadStates, LoadStates loadStates2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(loadState, loadState2, loadState3, loadStates, (i & 16) != 0 ? null : loadStates2);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), p0 != null ? p0.getClass() : null)) {
            return false;
        }
        if (p0 != null) {
            CombinedLoadStates combinedLoadStates = (CombinedLoadStates) p0;
            return ((Intrinsics.areEqual(this.IsEnabledMessage, combinedLoadStates.IsEnabledMessage) ^ true) || (Intrinsics.areEqual(this.FlutterError, combinedLoadStates.FlutterError) ^ true) || (Intrinsics.areEqual(this.IsEnabledMessageCompanion, combinedLoadStates.IsEnabledMessageCompanion) ^ true) || (Intrinsics.areEqual(this.ColorUtilsCompanion, combinedLoadStates.ColorUtilsCompanion) ^ true) || (Intrinsics.areEqual(this.ColorUtils, combinedLoadStates.ColorUtils) ^ true)) ? false : true;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.CombinedLoadStates");
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iHashCode2 = this.FlutterError.hashCode();
        int iHashCode3 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode4 = this.ColorUtilsCompanion.hashCode();
        LoadStates loadStates = this.ColorUtils;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (loadStates != null ? loadStates.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CombinedLoadStates(refresh=");
        sb.append(this.IsEnabledMessage);
        sb.append(", prepend=");
        sb.append(this.FlutterError);
        sb.append(", append=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", source=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", mediator=");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    static {
        LoadState.NotLoading.Companion companion = LoadState.NotLoading.INSTANCE;
        LoadState.NotLoading notLoadingIsEnabledMessage = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
        LoadState.NotLoading notLoadingIsEnabledMessage2 = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadState.NotLoading.Companion companion3 = LoadState.NotLoading.INSTANCE;
        LoadState.NotLoading notLoadingIsEnabledMessage3 = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadStates.Companion companion4 = LoadStates.INSTANCE;
        ColorUtils = new CombinedLoadStates(notLoadingIsEnabledMessage, notLoadingIsEnabledMessage2, notLoadingIsEnabledMessage3, LoadStates.Companion.ColorUtilsCompanion(), null, 16, null);
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final LoadStates getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LoadState getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final LoadState getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final LoadStates getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final LoadState getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
