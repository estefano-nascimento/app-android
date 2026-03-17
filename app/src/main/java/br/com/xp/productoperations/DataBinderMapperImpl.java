package br.com.xp.productoperations;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.productoperations.databinding.ActivityAcquisitionSuccessBindingImpl;
import br.com.xp.productoperations.databinding.ActivityRedemptionDeflectorSuccessBindingImpl;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowBankBindingImpl;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowDatePickerBindingImpl;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowQuantitySelectorBindingImpl;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowValuePickerBindingImpl;
import br.com.xp.productoperations.databinding.RedemptionRulesBottomSheetLayoutBindingImpl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        ColorUtils = sparseIntArray;
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 1);
        sparseIntArray.put(R.layout.IsEnabledMessage, 2);
        sparseIntArray.put(R.layout.ToggleMessage, 3);
        sparseIntArray.put(R.layout.WakelockPlusApi, 4);
        sparseIntArray.put(R.layout._CREATION, 5);
        sparseIntArray.put(R.layout.ICustomTabsCallbackStubProxy, 6);
        sparseIntArray.put(R.layout.IEngagementSignalsCallback, 7);
        int i = IsEnabledMessage + 97;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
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
        switch (i3) {
            case 1:
                if (!"layout/activity_acquisition_success_0".equals(tag)) {
                    StringBuilder sb = new StringBuilder("The tag for activity_acquisition_success is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                }
                ActivityAcquisitionSuccessBindingImpl activityAcquisitionSuccessBindingImpl = new ActivityAcquisitionSuccessBindingImpl(dataBindingComponent, view);
                int i4 = FlutterError + 29;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 95 / 0;
                }
                return activityAcquisitionSuccessBindingImpl;
            case 2:
                if ("layout/activity_redemption_deflector_success_0".equals(tag)) {
                    return new ActivityRedemptionDeflectorSuccessBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for activity_redemption_deflector_success is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            case 3:
                if (!"layout/fragment_investment_flow_bank_0".equals(tag)) {
                    StringBuilder sb3 = new StringBuilder("The tag for fragment_investment_flow_bank is invalid. Received: ");
                    sb3.append(tag);
                    throw new IllegalArgumentException(sb3.toString());
                }
                FragmentInvestmentFlowBankBindingImpl fragmentInvestmentFlowBankBindingImpl = new FragmentInvestmentFlowBankBindingImpl(dataBindingComponent, view);
                int i6 = IsEnabledMessageCompanion + 65;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return fragmentInvestmentFlowBankBindingImpl;
            case 4:
                if ("layout/fragment_investment_flow_date_picker_0".equals(tag)) {
                    return new FragmentInvestmentFlowDatePickerBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for fragment_investment_flow_date_picker is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            case 5:
                if ("layout/fragment_investment_flow_quantity_selector_0".equals(tag)) {
                    return new FragmentInvestmentFlowQuantitySelectorBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for fragment_investment_flow_quantity_selector is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            case 6:
                if ("layout/fragment_investment_flow_value_picker_0".equals(tag)) {
                    return new FragmentInvestmentFlowValuePickerBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb6 = new StringBuilder("The tag for fragment_investment_flow_value_picker is invalid. Received: ");
                sb6.append(tag);
                throw new IllegalArgumentException(sb6.toString());
            case 7:
                if ("layout/redemption_rules_bottom_sheet_layout_0".equals(tag)) {
                    return new RedemptionRulesBottomSheetLayoutBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb7 = new StringBuilder("The tag for redemption_rules_bottom_sheet_layout is invalid. Received: ");
                sb7.append(tag);
                throw new IllegalArgumentException(sb7.toString());
            default:
                int i8 = IsEnabledMessageCompanion + 93;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 51;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (viewArr != null) {
            int i6 = i4 + 51;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            int i8 = i6 % 2;
            if (viewArr.length != 0) {
                int i9 = i7 + 87;
                FlutterError = i9 % 128;
                if (i9 % 2 == 0) {
                    if (ColorUtils.get(i) > 0 && viewArr[0].getTag() == null) {
                        throw new RuntimeException("view must have a tag");
                    }
                } else {
                    ColorUtils.get(i);
                    throw null;
                }
            }
        }
        int i10 = IsEnabledMessageCompanion + 89;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0 ? str == null : str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int iIntValue = num.intValue();
        int i3 = IsEnabledMessageCompanion + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.FlutterError.get(i);
        int i5 = FlutterError + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(39);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.notificationcenter.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.xpviewcomponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.riskgenius.riskgenius.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.assetlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.insight.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.analysis.watchlistdetail.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.booking.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.characteristic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.header.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.commonsui.onboarding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.exchange.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.home.investment.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.management.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.searchasset.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.custody.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.data.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.externalorder.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.order.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.pretrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.settings.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.simpletrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.stoptrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.suitabilityterm.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.termtrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.tradinginformation.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.turbotrading.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.trading.warranty.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.stock.widget.DataBinderMapperImpl());
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        private static int ColorUtils = 0;
        static final SparseArray<String> FlutterError;
        private static int IsEnabledMessage = 1;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(19);
            FlutterError = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "adapter");
            sparseArray.put(3, "candle");
            sparseArray.put(4, "clickCardControl");
            sparseArray.put(5, "contract");
            sparseArray.put(6, "control");
            sparseArray.put(7, TtmlNode.END);
            sparseArray.put(8, "indexListener");
            sparseArray.put(9, "isContainerVisible");
            sparseArray.put(10, "start");
            sparseArray.put(11, "text");
            sparseArray.put(12, "title");
            sparseArray.put(13, "viewModel");
            sparseArray.put(14, "vm");
            sparseArray.put(15, "vmMain");
            sparseArray.put(16, "vo");
            sparseArray.put(17, "vo1");
            sparseArray.put(18, "wd");
            int i = IsEnabledMessage + 121;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(7);
            ColorUtilsCompanion = map;
            map.put("layout/activity_acquisition_success_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/activity_redemption_deflector_success_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/fragment_investment_flow_bank_0", Integer.valueOf(R.layout.ToggleMessage));
            map.put("layout/fragment_investment_flow_date_picker_0", Integer.valueOf(R.layout.WakelockPlusApi));
            map.put("layout/fragment_investment_flow_quantity_selector_0", Integer.valueOf(R.layout._CREATION));
            map.put("layout/fragment_investment_flow_value_picker_0", Integer.valueOf(R.layout.ICustomTabsCallbackStubProxy));
            map.put("layout/redemption_rules_bottom_sheet_layout_0", Integer.valueOf(R.layout.IEngagementSignalsCallback));
            int i = ColorUtils + 37;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 44 / 0;
            }
        }
    }
}
