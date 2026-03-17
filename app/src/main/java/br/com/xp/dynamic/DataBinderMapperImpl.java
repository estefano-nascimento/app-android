package br.com.xp.dynamic;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.databinding.ItemProductMultipleDisclaimerBindingImpl;
import br.com.xp.dynamic.databinding.ViewActionSwipeBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicBookItemDepecratedBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicCallToActionBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicCenterValueHeaderItemBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicFavoriteAssetsEmptyBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicFeedItemBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicFeedWarningsBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicInfoButtonDataBindingBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicMultipleLineChartDataBindingBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicOffshoreItemViewBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewDatabindingBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewWithButtonBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductDetailHeaderBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductDetailOrdersBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductDetailSectionHeaderBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductDetailTextBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductDisclaimerBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductDownloadsBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductHeaderPositionBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductMultipleDisclaimerBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicProductSectionBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicSimpleHeaderBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicSimpleHeaderItemBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicSimpleVerticalItemBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicStackItemDatabindingBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicTitleItemBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicUnderButtonDataBindingBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl;
import br.com.xp.dynamic.databinding.ViewDynamicWealthHeaderStackDatabindingItemBindingImpl;
import br.com.xp.dynamic.databinding.ViewFooterItemBindingImpl;
import br.com.xp.dynamic.databinding.ViewWealthBarChartDatabindingBindingImpl;
import br.com.xp.dynamic.databinding.ViewXpUnderlineButtonBindingImpl;
import br.com.xp.dynamic.databinding.ViewXpbuttonBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final SparseIntArray FlutterError;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(36);
        FlutterError = sparseIntArray;
        sparseIntArray.put(R.layout.WakelockPlusApi, 1);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 2);
        sparseIntArray.put(R.layout.WakelockPlusApiCodec, 3);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, 4);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanioncodec2, 5);
        sparseIntArray.put(R.layout.CoroutineDebuggingKt, 6);
        sparseIntArray.put(R.layout.ICustomTabsCallback_Parcel, 7);
        sparseIntArray.put(R.layout.ICustomTabsCallbackStubProxy, 8);
        sparseIntArray.put(R.layout.ICustomTabsCallbackStub, 9);
        sparseIntArray.put(R.layout.ICustomTabsServiceStub, 10);
        sparseIntArray.put(R.layout.IEngagementSignalsCallbackStubProxy, 11);
        sparseIntArray.put(R.layout.IEngagementSignalsCallback_Parcel, 12);
        sparseIntArray.put(R.layout.IEngagementSignalsCallbackStub, 13);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallbackDefault, 14);
        sparseIntArray.put(R.layout.IPostMessageServiceStub, 15);
        sparseIntArray.put(R.layout.IPostMessageService_Parcel, 16);
        sparseIntArray.put(R.layout.ITrustedWebActivityService, 17);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallbackStubProxy, 18);
        sparseIntArray.put(R.layout.ITrustedWebActivityServiceDefault, 19);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallbackStub, 20);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallback_Parcel, 21);
        sparseIntArray.put(R.layout.INotificationSideChannelDefault, 22);
        sparseIntArray.put(R.layout.ITrustedWebActivityServiceStub, 23);
        sparseIntArray.put(R.layout.ITrustedWebActivityServiceStubProxy, 24);
        sparseIntArray.put(R.layout.ITrustedWebActivityService_Parcel, 25);
        sparseIntArray.put(R.layout.INotificationSideChannelStubProxy, 26);
        sparseIntArray.put(R.layout.read, 27);
        sparseIntArray.put(R.layout.write, 28);
        sparseIntArray.put(R.layout.MediaBrowserCompatApi21Impl, 29);
        sparseIntArray.put(R.layout.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, 30);
        sparseIntArray.put(R.layout.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, 31);
        sparseIntArray.put(R.layout.MediaBrowserCompatCustomActionCallback, 32);
        sparseIntArray.put(R.layout.MediaBrowserCompatItemReceiver, 33);
        sparseIntArray.put(R.layout.MediaBrowserCompatMediaBrowserImplApi26, 34);
        sparseIntArray.put(R.layout.MediaBrowserCompatMediaBrowserImplBase, 35);
        sparseIntArray.put(R.layout.MediaBrowserCompatMediaBrowserImplApi23, 36);
        int i = ColorUtilsCompanion + 103;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError.get(i);
        Object obj = null;
        if (i3 > 0) {
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i6 = ColorUtils + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            switch (i3) {
                case 1:
                    if ("layout/item_product_multiple_disclaimer_0".equals(tag)) {
                        return new ItemProductMultipleDisclaimerBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb = new StringBuilder("The tag for item_product_multiple_disclaimer is invalid. Received: ");
                    sb.append(tag);
                    throw new IllegalArgumentException(sb.toString());
                case 2:
                    if ("layout/view_action_swipe_0".equals(tag)) {
                        return new ViewActionSwipeBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb2 = new StringBuilder("The tag for view_action_swipe is invalid. Received: ");
                    sb2.append(tag);
                    throw new IllegalArgumentException(sb2.toString());
                case 3:
                    if ("layout/view_dynamic_book_item_depecrated_0".equals(tag)) {
                        return new ViewDynamicBookItemDepecratedBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb3 = new StringBuilder("The tag for view_dynamic_book_item_depecrated is invalid. Received: ");
                    sb3.append(tag);
                    throw new IllegalArgumentException(sb3.toString());
                case 4:
                    if ("layout/view_dynamic_call_to_action_0".equals(tag)) {
                        return new ViewDynamicCallToActionBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb4 = new StringBuilder("The tag for view_dynamic_call_to_action is invalid. Received: ");
                    sb4.append(tag);
                    throw new IllegalArgumentException(sb4.toString());
                case 5:
                    if ("layout/view_dynamic_card_swipe_0".equals(tag)) {
                        return new ViewDynamicCardSwipeBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb5 = new StringBuilder("The tag for view_dynamic_card_swipe is invalid. Received: ");
                    sb5.append(tag);
                    throw new IllegalArgumentException(sb5.toString());
                case 6:
                    if ("layout/view_dynamic_center_value_header_item_0".equals(tag)) {
                        return new ViewDynamicCenterValueHeaderItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb6 = new StringBuilder("The tag for view_dynamic_center_value_header_item is invalid. Received: ");
                    sb6.append(tag);
                    throw new IllegalArgumentException(sb6.toString());
                case 7:
                    if ("layout/view_dynamic_favorite_assets_empty_0".equals(tag)) {
                        return new ViewDynamicFavoriteAssetsEmptyBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb7 = new StringBuilder("The tag for view_dynamic_favorite_assets_empty is invalid. Received: ");
                    sb7.append(tag);
                    throw new IllegalArgumentException(sb7.toString());
                case 8:
                    if ("layout/view_dynamic_feed_item_0".equals(tag)) {
                        return new ViewDynamicFeedItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb8 = new StringBuilder("The tag for view_dynamic_feed_item is invalid. Received: ");
                    sb8.append(tag);
                    throw new IllegalArgumentException(sb8.toString());
                case 9:
                    if ("layout/view_dynamic_feed_warnings_0".equals(tag)) {
                        return new ViewDynamicFeedWarningsBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb9 = new StringBuilder("The tag for view_dynamic_feed_warnings is invalid. Received: ");
                    sb9.append(tag);
                    throw new IllegalArgumentException(sb9.toString());
                case 10:
                    if ("layout/view_dynamic_info_button_data_binding_0".equals(tag)) {
                        return new ViewDynamicInfoButtonDataBindingBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb10 = new StringBuilder("The tag for view_dynamic_info_button_data_binding is invalid. Received: ");
                    sb10.append(tag);
                    throw new IllegalArgumentException(sb10.toString());
                case 11:
                    if ("layout/view_dynamic_multiple_line_chart_data_binding_0".equals(tag)) {
                        return new ViewDynamicMultipleLineChartDataBindingBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb11 = new StringBuilder("The tag for view_dynamic_multiple_line_chart_data_binding is invalid. Received: ");
                    sb11.append(tag);
                    throw new IllegalArgumentException(sb11.toString());
                case 12:
                    if ("layout/view_dynamic_offshore_item_view_0".equals(tag)) {
                        return new ViewDynamicOffshoreItemViewBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb12 = new StringBuilder("The tag for view_dynamic_offshore_item_view is invalid. Received: ");
                    sb12.append(tag);
                    throw new IllegalArgumentException(sb12.toString());
                case 13:
                    if ("layout/view_dynamic_option_preview_databinding_0".equals(tag)) {
                        return new ViewDynamicOptionPreviewDatabindingBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb13 = new StringBuilder("The tag for view_dynamic_option_preview_databinding is invalid. Received: ");
                    sb13.append(tag);
                    throw new IllegalArgumentException(sb13.toString());
                case 14:
                    if ("layout/view_dynamic_option_preview_with_button_0".equals(tag)) {
                        return new ViewDynamicOptionPreviewWithButtonBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb14 = new StringBuilder("The tag for view_dynamic_option_preview_with_button is invalid. Received: ");
                    sb14.append(tag);
                    throw new IllegalArgumentException(sb14.toString());
                case 15:
                    if ("layout/view_dynamic_product_detail_header_0".equals(tag)) {
                        return new ViewDynamicProductDetailHeaderBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb15 = new StringBuilder("The tag for view_dynamic_product_detail_header is invalid. Received: ");
                    sb15.append(tag);
                    throw new IllegalArgumentException(sb15.toString());
                case 16:
                    if ("layout/view_dynamic_product_detail_orders_0".equals(tag)) {
                        return new ViewDynamicProductDetailOrdersBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb16 = new StringBuilder("The tag for view_dynamic_product_detail_orders is invalid. Received: ");
                    sb16.append(tag);
                    throw new IllegalArgumentException(sb16.toString());
                case 17:
                    if ("layout/view_dynamic_product_detail_section_header_0".equals(tag)) {
                        return new ViewDynamicProductDetailSectionHeaderBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb17 = new StringBuilder("The tag for view_dynamic_product_detail_section_header is invalid. Received: ");
                    sb17.append(tag);
                    throw new IllegalArgumentException(sb17.toString());
                case 18:
                    if ("layout/view_dynamic_product_detail_text_0".equals(tag)) {
                        return new ViewDynamicProductDetailTextBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb18 = new StringBuilder("The tag for view_dynamic_product_detail_text is invalid. Received: ");
                    sb18.append(tag);
                    throw new IllegalArgumentException(sb18.toString());
                case 19:
                    if ("layout/view_dynamic_product_disclaimer_0".equals(tag)) {
                        return new ViewDynamicProductDisclaimerBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb19 = new StringBuilder("The tag for view_dynamic_product_disclaimer is invalid. Received: ");
                    sb19.append(tag);
                    throw new IllegalArgumentException(sb19.toString());
                case 20:
                    if ("layout/view_dynamic_product_downloads_0".equals(tag)) {
                        return new ViewDynamicProductDownloadsBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb20 = new StringBuilder("The tag for view_dynamic_product_downloads is invalid. Received: ");
                    sb20.append(tag);
                    throw new IllegalArgumentException(sb20.toString());
                case 21:
                    if ("layout/view_dynamic_product_header_position_0".equals(tag)) {
                        return new ViewDynamicProductHeaderPositionBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb21 = new StringBuilder("The tag for view_dynamic_product_header_position is invalid. Received: ");
                    sb21.append(tag);
                    throw new IllegalArgumentException(sb21.toString());
                case 22:
                    if ("layout/view_dynamic_product_multiple_disclaimer_0".equals(tag)) {
                        return new ViewDynamicProductMultipleDisclaimerBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb22 = new StringBuilder("The tag for view_dynamic_product_multiple_disclaimer is invalid. Received: ");
                    sb22.append(tag);
                    throw new IllegalArgumentException(sb22.toString());
                case 23:
                    if ("layout/view_dynamic_product_risk_genius_0".equals(tag)) {
                        return new ViewDynamicProductRiskGeniusBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb23 = new StringBuilder("The tag for view_dynamic_product_risk_genius is invalid. Received: ");
                    sb23.append(tag);
                    throw new IllegalArgumentException(sb23.toString());
                case 24:
                    if (!"layout/view_dynamic_product_section_0".equals(tag)) {
                        StringBuilder sb24 = new StringBuilder("The tag for view_dynamic_product_section is invalid. Received: ");
                        sb24.append(tag);
                        throw new IllegalArgumentException(sb24.toString());
                    }
                    ViewDynamicProductSectionBindingImpl viewDynamicProductSectionBindingImpl = new ViewDynamicProductSectionBindingImpl(dataBindingComponent, view);
                    int i8 = ColorUtils + 95;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return viewDynamicProductSectionBindingImpl;
                case 25:
                    if ("layout/view_dynamic_simple_header_0".equals(tag)) {
                        return new ViewDynamicSimpleHeaderBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb25 = new StringBuilder("The tag for view_dynamic_simple_header is invalid. Received: ");
                    sb25.append(tag);
                    throw new IllegalArgumentException(sb25.toString());
                case 26:
                    if ("layout/view_dynamic_simple_header_item_0".equals(tag)) {
                        return new ViewDynamicSimpleHeaderItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb26 = new StringBuilder("The tag for view_dynamic_simple_header_item is invalid. Received: ");
                    sb26.append(tag);
                    throw new IllegalArgumentException(sb26.toString());
                case 27:
                    if ("layout/view_dynamic_simple_vertical_item_0".equals(tag)) {
                        return new ViewDynamicSimpleVerticalItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb27 = new StringBuilder("The tag for view_dynamic_simple_vertical_item is invalid. Received: ");
                    sb27.append(tag);
                    throw new IllegalArgumentException(sb27.toString());
                case 28:
                    if ("layout/view_dynamic_stack_item_databinding_0".equals(tag)) {
                        return new ViewDynamicStackItemDatabindingBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb28 = new StringBuilder("The tag for view_dynamic_stack_item_databinding is invalid. Received: ");
                    sb28.append(tag);
                    throw new IllegalArgumentException(sb28.toString());
                case 29:
                    if ("layout/view_dynamic_title_item_0".equals(tag)) {
                        return new ViewDynamicTitleItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb29 = new StringBuilder("The tag for view_dynamic_title_item is invalid. Received: ");
                    sb29.append(tag);
                    throw new IllegalArgumentException(sb29.toString());
                case 30:
                    if (!"layout/view_dynamic_under_button_data_binding_0".equals(tag)) {
                        StringBuilder sb30 = new StringBuilder("The tag for view_dynamic_under_button_data_binding is invalid. Received: ");
                        sb30.append(tag);
                        throw new IllegalArgumentException(sb30.toString());
                    }
                    ViewDynamicUnderButtonDataBindingBindingImpl viewDynamicUnderButtonDataBindingBindingImpl = new ViewDynamicUnderButtonDataBindingBindingImpl(dataBindingComponent, view);
                    int i10 = IsEnabledMessageCompanion + 83;
                    ColorUtils = i10 % 128;
                    if (i10 % 2 == 0) {
                        return viewDynamicUnderButtonDataBindingBindingImpl;
                    }
                    obj.hashCode();
                    throw null;
                case 31:
                    if ("layout/view_dynamic_video_content_0".equals(tag)) {
                        return new ViewDynamicVideoContentBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb31 = new StringBuilder("The tag for view_dynamic_video_content is invalid. Received: ");
                    sb31.append(tag);
                    throw new IllegalArgumentException(sb31.toString());
                case 32:
                    if ("layout/view_dynamic_wealth_header_stack_databinding_item_0".equals(tag)) {
                        return new ViewDynamicWealthHeaderStackDatabindingItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb32 = new StringBuilder("The tag for view_dynamic_wealth_header_stack_databinding_item is invalid. Received: ");
                    sb32.append(tag);
                    throw new IllegalArgumentException(sb32.toString());
                case 33:
                    if ("layout/view_footer_item_0".equals(tag)) {
                        return new ViewFooterItemBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb33 = new StringBuilder("The tag for view_footer_item is invalid. Received: ");
                    sb33.append(tag);
                    throw new IllegalArgumentException(sb33.toString());
                case 34:
                    if ("layout/view_wealth_bar_chart_databinding_0".equals(tag)) {
                        return new ViewWealthBarChartDatabindingBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb34 = new StringBuilder("The tag for view_wealth_bar_chart_databinding is invalid. Received: ");
                    sb34.append(tag);
                    throw new IllegalArgumentException(sb34.toString());
                case 35:
                    if ("layout/view_xp_underline_button_0".equals(tag)) {
                        return new ViewXpUnderlineButtonBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb35 = new StringBuilder("The tag for view_xp_underline_button is invalid. Received: ");
                    sb35.append(tag);
                    throw new IllegalArgumentException(sb35.toString());
                case 36:
                    if ("layout/view_xpbutton_0".equals(tag)) {
                        return new ViewXpbuttonBindingImpl(dataBindingComponent, view);
                    }
                    StringBuilder sb36 = new StringBuilder("The tag for view_xpbutton is invalid. Received: ");
                    sb36.append(tag);
                    throw new IllegalArgumentException(sb36.toString());
            }
        }
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        Object obj = null;
        if (viewArr != null && viewArr.length != 0) {
            int i3 = IsEnabledMessageCompanion + 27;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                FlutterError.get(i);
                throw null;
            }
            if (FlutterError.get(i) > 0 && viewArr[0].getTag() == null) {
                throw new RuntimeException("view must have a tag");
            }
        }
        int i4 = ColorUtils + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int iIntValue = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.ColorUtilsCompanion.get(str);
        if (num != null) {
            iIntValue = num.intValue();
            int i4 = IsEnabledMessageCompanion + 31;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 4;
            }
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        int i5 = ColorUtils + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.xpviewcomponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.bindingadapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return arrayList;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 1;
        static final SparseArray<String> IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(16);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "actionControl");
            sparseArray.put(3, "adapter");
            sparseArray.put(4, "barChatAdapter");
            sparseArray.put(5, "clickCardControl");
            sparseArray.put(6, "contract");
            sparseArray.put(7, "control");
            sparseArray.put(8, "dynamic");
            sparseArray.put(9, "indexerChangeListener");
            sparseArray.put(10, "renderer");
            sparseArray.put(11, "riskColor");
            sparseArray.put(12, "textSelectedListener");
            sparseArray.put(13, "vm");
            sparseArray.put(14, "vo");
            sparseArray.put(15, "vo1");
            int i = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        static final HashMap<String, Integer> ColorUtilsCompanion;
        private static int IsEnabledMessage;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(36);
            ColorUtilsCompanion = map;
            map.put("layout/item_product_multiple_disclaimer_0", Integer.valueOf(R.layout.WakelockPlusApi));
            map.put("layout/view_action_swipe_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            map.put("layout/view_dynamic_book_item_depecrated_0", Integer.valueOf(R.layout.WakelockPlusApiCodec));
            map.put("layout/view_dynamic_call_to_action_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1));
            map.put("layout/view_dynamic_card_swipe_0", Integer.valueOf(R.layout.WakelockPlusApiCompanioncodec2));
            map.put("layout/view_dynamic_center_value_header_item_0", Integer.valueOf(R.layout.CoroutineDebuggingKt));
            map.put("layout/view_dynamic_favorite_assets_empty_0", Integer.valueOf(R.layout.ICustomTabsCallback_Parcel));
            map.put("layout/view_dynamic_feed_item_0", Integer.valueOf(R.layout.ICustomTabsCallbackStubProxy));
            map.put("layout/view_dynamic_feed_warnings_0", Integer.valueOf(R.layout.ICustomTabsCallbackStub));
            map.put("layout/view_dynamic_info_button_data_binding_0", Integer.valueOf(R.layout.ICustomTabsServiceStub));
            map.put("layout/view_dynamic_multiple_line_chart_data_binding_0", Integer.valueOf(R.layout.IEngagementSignalsCallbackStubProxy));
            map.put("layout/view_dynamic_offshore_item_view_0", Integer.valueOf(R.layout.IEngagementSignalsCallback_Parcel));
            map.put("layout/view_dynamic_option_preview_databinding_0", Integer.valueOf(R.layout.IEngagementSignalsCallbackStub));
            map.put("layout/view_dynamic_option_preview_with_button_0", Integer.valueOf(R.layout.ITrustedWebActivityCallbackDefault));
            map.put("layout/view_dynamic_product_detail_header_0", Integer.valueOf(R.layout.IPostMessageServiceStub));
            map.put("layout/view_dynamic_product_detail_orders_0", Integer.valueOf(R.layout.IPostMessageService_Parcel));
            map.put("layout/view_dynamic_product_detail_section_header_0", Integer.valueOf(R.layout.ITrustedWebActivityService));
            map.put("layout/view_dynamic_product_detail_text_0", Integer.valueOf(R.layout.ITrustedWebActivityCallbackStubProxy));
            map.put("layout/view_dynamic_product_disclaimer_0", Integer.valueOf(R.layout.ITrustedWebActivityServiceDefault));
            map.put("layout/view_dynamic_product_downloads_0", Integer.valueOf(R.layout.ITrustedWebActivityCallbackStub));
            map.put("layout/view_dynamic_product_header_position_0", Integer.valueOf(R.layout.ITrustedWebActivityCallback_Parcel));
            map.put("layout/view_dynamic_product_multiple_disclaimer_0", Integer.valueOf(R.layout.INotificationSideChannelDefault));
            map.put("layout/view_dynamic_product_risk_genius_0", Integer.valueOf(R.layout.ITrustedWebActivityServiceStub));
            map.put("layout/view_dynamic_product_section_0", Integer.valueOf(R.layout.ITrustedWebActivityServiceStubProxy));
            map.put("layout/view_dynamic_simple_header_0", Integer.valueOf(R.layout.ITrustedWebActivityService_Parcel));
            map.put("layout/view_dynamic_simple_header_item_0", Integer.valueOf(R.layout.INotificationSideChannelStubProxy));
            map.put("layout/view_dynamic_simple_vertical_item_0", Integer.valueOf(R.layout.read));
            map.put("layout/view_dynamic_stack_item_databinding_0", Integer.valueOf(R.layout.write));
            map.put("layout/view_dynamic_title_item_0", Integer.valueOf(R.layout.MediaBrowserCompatApi21Impl));
            map.put("layout/view_dynamic_under_button_data_binding_0", Integer.valueOf(R.layout.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal));
            map.put("layout/view_dynamic_video_content_0", Integer.valueOf(R.layout.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21));
            map.put("layout/view_dynamic_wealth_header_stack_databinding_item_0", Integer.valueOf(R.layout.MediaBrowserCompatCustomActionCallback));
            map.put("layout/view_footer_item_0", Integer.valueOf(R.layout.MediaBrowserCompatItemReceiver));
            map.put("layout/view_wealth_bar_chart_databinding_0", Integer.valueOf(R.layout.MediaBrowserCompatMediaBrowserImplApi26));
            map.put("layout/view_xp_underline_button_0", Integer.valueOf(R.layout.MediaBrowserCompatMediaBrowserImplBase));
            map.put("layout/view_xpbutton_0", Integer.valueOf(R.layout.MediaBrowserCompatMediaBrowserImplApi23));
            int i = ColorUtils + 57;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
