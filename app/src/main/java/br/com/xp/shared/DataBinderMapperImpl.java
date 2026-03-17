package br.com.xp.shared;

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
    private static int FlutterError;
    private static final SparseIntArray IsEnabledMessage = new SparseIntArray(0);
    private static int IsEnabledMessageCompanion;

    static {
        int i = ColorUtilsCompanion + 113;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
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
            int r0 = br.com.xp.shared.DataBinderMapperImpl.ColorUtils
            int r0 = r0 + 51
            int r1 = r0 % 128
            br.com.xp.shared.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L1b
            android.util.SparseIntArray r0 = br.com.xp.shared.DataBinderMapperImpl.IsEnabledMessage
            int r5 = r0.get(r5)
            r0 = 62
            int r0 = r0 / 0
            if (r5 <= 0) goto L32
            goto L23
        L1b:
            android.util.SparseIntArray r0 = br.com.xp.shared.DataBinderMapperImpl.IsEnabledMessage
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
            int r4 = br.com.xp.shared.DataBinderMapperImpl.ColorUtils
            int r4 = r4 + 75
            int r5 = r4 % 128
            br.com.xp.shared.DataBinderMapperImpl.IsEnabledMessageCompanion = r5
            int r4 = r4 % r3
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 39;
        int i4 = i3 % 128;
        ColorUtils = i4;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (viewArr != null && viewArr.length != 0) {
            int i5 = i4 + 15;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                IsEnabledMessage.get(i);
                obj.hashCode();
                throw null;
            }
            if (IsEnabledMessage.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        return null;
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
            int r1 = br.com.xp.shared.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xp.shared.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L13
            if (r6 != 0) goto L22
            goto L15
        L13:
            if (r6 != 0) goto L21
        L15:
            int r2 = r2 + 71
            int r6 = r2 % 128
            br.com.xp.shared.DataBinderMapperImpl.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            if (r2 == 0) goto L1f
            goto L20
        L1f:
            r3 = r4
        L20:
            return r3
        L21:
            r3 = r4
        L22:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = br.com.xp.shared.DataBinderMapperImpl.InnerLayoutIdLookup.ColorUtils
            java.lang.Object r6 = r0.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L30
            int r3 = r6.intValue()
        L30:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 17;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i5 = IsEnabledMessageCompanion + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(13);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.notificationcenter.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.legacy.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.mygoalprojection.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.riskgenius.riskgenius.DataBinderMapperImpl());
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "vm");
            int i = IsEnabledMessage + 19;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils = new HashMap<>(0);
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
