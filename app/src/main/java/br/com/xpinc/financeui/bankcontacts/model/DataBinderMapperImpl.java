package br.com.xpinc.financeui.bankcontacts.model;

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
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        int i = FlutterError + 45;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        if (r4.getTag() != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0027, code lost:
    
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
            int r0 = br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r0 = r0 + 55
            int r1 = r0 % 128
            br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.ColorUtilsCompanion = r1
            int r0 = r0 % r3
            android.util.SparseIntArray r0 = br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.INTERNAL_LAYOUT_ID_LOOKUP
            int r5 = r0.get(r5)
            if (r5 <= 0) goto L39
            int r5 = br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r5 = r5 + 7
            int r0 = r5 % 128
            br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.ColorUtilsCompanion = r0
            int r5 = r5 % r3
            if (r5 == 0) goto L2a
            java.lang.Object r4 = r4.getTag()
            r5 = 10
            int r5 = r5 / 0
            if (r4 == 0) goto L31
            goto L39
        L2a:
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L31
            goto L39
        L31:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r4 = "view must have a tag"
            r3.<init>(r4)
            throw r3
        L39:
            int r4 = br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.ColorUtilsCompanion
            int r4 = r4 + 81
            int r5 = r4 % 128
            br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.IsEnabledMessageCompanion = r5
            int r4 = r4 % r3
            r3 = 0
            if (r4 == 0) goto L46
            return r3
        L46:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr != null) {
            int i6 = i3 + 83;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int length = viewArr.length;
                throw null;
            }
            if (viewArr.length != 0 && INTERNAL_LAYOUT_ID_LOOKUP.get(i) > 0) {
                int i7 = IsEnabledMessageCompanion + 97;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 63;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.sKeys.get(str);
        if (num == null) {
            return 0;
        }
        int i7 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.sKeys.get(i);
        if (i4 != 0) {
            return str;
        }
        int i5 = 88 / 0;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final SparseArray<String> sKeys;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            int i = ColorUtils + 29;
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
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        static final HashMap<String, Integer> sKeys = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 95 / 0;
            }
        }
    }
}
