package br.com.xp.dynamic.presentation.adapter;

import androidx.recyclerview.widget.DiffUtil;
import br.com.xp.dynamic.data.model.SimpleVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/SimpleVOItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "<init>", "()V", "oldItem", "newItem", "", "areItemsTheSame", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/data/model/SimpleVO;)Z", "areContentsTheSame"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleVOItemCallback extends DiffUtil.ItemCallback<SimpleVO> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final SimpleVOItemCallback INSTANCE = new SimpleVOItemCallback();
    private static int IsEnabledMessage;

    private SimpleVOItemCallback() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* bridge */ /* synthetic */ boolean areContentsTheSame(SimpleVO simpleVO, SimpleVO simpleVO2) {
        boolean zAreContentsTheSame2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        SimpleVO simpleVO3 = simpleVO;
        SimpleVO simpleVO4 = simpleVO2;
        if (i2 % 2 == 0) {
            zAreContentsTheSame2 = areContentsTheSame2(simpleVO3, simpleVO4);
            int i3 = 95 / 0;
        } else {
            zAreContentsTheSame2 = areContentsTheSame2(simpleVO3, simpleVO4);
        }
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zAreContentsTheSame2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* bridge */ /* synthetic */ boolean areItemsTheSame(SimpleVO simpleVO, SimpleVO simpleVO2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zAreItemsTheSame2 = areItemsTheSame2(simpleVO, simpleVO2);
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zAreItemsTheSame2;
    }

    /* JADX INFO: renamed from: areItemsTheSame */
    public final boolean areItemsTheSame2(SimpleVO oldItem, SimpleVO newItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(oldItem, "");
        Intrinsics.checkNotNullParameter(newItem, "");
        try {
            boolean zAreEqual = Intrinsics.areEqual(oldItem.getKey(), newItem.getKey());
            int i4 = FlutterError + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return zAreEqual;
            }
            throw null;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0051  */
    /* JADX INFO: renamed from: areContentsTheSame */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean areContentsTheSame2(br.com.xp.dynamic.data.model.SimpleVO r5, br.com.xp.dynamic.data.model.SimpleVO r6) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xp.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError
            int r2 = r2 + 109
            int r3 = r2 % 128
            br.com.xp.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessage = r3
            int r2 = r2 % r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r5.getTitle()
            java.lang.String r2 = r6.getTitle()
            r3 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r0, r2, r3)
            if (r0 != 0) goto L2e
            int r5 = br.com.xp.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError
            int r5 = r5 + 95
            int r6 = r5 % 128
            br.com.xp.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessage = r6
            int r5 = r5 % r1
            r5 = 0
            return r5
        L2e:
            java.lang.Object r5 = r5.getValue()
            java.lang.Object r6 = r6.getValue()
            boolean r0 = r5 instanceof java.util.AbstractMap
            if (r0 == 0) goto L51
            int r0 = br.com.xp.dynamic.presentation.adapter.SimpleVOItemCallback.IsEnabledMessage
            int r0 = r0 + 27
            int r2 = r0 % 128
            br.com.xp.dynamic.presentation.adapter.SimpleVOItemCallback.FlutterError = r2
            int r0 = r0 % r1
            if (r0 == 0) goto L4a
            boolean r0 = r6 instanceof java.util.AbstractMap
            if (r0 != 0) goto L56
            goto L51
        L4a:
            boolean r5 = r6 instanceof java.util.AbstractMap
            r5 = 0
            r5.hashCode()
            throw r5
        L51:
            boolean r0 = r5 instanceof br.com.xp.dynamic.domain.DynamicComparable
            r0 = r0 ^ r3
            if (r0 == 0) goto L5b
        L56:
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            goto L61
        L5b:
            br.com.xp.dynamic.domain.DynamicComparable r5 = (br.com.xp.dynamic.domain.DynamicComparable) r5
            boolean r5 = r5.contentEquals(r6)
        L61:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.SimpleVOItemCallback.areContentsTheSame2(br.com.xp.dynamic.data.model.SimpleVO, br.com.xp.dynamic.data.model.SimpleVO):boolean");
    }

    static {
        int i = ColorUtilsCompanion + 9;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
