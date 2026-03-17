package br.com.xpinc.mobile.soma.xpComponents;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.databinding.DataBinderMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = ColorUtilsCompanion + 51;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r4.getTag() != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
    
        if (r4.getTag() != null) goto L14;
     */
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
            int r0 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r0 = r0 + 117
            int r1 = r0 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils = r1
            int r0 = r0 % r3
            android.util.SparseIntArray r0 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessage
            int r5 = r0.get(r5)
            if (r5 <= 0) goto L38
            int r5 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils
            int r5 = r5 + 67
            int r0 = r5 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion = r0
            int r5 = r5 % r3
            if (r5 != 0) goto L29
            java.lang.Object r4 = r4.getTag()
            r5 = 4
            int r5 = r5 / 0
            if (r4 == 0) goto L30
            goto L38
        L29:
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L30
            goto L38
        L30:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L38:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r4 = r4 + 3
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils = r5
            int r4 = r4 % r3
            r3 = 0
            if (r4 != 0) goto L45
            return r3
        L45:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r3, android.view.View[] r4, int r5) {
        /*
            r2 = this;
            r3 = 2
            int r0 = r3 % r3
            int r0 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r0 = r0 + 29
            int r1 = r0 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils = r1
            int r0 = r0 % r3
            r1 = 0
            if (r0 == 0) goto L15
            r0 = 8
            int r0 = r0 / r1
            if (r4 == 0) goto L48
            goto L17
        L15:
            if (r4 == 0) goto L48
        L17:
            int r0 = r4.length
            if (r0 == 0) goto L48
            android.util.SparseIntArray r0 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessage
            int r5 = r0.get(r5)
            if (r5 <= 0) goto L48
            int r5 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r5 = r5 + 117
            int r0 = r5 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils = r0
            int r5 = r5 % r3
            if (r5 == 0) goto L37
            r5 = 1
            r4 = r4[r5]
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L40
            goto L48
        L37:
            r4 = r4[r1]
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L40
            goto L48
        L40:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L48:
            int r4 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils
            int r4 = r4 + 81
            int r5 = r4 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion = r5
            int r4 = r4 % r3
            r3 = 0
            if (r4 == 0) goto L55
            return r3
        L55:
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r5 == null) goto L8;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getLayoutId(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 0
            if (r1 == 0) goto L14
            if (r5 != 0) goto L12
            goto L16
        L12:
            r3 = 1
            goto L2c
        L14:
            if (r5 != 0) goto L2c
        L16:
            int r5 = r2 + 103
            int r1 = r5 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r5 = r5 % r0
            int r2 = r2 + 81
            int r5 = r2 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L27
            return r3
        L27:
            r5 = 0
            r5.hashCode()
            throw r5
        L2c:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.InnerLayoutIdLookup.ColorUtils
            java.lang.Object r5 = r1.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L43
            int r3 = r5.intValue()
            int r5 = br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r5 = r5 + 51
            int r1 = r5 % 128
            br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.ColorUtils = r1
            int r5 = r5 % r0
        L43:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = IsEnabledMessageCompanion + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final SparseArray<String> FlutterError;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtilsCompanion + 17;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 74 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils = new HashMap<>(0);
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
