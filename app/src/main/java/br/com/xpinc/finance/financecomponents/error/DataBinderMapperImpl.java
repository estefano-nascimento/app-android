package br.com.xpinc.finance.financecomponents.error;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.databinding.DataBinderMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        int i = FlutterError + 93;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r2 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.IsEnabledMessageCompanion + 33;
        br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if ((r2 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        if (r7 != 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r7 != 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if ("layout/error_view_0".equals(r1) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        return new br.com.xpinc.finance.financecomponents.error.databinding.ErrorViewBindingImpl(r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        r5 = new java.lang.StringBuilder("The tag for error_view is invalid. Received: ");
        r5.append(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        throw new java.lang.IllegalArgumentException(r5.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
        if (r1 != null) goto L11;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r5, android.view.View r6, int r7) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            android.util.SparseIntArray r1 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtils
            int r7 = r1.get(r7)
            if (r7 <= 0) goto L6b
            int r1 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r6.getTag()
            r2 = 74
            int r2 = r2 / 0
            if (r1 == 0) goto L63
            goto L30
        L2a:
            java.lang.Object r1 = r6.getTag()
            if (r1 == 0) goto L63
        L30:
            int r2 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r2 = r2 + 33
            int r3 = r2 % 128
            br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            if (r2 != 0) goto L3f
            if (r7 != r3) goto L6b
            goto L41
        L3f:
            if (r7 != r3) goto L6b
        L41:
            java.lang.String r7 = "layout/error_view_0"
            boolean r7 = r7.equals(r1)
            if (r7 == 0) goto L4f
            br.com.xpinc.finance.financecomponents.error.databinding.ErrorViewBindingImpl r7 = new br.com.xpinc.finance.financecomponents.error.databinding.ErrorViewBindingImpl
            r7.<init>(r5, r6)
            return r7
        L4f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "The tag for error_view is invalid. Received: "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L63:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "view must have a tag"
            r5.<init>(r6)
            throw r5
        L6b:
            int r5 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r5 = r5 + 35
            int r6 = r5 % 128
            br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion = r6
            int r5 = r5 % r0
            r6 = 0
            if (r5 == 0) goto L78
            return r6
        L78:
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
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
            int r0 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion
            int r0 = r0 + 23
            int r1 = r0 % 128
            br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.IsEnabledMessageCompanion = r1
            int r0 = r0 % r5
            r2 = 0
            if (r0 != 0) goto L53
            if (r6 == 0) goto L52
            int r1 = r1 + 107
            int r0 = r1 % 128
            br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion = r0
            int r1 = r1 % r5
            r0 = 0
            if (r1 != 0) goto L22
            int r1 = r6.length
            r3 = 39
            int r3 = r3 / r0
            if (r1 == 0) goto L52
            goto L25
        L22:
            int r1 = r6.length
            if (r1 == 0) goto L52
        L25:
            android.util.SparseIntArray r1 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtils
            int r7 = r1.get(r7)
            if (r7 <= 0) goto L52
            int r7 = br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.IsEnabledMessageCompanion
            r1 = 1
            int r7 = r7 + r1
            int r3 = r7 % 128
            br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.ColorUtilsCompanion = r3
            int r7 = r7 % r5
            if (r7 != 0) goto L41
            r5 = r6[r1]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L4a
            goto L52
        L41:
            r5 = r6[r0]
            java.lang.Object r5 = r5.getTag()
            if (r5 == 0) goto L4a
            goto L52
        L4a:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "view must have a tag"
            r5.<init>(r6)
            throw r5
        L52:
            return r2
        L53:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (str == null || (num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str)) == null) {
            return 0;
        }
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            InnerBrLookup.IsEnabledMessage.get(i);
            throw null;
        }
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i4 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        static final SparseArray<String> IsEnabledMessage;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            int i = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            IsEnabledMessageCompanion = map;
            map.put("layout/error_view_0", Integer.valueOf(R.layout.FlutterError));
            int i = ColorUtils + 69;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
