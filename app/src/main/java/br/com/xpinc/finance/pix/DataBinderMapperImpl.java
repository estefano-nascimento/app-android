package br.com.xpinc.finance.pix;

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
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = ColorUtilsCompanion + 51;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (IsEnabledMessageCompanion.get(i) > 0) {
            int i3 = ColorUtils + 85;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                view.getTag();
                obj.hashCode();
                throw null;
            }
            if (view.getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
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
            int r0 = br.com.xpinc.finance.pix.DataBinderMapperImpl.FlutterError
            int r1 = r0 + 97
            int r2 = r1 % 128
            br.com.xpinc.finance.pix.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r4
            r1 = 0
            if (r5 == 0) goto L4c
            int r0 = r0 + 111
            int r2 = r0 % 128
            br.com.xpinc.finance.pix.DataBinderMapperImpl.ColorUtils = r2
            int r0 = r0 % r4
            if (r0 == 0) goto L4a
            int r0 = r5.length
            if (r0 == 0) goto L4c
            int r2 = r2 + 27
            int r0 = r2 % 128
            br.com.xpinc.finance.pix.DataBinderMapperImpl.FlutterError = r0
            int r2 = r2 % r4
            r4 = 0
            if (r2 == 0) goto L31
            android.util.SparseIntArray r0 = br.com.xpinc.finance.pix.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r6 = r0.get(r6)
            r0 = 28
            int r0 = r0 / r4
            if (r6 <= 0) goto L4c
            goto L39
        L31:
            android.util.SparseIntArray r0 = br.com.xpinc.finance.pix.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r6 = r0.get(r6)
            if (r6 <= 0) goto L4c
        L39:
            r4 = r5[r4]
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L42
            goto L4c
        L42:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L4a:
            int r4 = r5.length
            throw r1
        L4c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.pix.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0 ? str != null : str != null) {
            Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i4 = i2 + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i5 = ColorUtils + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(17);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.extensions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_charge.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_receipts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.selectkeytype.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.withdraw.DataBinderMapperImpl());
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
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
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(6);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "activityVM");
            sparseArray.put(2, "description");
            sparseArray.put(3, "title");
            sparseArray.put(4, "viewmodel");
            sparseArray.put(5, "vm");
            int i = ColorUtils + 27;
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
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = FlutterError + 113;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
