package br.com.xpinc.global.security.antifraud;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.databinding.DataBinderMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = ColorUtils + 11;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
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
            int r0 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.ColorUtilsCompanion
            int r0 = r0 + 45
            int r1 = r0 % 128
            br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.FlutterError = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L1b
            android.util.SparseIntArray r0 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r5 = r0.get(r5)
            r0 = 92
            int r0 = r0 / 0
            if (r5 <= 0) goto L32
            goto L23
        L1b:
            android.util.SparseIntArray r0 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.IsEnabledMessageCompanion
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
            int r4 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.FlutterError
            int r4 = r4 + 69
            int r5 = r4 % 128
            br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.ColorUtilsCompanion = r5
            int r4 = r4 % r3
            r3 = 0
            if (r4 == 0) goto L3f
            return r3
        L3f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r4, android.view.View[] r5, int r6) {
        /*
            r3 = this;
            r4 = 2
            int r0 = r4 % r4
            int r0 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.FlutterError
            int r0 = r0 + 107
            int r1 = r0 % 128
            br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.ColorUtilsCompanion = r1
            int r0 = r0 % r4
            if (r5 == 0) goto L47
            int r0 = r1 + 119
            int r2 = r0 % 128
            br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.FlutterError = r2
            int r0 = r0 % r4
            int r0 = r5.length
            if (r0 == 0) goto L47
            int r1 = r1 + 45
            int r0 = r1 % 128
            br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.FlutterError = r0
            int r1 = r1 % r4
            r0 = 0
            if (r1 == 0) goto L2e
            android.util.SparseIntArray r1 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r6 = r1.get(r6)
            r1 = 19
            int r1 = r1 / r0
            if (r6 <= 0) goto L47
            goto L36
        L2e:
            android.util.SparseIntArray r1 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r6 = r1.get(r6)
            if (r6 <= 0) goto L47
        L36:
            r5 = r5[r0]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L3f
            goto L47
        L3f:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L47:
            int r5 = br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.ColorUtilsCompanion
            int r5 = r5 + 51
            int r6 = r5 % 128
            br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.FlutterError = r6
            int r5 = r5 % r4
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.global.security.antifraud.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = FlutterError + 123;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.ColorUtilsCompanion.get(i);
            throw null;
        }
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(13);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.legacy.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.sse.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.bindingadapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.core.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 65;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 96 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        static final SparseArray<String> ColorUtilsCompanion;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(2);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "viewmodel");
            int i = IsEnabledMessageCompanion + 23;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessage + 19;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
