package androidx.paging;

import androidx.paging.PageEvent;
import androidx.paging.ViewportHint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\b\b\u0000\u0018\u0000 \u001e*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\u001e\u001fB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\r\u001a\u00020\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014H\u0002¢\u0006\u0004\b\r\u0010\u0016R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b8\u0017@RX\u0096\u000e¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR$\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b8\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0018\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u001bR$\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b8\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001d\u0010\u001b"}, d2 = {"Landroidx/paging/PagePresenter;", "", "T", "Landroidx/paging/NullPaddedList;", "Landroidx/paging/PageEvent$Insert;", "p0", "<init>", "(Landroidx/paging/PageEvent$Insert;)V", "", "Landroidx/paging/ViewportHint$Access;", "IsEnabledMessageCompanion", "(I)Landroidx/paging/ViewportHint$Access;", "Lkotlin/ranges/IntRange;", "ColorUtilsCompanion", "(Lkotlin/ranges/IntRange;)I", "IsEnabledMessage", "(I)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "Landroidx/paging/TransformablePage;", "(Ljava/util/List;)I", "", "FlutterError", "Ljava/util/List;", "I", "()I", "ColorUtils", "ToggleMessage", "Companion", "ProcessPageEventCallback"}, k = 1, mv = {1, 4, 2})
public final class PagePresenter<T> implements NullPaddedList<T> {
    private static final PagePresenter<Object> ColorUtils;
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final List<TransformablePage<T>> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int ColorUtils;
    int IsEnabledMessageCompanion;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0007J'\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\b\u0010\u000e"}, d2 = {"Landroidx/paging/PagePresenter$ProcessPageEventCallback;", "", "", "p0", "p1", "", "ColorUtils", "(II)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroidx/paging/LoadType;", "", "Landroidx/paging/LoadState;", "p2", "(Landroidx/paging/LoadType;ZLandroidx/paging/LoadState;)V"}, k = 1, mv = {1, 4, 2})
    public interface ProcessPageEventCallback {
        void ColorUtils(int p0, int p1);

        void ColorUtilsCompanion(int p0, int p1);

        void ColorUtilsCompanion(LoadType p0, boolean p1, LoadState p2);

        void IsEnabledMessageCompanion(int p0, int p1);
    }

    public PagePresenter(PageEvent.Insert<T> insert) {
        Intrinsics.checkNotNullParameter(insert, "");
        this.IsEnabledMessage = CollectionsKt.toMutableList((Collection) insert.IsEnabledMessageCompanion());
        this.IsEnabledMessageCompanion = ColorUtilsCompanion(insert.IsEnabledMessageCompanion());
        this.ColorUtils = insert.getIsEnabledMessageCompanion();
        this.ColorUtilsCompanion = insert.getIsEnabledMessage();
    }

    @Override // androidx.paging.NullPaddedList
    public final T IsEnabledMessage(int p0) {
        int size = this.IsEnabledMessage.size();
        int i = 0;
        while (i < size) {
            int size2 = this.IsEnabledMessage.get(i).ColorUtils().size();
            if (size2 > p0) {
                break;
            }
            p0 -= size2;
            i++;
        }
        return this.IsEnabledMessage.get(i).ColorUtils().get(p0);
    }

    static int ColorUtilsCompanion(List<TransformablePage<T>> list) {
        Iterator<T> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((TransformablePage) it.next()).ColorUtils().size();
        }
        return size;
    }

    final int ColorUtilsCompanion(IntRange p0) {
        Iterator<TransformablePage<T>> it = this.IsEnabledMessage.iterator();
        int size = 0;
        while (it.hasNext()) {
            TransformablePage<T> next = it.next();
            int[] isEnabledMessage = next.getIsEnabledMessage();
            int length = isEnabledMessage.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (p0.contains(isEnabledMessage[i])) {
                    size += next.ColorUtils().size();
                    it.remove();
                    break;
                }
                i++;
            }
        }
        return size;
    }

    static {
        PageEvent.Insert.Companion companion = PageEvent.Insert.INSTANCE;
        ColorUtils = new PagePresenter<>(PageEvent.Insert.Companion.FlutterError());
    }

    public final ViewportHint.Access IsEnabledMessageCompanion(int p0) {
        IntRange indices;
        int iIntValue = p0 - this.ColorUtils;
        int i = 0;
        while (iIntValue >= this.IsEnabledMessage.get(i).ColorUtils().size() && i < CollectionsKt.getLastIndex(this.IsEnabledMessage)) {
            iIntValue -= this.IsEnabledMessage.get(i).ColorUtils().size();
            i++;
        }
        TransformablePage<T> transformablePage = this.IsEnabledMessage.get(i);
        int i2 = this.ColorUtils;
        int i3 = this.IsEnabledMessageCompanion + i2;
        int i4 = this.ColorUtilsCompanion;
        Integer numMinOrNull = ArraysKt.minOrNull(((TransformablePage) CollectionsKt.first((List) this.IsEnabledMessage)).getIsEnabledMessage());
        Intrinsics.checkNotNull(numMinOrNull);
        int iIntValue2 = numMinOrNull.intValue();
        Integer numMaxOrNull = ArraysKt.maxOrNull(((TransformablePage) CollectionsKt.last((List) this.IsEnabledMessage)).getIsEnabledMessage());
        Intrinsics.checkNotNull(numMaxOrNull);
        int iIntValue3 = numMaxOrNull.intValue();
        int i5 = p0 - i2;
        int i6 = (((i3 + i4) - p0) - i4) - 1;
        int i7 = transformablePage.FlutterError;
        List<Integer> list = transformablePage.IsEnabledMessageCompanion;
        if (list != null && (indices = CollectionsKt.getIndices(list)) != null && indices.contains(iIntValue)) {
            iIntValue = transformablePage.IsEnabledMessageCompanion.get(iIntValue).intValue();
        }
        return new ViewportHint.Access(i7, iIntValue, i5, i6, iIntValue2, iIntValue3);
    }

    @Override // androidx.paging.NullPaddedList
    public final int IsEnabledMessageCompanion() {
        return this.ColorUtils + this.IsEnabledMessageCompanion + this.ColorUtilsCompanion;
    }

    public final String toString() {
        int i = this.IsEnabledMessageCompanion;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(IsEnabledMessage(i2));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
        StringBuilder sb = new StringBuilder("[(");
        sb.append(this.ColorUtils);
        sb.append(" placeholders), ");
        sb.append(strJoinToString$default);
        sb.append(", (");
        sb.append(this.ColorUtilsCompanion);
        sb.append(" placeholders)]");
        return sb.toString();
    }

    @Override // androidx.paging.NullPaddedList
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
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

    @Override // androidx.paging.NullPaddedList
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.paging.NullPaddedList
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
