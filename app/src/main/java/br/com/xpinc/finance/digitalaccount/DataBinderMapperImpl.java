package br.com.xpinc.finance.digitalaccount;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.digitalaccount.databinding.FragmentBiometryRegistrationIncentiveBindingImpl;
import br.com.xpinc.finance.digitalaccount.databinding.FragmentDigitalAccountHomeBindingImpl;
import br.com.xpinc.finance.digitalaccount.databinding.FragmentLoadingHomeBindingImpl;
import br.com.xpinc.finance.digitalaccount.databinding.SkeletonDigitalAccountTutorialBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static final SparseIntArray IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        IsEnabledMessage = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 2);
        sparseIntArray.put(R.layout.ColorUtils, 3);
        sparseIntArray.put(R.layout.IsEnabledMessage, 4);
        int i = ColorUtilsCompanion + 81;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage.get(i);
        if (i3 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i4 = ColorUtils;
        int i5 = i4 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0 ? i3 == 1 : i3 == 1) {
            if ("layout/fragment_biometry_registration_incentive_0".equals(tag)) {
                return new FragmentBiometryRegistrationIncentiveBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb = new StringBuilder("The tag for fragment_biometry_registration_incentive is invalid. Received: ");
            sb.append(tag);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i3 == 2) {
            if ("layout/fragment_digital_account_home_0".equals(tag)) {
                return new FragmentDigitalAccountHomeBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb2 = new StringBuilder("The tag for fragment_digital_account_home is invalid. Received: ");
            sb2.append(tag);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i3 == 3) {
            if ("layout/fragment_loading_home_0".equals(tag)) {
                return new FragmentLoadingHomeBindingImpl(dataBindingComponent, view);
            }
            StringBuilder sb3 = new StringBuilder("The tag for fragment_loading_home is invalid. Received: ");
            sb3.append(tag);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i6 = i4 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            if (i3 != 3) {
                return null;
            }
        } else if (i3 != 4) {
            return null;
        }
        if ("layout/skeleton_digital_account_tutorial_0".equals(tag)) {
            return new SkeletonDigitalAccountTutorialBindingImpl(dataBindingComponent, view);
        }
        StringBuilder sb4 = new StringBuilder("The tag for skeleton_digital_account_tutorial is invalid. Received: ");
        sb4.append(tag);
        throw new IllegalArgumentException(sb4.toString());
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr != null) {
            int i3 = IsEnabledMessageCompanion + 21;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                if (viewArr.length != 0 && IsEnabledMessage.get(i) > 0) {
                    int i4 = IsEnabledMessageCompanion + 109;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    if (viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                }
            } else {
                int length = viewArr.length;
                throw null;
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 65;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i7 = ColorUtils + 19;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return num.intValue();
        }
        num.intValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = ColorUtils + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(23);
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
        arrayList.add(new br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 0 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        static final SparseArray<String> IsEnabledMessage;
        private static int IsEnabledMessageCompanion = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(6);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewModel");
            sparseArray.put(4, "viewmodel");
            sparseArray.put(5, "vm");
            int i = IsEnabledMessageCompanion + 27;
            ColorUtils = i % 128;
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
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int FlutterError = 1;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(4);
            ColorUtilsCompanion = map;
            map.put("layout/fragment_biometry_registration_incentive_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/fragment_digital_account_home_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/fragment_loading_home_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/skeleton_digital_account_tutorial_0", Integer.valueOf(R.layout.IsEnabledMessage));
            int i = ColorUtils + 35;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
