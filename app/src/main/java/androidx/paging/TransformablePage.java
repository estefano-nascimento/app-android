package androidx.paging;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\b\u0018\u0000 \u001f*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u001fB\u001f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bB5\u0012\u0006\u0010\u0004\u001a\u00020\t\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\fJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e"}, d2 = {"Landroidx/paging/TransformablePage;", "", "T", "", "p0", "", "p1", "<init>", "(ILjava/util/List;)V", "", "p2", "p3", "([ILjava/util/List;ILjava/util/List;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtils", "()Ljava/util/List;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "I", "FlutterError", "[I", "()[I", "Companion"}, k = 1, mv = {1, 4, 2})
public final /* data */ class TransformablePage<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int[] IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<T> ColorUtilsCompanion;
    final List<Integer> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TransformablePage<Object> ColorUtilsCompanion = new TransformablePage<>(0, CollectionsKt.emptyList());

    /* JADX WARN: Multi-variable type inference failed */
    public TransformablePage(int[] iArr, List<? extends T> list, int i, List<Integer> list2) {
        Intrinsics.checkNotNullParameter(iArr, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = iArr;
        this.ColorUtilsCompanion = list;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = list2;
        if (!(!(iArr.length == 0))) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage".toString());
        }
        if (list2 == null || list2.size() == list.size()) {
            return;
        }
        StringBuilder sb = new StringBuilder("If originalIndices (size = ");
        Intrinsics.checkNotNull(list2);
        sb.append(list2.size());
        sb.append(") is provided, it must be same length as data (size = ");
        sb.append(list.size());
        sb.append(')');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransformablePage(int i, List<? extends T> list) {
        this(new int[]{i}, list, i, null);
        Intrinsics.checkNotNullParameter(list, "");
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), p0 != null ? p0.getClass() : null)) {
            return false;
        }
        if (p0 != null) {
            TransformablePage transformablePage = (TransformablePage) p0;
            return Arrays.equals(this.IsEnabledMessage, transformablePage.IsEnabledMessage) && !(Intrinsics.areEqual(this.ColorUtilsCompanion, transformablePage.ColorUtilsCompanion) ^ true) && this.FlutterError == transformablePage.FlutterError && !(Intrinsics.areEqual(this.IsEnabledMessageCompanion, transformablePage.IsEnabledMessageCompanion) ^ true);
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.TransformablePage<*>");
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.IsEnabledMessage);
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        int i = this.FlutterError;
        List<Integer> list = this.IsEnabledMessageCompanion;
        return (((((iHashCode * 31) + iHashCode2) * 31) + i) * 31) + (list != null ? list.hashCode() : 0);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Landroidx/paging/TransformablePage$Companion;", "", "<init>", "()V", "Landroidx/paging/TransformablePage;", "ColorUtilsCompanion", "Landroidx/paging/TransformablePage;", "()Landroidx/paging/TransformablePage;"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static TransformablePage<Object> ColorUtilsCompanion() {
            return TransformablePage.ColorUtilsCompanion;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransformablePage(IsEnabledMessage=");
        sb.append(Arrays.toString(this.IsEnabledMessage));
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int[] getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    public final List<Integer> ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final List<T> ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
