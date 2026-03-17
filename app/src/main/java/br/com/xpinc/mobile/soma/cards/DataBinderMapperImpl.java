package br.com.xpinc.mobile.soma.cards;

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
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final SparseIntArray FlutterError = new SparseIntArray(0);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessage + 55;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (r3.getTag() != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r3.getTag() != null) goto L14;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            r2 = 2
            int r0 = r2 % r2
            android.util.SparseIntArray r0 = br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.FlutterError
            int r4 = r0.get(r4)
            if (r4 <= 0) goto L2f
            int r4 = br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.ColorUtilsCompanion
            int r4 = r4 + 27
            int r0 = r4 % 128
            br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.IsEnabledMessageCompanion = r0
            int r4 = r4 % r2
            if (r4 == 0) goto L20
            java.lang.Object r3 = r3.getTag()
            r4 = 3
            int r4 = r4 / 0
            if (r3 == 0) goto L27
            goto L2f
        L20:
            java.lang.Object r3 = r3.getTag()
            if (r3 == 0) goto L27
            goto L2f
        L27:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "view must have a tag"
            r2.<init>(r3)
            throw r2
        L2f:
            int r3 = br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.ColorUtilsCompanion
            int r3 = r3 + 91
            int r4 = r3 % 128
            br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.IsEnabledMessageCompanion = r4
            int r3 = r3 % r2
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 54 / 0;
            if (viewArr == null) {
                return null;
            }
        } else if (viewArr == null) {
            return null;
        }
        if (viewArr.length == 0 || FlutterError.get(i) <= 0) {
            return null;
        }
        int i5 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            if (viewArr[1].getTag() != null) {
                return null;
            }
        } else if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r6 == null) goto L7;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getLayoutId(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.ColorUtilsCompanion
            int r2 = r1 + 87
            int r3 = r2 % 128
            br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L13
            if (r6 != 0) goto L20
            goto L15
        L13:
            if (r6 != 0) goto L1f
        L15:
            int r1 = r1 + r4
            int r6 = r1 % 128
            br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L1e
            return r4
        L1e:
            return r3
        L1f:
            r4 = r3
        L20:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.InnerLayoutIdLookup.FlutterError
            java.lang.Object r6 = r1.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L4b
            int r1 = br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            int r6 = r6.intValue()
            if (r1 != 0) goto L3c
            r1 = 48
            int r1 = r1 / r3
        L3c:
            r4 = r6
            int r6 = br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.ColorUtilsCompanion
            int r6 = r6 + 63
            int r1 = r6 % 128
            br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L4b
            r6 = 5
            int r6 = r6 % 3
        L4b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            InnerBrLookup.FlutterError.get(i);
            throw null;
        }
        String str = InnerBrLookup.FlutterError.get(i);
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtils + 105;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtilsCompanion = 1;
        static final HashMap<String, Integer> FlutterError = new HashMap<>(0);
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
