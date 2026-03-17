package br.com.xpinc.finance.financecomponents.otp;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.financecomponents.otp.databinding.BottomSheetOtpWarningBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(1);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtils, 1);
        int i = FlutterError + 7;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 84 / 0;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = ColorUtils.get(i);
        if (i5 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i5 != 1) {
            return null;
        }
        if (!"layout/bottom_sheet_otp_warning_0".equals(tag)) {
            StringBuilder sb = new StringBuilder("The tag for bottom_sheet_otp_warning is invalid. Received: ");
            sb.append(tag);
            throw new IllegalArgumentException(sb.toString());
        }
        BottomSheetOtpWarningBindingImpl bottomSheetOtpWarningBindingImpl = new BottomSheetOtpWarningBindingImpl(dataBindingComponent, view);
        int i6 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return bottomSheetOtpWarningBindingImpl;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr != null && viewArr.length != 0) {
            int i6 = i3 + 59;
            ColorUtilsCompanion = i6 % 128;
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
            int r1 = br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r2 = r1 + 83
            int r3 = r2 % 128
            br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L14
            if (r5 != 0) goto L12
            goto L16
        L12:
            r3 = 1
            goto L1e
        L14:
            if (r5 != 0) goto L1e
        L16:
            int r1 = r1 + 125
            int r5 = r1 % 128
            br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl.ColorUtilsCompanion = r5
            int r1 = r1 % r0
            return r3
        L1e:
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl.InnerLayoutIdLookup.IsEnabledMessageCompanion
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L2c
            int r3 = r5.intValue()
        L2c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl.getLayoutId(java.lang.String):int");
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        if (i4 == 0) {
            int i5 = 98 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(5);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewmodel");
            sparseArray.put(4, "vm");
            int i = ColorUtilsCompanion + 13;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(1);
            IsEnabledMessageCompanion = map;
            map.put("layout/bottom_sheet_otp_warning_0", Integer.valueOf(R.layout.ColorUtils));
            int i = ColorUtils + 103;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }
}
