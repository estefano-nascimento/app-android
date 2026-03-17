package br.com.xpinc.finance.financecomponents.allowlist;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.databinding.DataBinderMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion = new SparseIntArray(0);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessageCompanion + 101;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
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
            int r0 = br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.IsEnabledMessage
            int r0 = r0 + 109
            int r1 = r0 % 128
            br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.FlutterError = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L1a
            android.util.SparseIntArray r0 = br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.ColorUtilsCompanion
            int r5 = r0.get(r5)
            r0 = 4
            int r0 = r0 / 0
            if (r5 <= 0) goto L31
            goto L22
        L1a:
            android.util.SparseIntArray r0 = br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.ColorUtilsCompanion
            int r5 = r0.get(r5)
            if (r5 <= 0) goto L31
        L22:
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L29
            goto L31
        L29:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L31:
            int r4 = br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.IsEnabledMessage
            int r4 = r4 + 121
            int r5 = r4 % 128
            br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.FlutterError = r5
            int r4 = r4 % r3
            r3 = 0
            if (r4 == 0) goto L3e
            return r3
        L3e:
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r5, android.view.View[] r6, int r7) {
        /*
            r4 = this;
            r5 = 2
            int r0 = r5 % r5
            r0 = 0
            if (r6 == 0) goto L45
            int r1 = br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.IsEnabledMessage
            int r2 = r1 + 103
            int r3 = r2 % 128
            br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.FlutterError = r3
            int r2 = r2 % r5
            if (r2 == 0) goto L43
            int r2 = r6.length
            if (r2 == 0) goto L45
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.FlutterError = r2
            int r1 = r1 % r5
            r5 = 0
            if (r1 != 0) goto L2a
            android.util.SparseIntArray r1 = br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.ColorUtilsCompanion
            int r7 = r1.get(r7)
            r1 = 89
            int r1 = r1 / r5
            if (r7 <= 0) goto L45
            goto L32
        L2a:
            android.util.SparseIntArray r1 = br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.ColorUtilsCompanion
            int r7 = r1.get(r7)
            if (r7 <= 0) goto L45
        L32:
            r5 = r6[r5]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L3b
            goto L45
        L3b:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "view must have a tag"
            r5.<init>(r6)
            throw r5
        L43:
            int r5 = r6.length
            throw r0
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int iIntValue = num.intValue();
        int i3 = FlutterError + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        if (i4 == 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            ColorUtilsCompanion = sparseArray;
            sparseArray.put(0, "_all");
            int i = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        static final HashMap<String, Integer> ColorUtilsCompanion = new HashMap<>(0);
        private static int FlutterError = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            int i = FlutterError + 93;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
