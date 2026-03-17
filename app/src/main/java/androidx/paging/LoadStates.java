package androidx.paging;

import androidx.paging.LoadState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\f\u0010\u0018"}, d2 = {"Landroidx/paging/LoadStates;", "", "Landroidx/paging/LoadState;", "p0", "p1", "p2", "<init>", "(Landroidx/paging/LoadState;Landroidx/paging/LoadState;Landroidx/paging/LoadState;)V", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/paging/LoadType;", "IsEnabledMessage", "(Landroidx/paging/LoadType;)Landroidx/paging/LoadState;", "", "hashCode", "()I", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)Landroidx/paging/LoadStates;", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/paging/LoadState;", "ColorUtilsCompanion", "()Landroidx/paging/LoadState;", "IsEnabledMessageCompanion", "FlutterError", "Companion"}, k = 1, mv = {1, 4, 2})
public final /* data */ class LoadStates {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LoadStates IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LoadState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LoadState ColorUtils;
    private final LoadState FlutterError;

    public LoadStates(LoadState loadState, LoadState loadState2, LoadState loadState3) {
        Intrinsics.checkNotNullParameter(loadState, "");
        Intrinsics.checkNotNullParameter(loadState2, "");
        Intrinsics.checkNotNullParameter(loadState3, "");
        this.FlutterError = loadState;
        this.ColorUtils = loadState2;
        this.IsEnabledMessageCompanion = loadState3;
    }

    public final LoadStates IsEnabledMessage(LoadType p0, LoadState p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i == 1) {
            return ColorUtils(this, null, null, p1, 3);
        }
        if (i == 2) {
            return ColorUtils(this, null, p1, null, 5);
        }
        if (i == 3) {
            return ColorUtils(this, p1, null, null, 6);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final LoadState IsEnabledMessage(LoadType p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = WhenMappings.$EnumSwitchMapping$1[p0.ordinal()];
        if (i == 1) {
            return this.FlutterError;
        }
        if (i == 2) {
            return this.IsEnabledMessageCompanion;
        }
        if (i == 3) {
            return this.ColorUtils;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/paging/LoadStates$Companion;", "", "<init>", "()V", "Landroidx/paging/LoadStates;", "IsEnabledMessage", "Landroidx/paging/LoadStates;", "ColorUtilsCompanion", "()Landroidx/paging/LoadStates;", "FlutterError"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static LoadStates ColorUtilsCompanion() {
            return LoadStates.IsEnabledMessage;
        }
    }

    static {
        LoadState.NotLoading.Companion companion = LoadState.NotLoading.INSTANCE;
        LoadState.NotLoading notLoadingIsEnabledMessage = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
        LoadState.NotLoading notLoadingIsEnabledMessage2 = LoadState.NotLoading.Companion.IsEnabledMessage();
        LoadState.NotLoading.Companion companion3 = LoadState.NotLoading.INSTANCE;
        IsEnabledMessage = new LoadStates(notLoadingIsEnabledMessage, notLoadingIsEnabledMessage2, LoadState.NotLoading.Companion.IsEnabledMessage());
    }

    private static /* synthetic */ LoadStates ColorUtils(LoadStates loadStates, LoadState loadState, LoadState loadState2, LoadState loadState3, int i) {
        if ((i & 1) != 0) {
            loadState = loadStates.FlutterError;
        }
        if ((i & 2) != 0) {
            loadState2 = loadStates.ColorUtils;
        }
        if ((i & 4) != 0) {
            loadState3 = loadStates.IsEnabledMessageCompanion;
        }
        Intrinsics.checkNotNullParameter(loadState, "");
        Intrinsics.checkNotNullParameter(loadState2, "");
        Intrinsics.checkNotNullParameter(loadState3, "");
        return new LoadStates(loadState, loadState2, loadState3);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoadStates(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        LoadState loadState = this.FlutterError;
        int iHashCode = loadState != null ? loadState.hashCode() : 0;
        LoadState loadState2 = this.ColorUtils;
        int iHashCode2 = loadState2 != null ? loadState2.hashCode() : 0;
        LoadState loadState3 = this.IsEnabledMessageCompanion;
        return (((iHashCode * 31) + iHashCode2) * 31) + (loadState3 != null ? loadState3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final LoadState getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final LoadState getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LoadState getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LoadType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LoadType.APPEND.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.REFRESH.ordinal()] = 3;
            int[] iArr2 = new int[LoadType.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[LoadType.REFRESH.ordinal()] = 1;
            iArr2[LoadType.APPEND.ordinal()] = 2;
            iArr2[LoadType.PREPEND.ordinal()] = 3;
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof LoadStates)) {
            return false;
        }
        LoadStates loadStates = (LoadStates) p0;
        return Intrinsics.areEqual(this.FlutterError, loadStates.FlutterError) && Intrinsics.areEqual(this.ColorUtils, loadStates.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, loadStates.IsEnabledMessageCompanion);
    }
}
