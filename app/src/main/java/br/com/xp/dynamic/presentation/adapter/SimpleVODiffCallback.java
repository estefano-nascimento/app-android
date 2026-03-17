package br.com.xp.dynamic.presentation.adapter;

import androidx.recyclerview.widget.DiffUtil;
import br.com.xp.dynamic.data.model.SimpleVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/SimpleVODiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "getOldListSize", "()I", "getNewListSize", "areContentsTheSame", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleVODiffCallback extends DiffUtil.Callback {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<SimpleVO> newList;
    private final List<SimpleVO> oldList;

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleVODiffCallback(List<? extends SimpleVO> list, List<? extends SimpleVO> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.oldList = list;
        this.newList = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        try {
            boolean zAreEqual = Intrinsics.areEqual(this.oldList.get(oldItemPosition).getKey(), this.newList.get(newItemPosition).getKey());
            int i4 = FlutterError + 11;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return zAreEqual;
            }
            throw null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int size = this.oldList.size();
        int i4 = FlutterError + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.newList.size();
        int i4 = FlutterError + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean areContentsTheSame(int r6, int r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r1 = r5.oldList
            int r1 = r1.size()
            r2 = 0
            if (r6 >= r1) goto Lb2
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r1 = r5.newList
            int r1 = r1.size()
            if (r7 >= r1) goto Lb2
            int r1 = br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.IsEnabledMessage
            int r1 = r1 + 17
            int r3 = r1 % 128
            br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.FlutterError = r3
            int r1 = r1 % r0
            r3 = 1
            if (r1 != 0) goto L3f
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r1 = r5.oldList
            java.lang.Object r1 = r1.get(r6)
            br.com.xp.dynamic.data.model.SimpleVO r1 = (br.com.xp.dynamic.data.model.SimpleVO) r1
            java.lang.String r1 = r1.getTitle()
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r4 = r5.newList
            java.lang.Object r4 = r4.get(r7)
            br.com.xp.dynamic.data.model.SimpleVO r4 = (br.com.xp.dynamic.data.model.SimpleVO) r4
            java.lang.String r4 = r4.getTitle()
            boolean r1 = kotlin.text.StringsKt.equals(r1, r4, r2)
            if (r1 != 0) goto L5d
            goto La1
        L3f:
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r1 = r5.oldList
            java.lang.Object r1 = r1.get(r6)
            br.com.xp.dynamic.data.model.SimpleVO r1 = (br.com.xp.dynamic.data.model.SimpleVO) r1
            java.lang.String r1 = r1.getTitle()
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r4 = r5.newList
            java.lang.Object r4 = r4.get(r7)
            br.com.xp.dynamic.data.model.SimpleVO r4 = (br.com.xp.dynamic.data.model.SimpleVO) r4
            java.lang.String r4 = r4.getTitle()
            boolean r1 = kotlin.text.StringsKt.equals(r1, r4, r3)
            if (r1 == 0) goto La1
        L5d:
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r1 = r5.oldList
            java.lang.Object r6 = r1.get(r6)
            br.com.xp.dynamic.data.model.SimpleVO r6 = (br.com.xp.dynamic.data.model.SimpleVO) r6
            java.lang.Object r6 = r6.getValue()
            java.util.List<br.com.xp.dynamic.data.model.SimpleVO> r1 = r5.newList
            java.lang.Object r7 = r1.get(r7)
            br.com.xp.dynamic.data.model.SimpleVO r7 = (br.com.xp.dynamic.data.model.SimpleVO) r7
            java.lang.Object r7 = r7.getValue()
            boolean r1 = r6 instanceof java.util.AbstractMap
            if (r1 == 0) goto L88
            int r1 = br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.FlutterError
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.IsEnabledMessage = r2
            int r1 = r1 % r0
            boolean r1 = r7 instanceof java.util.AbstractMap
            r1 = r1 ^ r3
            if (r1 == r3) goto L88
            goto L9c
        L88:
            boolean r1 = r6 instanceof br.com.xp.dynamic.domain.DynamicComparable
            if (r1 == 0) goto L9c
            int r1 = br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.FlutterError
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.IsEnabledMessage = r2
            int r1 = r1 % r0
            br.com.xp.dynamic.domain.DynamicComparable r6 = (br.com.xp.dynamic.domain.DynamicComparable) r6
            boolean r6 = r6.contentEquals(r7)
            goto La0
        L9c:
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
        La0:
            return r6
        La1:
            int r6 = br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.IsEnabledMessage
            int r6 = r6 + 39
            int r7 = r6 % 128
            br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.FlutterError = r7
            int r6 = r6 % r0
            if (r6 == 0) goto Lad
            return r2
        Lad:
            r6 = 0
            r6.hashCode()
            throw r6
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.SimpleVODiffCallback.areContentsTheSame(int, int):boolean");
    }
}
