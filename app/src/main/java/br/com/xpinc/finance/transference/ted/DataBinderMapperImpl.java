package br.com.xpinc.finance.transference.ted;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.ted.databinding.ActivityTransferenceUsingAgencyAndAccountBindingImpl;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceDataBindingImpl;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBindingImpl;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepSelectTransferenceBankBindingImpl;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepTransferenceSummaryBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        IsEnabledMessageCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 2);
        sparseIntArray.put(R.layout.IsEnabledMessage, 3);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 4);
        sparseIntArray.put(R.layout.ColorUtils, 5);
        int i = ColorUtilsCompanion + 39;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion.get(i);
        Object obj = null;
        if (i3 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i4 = ColorUtils + 113;
            int i5 = i4 % 128;
            FlutterError = i5;
            if (i4 % 2 == 0 ? i3 == 1 : i3 == 0) {
                if ("layout/activity_transference_using_agency_and_account_0".equals(tag)) {
                    return new ActivityTransferenceUsingAgencyAndAccountBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_transference_using_agency_and_account is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            }
            if (i3 == 2) {
                if (!"layout/fragment_step_input_transference_data_0".equals(tag)) {
                    StringBuilder sb2 = new StringBuilder("The tag for fragment_step_input_transference_data is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                }
                FragmentStepInputTransferenceDataBindingImpl fragmentStepInputTransferenceDataBindingImpl = new FragmentStepInputTransferenceDataBindingImpl(dataBindingComponent, view);
                int i6 = FlutterError + 77;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 60 / 0;
                }
                return fragmentStepInputTransferenceDataBindingImpl;
            }
            int i8 = i5 + 99;
            int i9 = i8 % 128;
            ColorUtils = i9;
            int i10 = i8 % 2;
            if (i3 == 3) {
                if ("layout/fragment_step_input_transference_value_0".equals(tag)) {
                    return new FragmentStepInputTransferenceValueBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for fragment_step_input_transference_value is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            }
            int i11 = i9 + 99;
            FlutterError = i11 % 128;
            if (i11 % 2 == 0 ? i3 == 4 : i3 == 5) {
                if ("layout/fragment_step_select_transference_bank_0".equals(tag)) {
                    return new FragmentStepSelectTransferenceBankBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for fragment_step_select_transference_bank is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            }
            if (i3 == 5) {
                if (!"layout/fragment_step_transference_summary_0".equals(tag)) {
                    StringBuilder sb5 = new StringBuilder("The tag for fragment_step_transference_summary is invalid. Received: ");
                    sb5.append(tag);
                    throw new IllegalArgumentException(sb5.toString());
                }
                FragmentStepTransferenceSummaryBindingImpl fragmentStepTransferenceSummaryBindingImpl = new FragmentStepTransferenceSummaryBindingImpl(dataBindingComponent, view);
                int i12 = FlutterError + 59;
                ColorUtils = i12 % 128;
                if (i12 % 2 != 0) {
                    return fragmentStepTransferenceSummaryBindingImpl;
                }
                obj.hashCode();
                throw null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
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
            int r0 = br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.FlutterError
            int r1 = r0 + 59
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r5
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 44
            int r1 = r1 / r3
            if (r6 == 0) goto L43
            goto L18
        L16:
            if (r6 == 0) goto L43
        L18:
            int r1 = r6.length
            if (r1 == 0) goto L43
            int r0 = r0 + 51
            int r1 = r0 % 128
            br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.ColorUtils = r1
            int r0 = r0 % r5
            if (r0 == 0) goto L3d
            android.util.SparseIntArray r0 = br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r7 = r0.get(r7)
            if (r7 <= 0) goto L43
            r6 = r6[r3]
            java.lang.Object r6 = r6.getTag()
            if (r6 == 0) goto L35
            goto L43
        L35:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "view must have a tag"
            r5.<init>(r6)
            throw r5
        L3d:
            android.util.SparseIntArray r5 = br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.IsEnabledMessageCompanion
            r5.get(r7)
            throw r2
        L43:
            int r6 = br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.FlutterError
            int r6 = r6 + 125
            int r7 = r6 % 128
            br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.ColorUtils = r7
            int r6 = r6 % r5
            if (r6 != 0) goto L51
            r5 = 13
            int r5 = r5 / r3
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 55;
            FlutterError = i5 % 128;
            return i5 % 2 != 0 ? 1 : 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        int i6 = FlutterError + 29;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 8 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        if (i4 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.sse.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.extensions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transfer.service.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.receipt.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(7);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "activityViewModel");
            sparseArray.put(2, "description");
            sparseArray.put(3, "title");
            sparseArray.put(4, "viewModel");
            sparseArray.put(5, "viewmodel");
            sparseArray.put(6, "vm");
            int i = IsEnabledMessage + 47;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        private static int FlutterError = 1;
        static final HashMap<String, Integer> IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(5);
            IsEnabledMessage = map;
            map.put("layout/activity_transference_using_agency_and_account_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/fragment_step_input_transference_data_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/fragment_step_input_transference_value_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/fragment_step_select_transference_bank_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/fragment_step_transference_summary_0", Integer.valueOf(R.layout.ColorUtils));
            int i = IsEnabledMessageCompanion + 117;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
