package br.com.xpinc.pix.pix_charge;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.pix_charge.databinding.ActivityEmptyKeysErrorBindingImpl;
import br.com.xpinc.pix.pix_charge.databinding.ActivityPixChargeFlowBindingImpl;
import br.com.xpinc.pix.pix_charge.databinding.ActivityPixChargeQrCodeBindingImpl;
import br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeAmountBindingImpl;
import br.com.xpinc.pix.pix_charge.databinding.FragmentPixChargeSummaryBindingImpl;
import br.com.xpinc.pix.pix_charge.databinding.LayoutQrcodeToShareBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(6);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 3);
        sparseIntArray.put(R.layout.IsEnabledMessage, 4);
        sparseIntArray.put(R.layout.ColorUtils, 5);
        sparseIntArray.put(R.layout.ToggleMessage, 6);
        int i = ColorUtils + 105;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion.get(i);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i3) {
            case 1:
                if ("layout/activity_empty_keys_error_0".equals(tag)) {
                    return new ActivityEmptyKeysErrorBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_empty_keys_error is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            case 2:
                if ("layout/activity_pix_charge_flow_0".equals(tag)) {
                    return new ActivityPixChargeFlowBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for activity_pix_charge_flow is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            case 3:
                if ("layout/activity_pix_charge_qr_code_0".equals(tag)) {
                    return new ActivityPixChargeQrCodeBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for activity_pix_charge_qr_code is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            case 4:
                if (!"layout/fragment_pix_charge_amount_0".equals(tag)) {
                    StringBuilder sb4 = new StringBuilder("The tag for fragment_pix_charge_amount is invalid. Received: ");
                    sb4.append(tag);
                    throw new IllegalArgumentException(sb4.toString());
                }
                FragmentPixChargeAmountBindingImpl fragmentPixChargeAmountBindingImpl = new FragmentPixChargeAmountBindingImpl(dataBindingComponent, view);
                int i4 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 70 / 0;
                }
                return fragmentPixChargeAmountBindingImpl;
            case 5:
                if ("layout/fragment_pix_charge_summary_0".equals(tag)) {
                    return new FragmentPixChargeSummaryBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for fragment_pix_charge_summary is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            case 6:
                if ("layout/layout_qrcode_to_share_0".equals(tag)) {
                    return new LayoutQrcodeToShareBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb6 = new StringBuilder("The tag for layout_qrcode_to_share is invalid. Received: ");
                sb6.append(tag);
                throw new IllegalArgumentException(sb6.toString());
            default:
                int i6 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null && viewArr.length != 0 && ColorUtilsCompanion.get(i) > 0) {
            int i3 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0 ? viewArr[0].getTag() == null : viewArr[1].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i4 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtils.get(str);
        if (num == null) {
            return 0;
        }
        int i4 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtils.get(i);
        int i5 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(16);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtils;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(6);
            ColorUtils = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "activityVM");
            sparseArray.put(2, "description");
            sparseArray.put(3, "title");
            sparseArray.put(4, "viewmodel");
            sparseArray.put(5, "vm");
            int i = ColorUtilsCompanion + 125;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtils;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(6);
            ColorUtils = map;
            map.put("layout/activity_empty_keys_error_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/activity_pix_charge_flow_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/activity_pix_charge_qr_code_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/fragment_pix_charge_amount_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/fragment_pix_charge_summary_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/layout_qrcode_to_share_0", Integer.valueOf(R.layout.ToggleMessage));
            int i = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 48 / 0;
            }
        }
    }
}
