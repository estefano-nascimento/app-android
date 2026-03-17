package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.ActivityToOtherOwnershipDigitalAccountTransferenceBindingImpl;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBindingImpl;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingImpl;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.FlutterError, 1);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 3);
        sparseIntArray.put(R.layout.IsEnabledMessage, 4);
        int i = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i % 128;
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
        int i3 = ColorUtils.get(i);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i3 == 1) {
            if ("layout/activity_to_other_ownership_digital_account_transference_0".equals(tag)) {
                return new ActivityToOtherOwnershipDigitalAccountTransferenceBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb = new StringBuilder("The tag for activity_to_other_ownership_digital_account_transference is invalid. Received: ");
            sb.append(tag);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i3 == 2) {
            if ("layout/fragment_step_input_transference_account_from_digital_account_to_other_ownership_0".equals(tag)) {
                return new FragmentStepInputTransferenceAccountFromDigitalAccountToOtherOwnershipBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb2 = new StringBuilder("The tag for fragment_step_input_transference_account_from_digital_account_to_other_ownership is invalid. Received: ");
            sb2.append(tag);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i4 = FlutterError + 69;
        int i5 = i4 % 128;
        IsEnabledMessage = i5;
        int i6 = i4 % 2;
        if (i3 == 3) {
            if ("layout/fragment_step_input_transference_value_from_digital_account_to_other_ownership_0".equals(tag)) {
                return new FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb3 = new StringBuilder("The tag for fragment_step_input_transference_value_from_digital_account_to_other_ownership is invalid. Received: ");
            sb3.append(tag);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i7 = i5 + 53;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            if (i3 != 3) {
                return null;
            }
        } else if (i3 != 4) {
            return null;
        }
        int i8 = i5 + 67;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        if ("layout/fragment_step_transference_summary_from_digital_account_to_other_ownership_0".equals(tag)) {
            return new FragmentStepTransferenceSummaryFromDigitalAccountToOtherOwnershipBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb4 = new StringBuilder("The tag for fragment_step_transference_summary_from_digital_account_to_other_ownership is invalid. Received: ");
        sb4.append(tag);
        throw new IllegalArgumentException(sb4.toString());
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if (viewArr != null && viewArr.length != 0) {
            int i6 = i3 + 107;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                ColorUtils.get(i);
                throw null;
            }
            if (ColorUtils.get(i) > 0) {
                int i7 = IsEnabledMessage + 119;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                if (viewArr[0].getTag() == null) {
                    throw new RuntimeException("view must have a tag");
                }
            }
        }
        int i9 = FlutterError + 27;
        IsEnabledMessage = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 12 / 0;
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        Object obj = null;
        if (str == null) {
            int i2 = IsEnabledMessage + 89;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return 0;
            }
            obj.hashCode();
            throw null;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i3 = IsEnabledMessage + 117;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = IsEnabledMessage + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(18);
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
        arrayList.add(new br.com.xpinc.finance.transfer.service.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.receipt.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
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
            sparseArray.put(1, "activityVM");
            sparseArray.put(2, "description");
            sparseArray.put(3, "title");
            sparseArray.put(4, "viewModel");
            sparseArray.put(5, "viewmodel");
            sparseArray.put(6, "vm");
            int i = IsEnabledMessage + 3;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(4);
            ColorUtilsCompanion = map;
            map.put("layout/activity_to_other_ownership_digital_account_transference_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/fragment_step_input_transference_account_from_digital_account_to_other_ownership_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/fragment_step_input_transference_value_from_digital_account_to_other_ownership_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/fragment_step_transference_summary_from_digital_account_to_other_ownership_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = IsEnabledMessage + 119;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
