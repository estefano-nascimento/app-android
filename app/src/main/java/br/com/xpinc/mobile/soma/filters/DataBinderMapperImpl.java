package br.com.xpinc.mobile.soma.filters;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils = new SparseIntArray(0);
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r3, android.view.View r4, int r5) {
        /*
            r2 = this;
            r3 = 2
            int r0 = r3 % r3
            int r0 = br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl.FlutterError
            int r0 = r0 + 99
            int r1 = r0 % 128
            br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl.IsEnabledMessage = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L1b
            android.util.SparseIntArray r0 = br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl.ColorUtils
            int r5 = r0.get(r5)
            r0 = 55
            int r0 = r0 / 0
            if (r5 <= 0) goto L32
            goto L23
        L1b:
            android.util.SparseIntArray r0 = br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl.ColorUtils
            int r5 = r0.get(r5)
            if (r5 <= 0) goto L32
        L23:
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L2a
            goto L32
        L2a:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L32:
            int r4 = br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl.FlutterError
            int r4 = r4 + 23
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl.IsEnabledMessage = r5
            int r4 = r4 % r3
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 53;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (viewArr != null && viewArr.length != 0) {
            int i6 = i4 + 63;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                if (ColorUtils.get(i) > 0 && viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            } else {
                ColorUtils.get(i);
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (str == null) {
            int i5 = i3 + 121;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num == null) {
            return 0;
        }
        int i7 = IsEnabledMessage + 29;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 85;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            InnerBrLookup.IsEnabledMessageCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i4 = IsEnabledMessage + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 71 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtils + 91;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 96 / 0;
            }
        }
    }
}
