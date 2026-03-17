package br.com.xpinc.financecomponenents;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.databinding.ActivityComingSoonBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ActivityRetryBindingImpl;
import br.com.xpinc.financecomponenents.databinding.BottomSheetFilterSelectionBindingImpl;
import br.com.xpinc.financecomponenents.databinding.BottomSheetFutureInformationBindingImpl;
import br.com.xpinc.financecomponenents.databinding.BottomSheetTermBindingImpl;
import br.com.xpinc.financecomponenents.databinding.BottomSheetTransferOptionsBindingImpl;
import br.com.xpinc.financecomponenents.databinding.CardShareOptionViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.CheckboxDigitalAccountActivationBindingImpl;
import br.com.xpinc.financecomponenents.databinding.CopyCellViewItemBindingImpl;
import br.com.xpinc.financecomponenents.databinding.DateOptionViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceCardTextDefaultViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceItemCellBankStatementItemBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceShortcutBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewBalanceWidgetBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewBoxInfoBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewCellFutureStatementItemBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewCellListOneLineDefaultBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewCellListWithInitialsAvatarBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewChipFilterBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewFutureInformationBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceViewTitleAndDescriptionBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FinanceXpCardBalanceViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.FooterInfoViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.InputValueBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemCellHeaderBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemCellServiceSectionBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemCellShortcutSectionBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemCellTransactionBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemPortabilitySectionBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemTransactionSkeletonBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemTransactionsBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemViewEmptyStateBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ItemViewErrorBindingImpl;
import br.com.xpinc.financecomponenents.databinding.MessageViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.PulseViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.SomaCardRefreshViewBindingImpl;
import br.com.xpinc.financecomponenents.databinding.SomaServiceShortcutBindingImpl;
import br.com.xpinc.financecomponenents.databinding.SummaryContainerInfoBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ViewErrorRetryBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ViewFinanceCellBetweenMyAccountsBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ViewOpenBankingCellListBindingImpl;
import br.com.xpinc.financecomponenents.databinding.ViewOpenBankingPaymentStatusCellListBindingImpl;
import br.com.xpinc.financecomponenents.databinding.WarningInfoViewBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(45);
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.layout.IsEnabledMessageCompanion, 1);
        sparseIntArray.put(R.layout.FlutterError, 2);
        sparseIntArray.put(R.layout.IsEnabledMessage, 3);
        sparseIntArray.put(R.layout.ColorUtils, 4);
        sparseIntArray.put(R.layout.ColorUtilsCompanion, 5);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanion, 6);
        sparseIntArray.put(R.layout.ToggleMessageCompanion, 7);
        sparseIntArray.put(R.layout.WakelockPlusApi, 8);
        sparseIntArray.put(R.layout.ToggleMessage, 9);
        sparseIntArray.put(R.layout.Messages_gKt, 10);
        sparseIntArray.put(R.layout.ArtificialStackFrames, 11);
        sparseIntArray.put(R.layout.WakelockPlusApiCodec, 12);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, 13);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, 14);
        sparseIntArray.put(R.layout.WakelockPlusApiCompanioncodec2, 15);
        sparseIntArray.put(R.layout.CoroutineDebuggingKt, 16);
        sparseIntArray.put(R.layout._BOUNDARY, 17);
        sparseIntArray.put(R.layout.ICustomTabsCallback, 18);
        sparseIntArray.put(R.layout.ICustomTabsCallbackDefault, 19);
        sparseIntArray.put(R.layout._CREATION, 20);
        sparseIntArray.put(R.layout.ICustomTabsCallbackStub, 21);
        sparseIntArray.put(R.layout.ICustomTabsServiceDefault, 22);
        sparseIntArray.put(R.layout.ICustomTabsCallbackStubProxy, 23);
        sparseIntArray.put(R.layout.ICustomTabsService, 24);
        sparseIntArray.put(R.layout.ICustomTabsService_Parcel, 25);
        sparseIntArray.put(R.layout.ICustomTabsServiceStub, 26);
        sparseIntArray.put(R.layout.IEngagementSignalsCallbackDefault, 27);
        sparseIntArray.put(R.layout.ICustomTabsServiceStubProxy, 28);
        sparseIntArray.put(R.layout.IEngagementSignalsCallback, 29);
        sparseIntArray.put(R.layout.IEngagementSignalsCallback_Parcel, 30);
        sparseIntArray.put(R.layout.IEngagementSignalsCallbackStubProxy, 31);
        sparseIntArray.put(R.layout.IEngagementSignalsCallbackStub, 32);
        sparseIntArray.put(R.layout.IPostMessageServiceDefault, 33);
        sparseIntArray.put(R.layout.IPostMessageService, 34);
        sparseIntArray.put(R.layout.IPostMessageService_Parcel, 35);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallback, 36);
        sparseIntArray.put(R.layout.IPostMessageServiceStub, 37);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallbackDefault, 38);
        sparseIntArray.put(R.layout.IPostMessageServiceStubProxy, 39);
        sparseIntArray.put(R.layout.ITrustedWebActivityServiceDefault, 40);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallback_Parcel, 41);
        sparseIntArray.put(R.layout.ITrustedWebActivityService, 42);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallbackStubProxy, 43);
        sparseIntArray.put(R.layout.ITrustedWebActivityCallbackStub, 44);
        sparseIntArray.put(R.layout.ITrustedWebActivityServiceStub, 45);
        int i = FlutterError + 27;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = ColorUtilsCompanion.get(i);
        if (i5 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i5) {
            case 1:
                if ("layout/activity_coming_soon_0".equals(tag)) {
                    return new ActivityComingSoonBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb = new StringBuilder("The tag for activity_coming_soon is invalid. Received: ");
                sb.append(tag);
                throw new IllegalArgumentException(sb.toString());
            case 2:
                if ("layout/activity_feedback_0".equals(tag)) {
                    return new ActivityFeedbackBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb2 = new StringBuilder("The tag for activity_feedback is invalid. Received: ");
                sb2.append(tag);
                throw new IllegalArgumentException(sb2.toString());
            case 3:
                if ("layout/activity_retry_0".equals(tag)) {
                    return new ActivityRetryBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb3 = new StringBuilder("The tag for activity_retry is invalid. Received: ");
                sb3.append(tag);
                throw new IllegalArgumentException(sb3.toString());
            case 4:
                if ("layout/bottom_sheet_filter_selection_0".equals(tag)) {
                    return new BottomSheetFilterSelectionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb4 = new StringBuilder("The tag for bottom_sheet_filter_selection is invalid. Received: ");
                sb4.append(tag);
                throw new IllegalArgumentException(sb4.toString());
            case 5:
                if ("layout/bottom_sheet_future_information_0".equals(tag)) {
                    return new BottomSheetFutureInformationBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb5 = new StringBuilder("The tag for bottom_sheet_future_information is invalid. Received: ");
                sb5.append(tag);
                throw new IllegalArgumentException(sb5.toString());
            case 6:
                if ("layout/bottom_sheet_term_0".equals(tag)) {
                    return new BottomSheetTermBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb6 = new StringBuilder("The tag for bottom_sheet_term is invalid. Received: ");
                sb6.append(tag);
                throw new IllegalArgumentException(sb6.toString());
            case 7:
                if (!"layout/bottom_sheet_transfer_options_0".equals(tag)) {
                    StringBuilder sb7 = new StringBuilder("The tag for bottom_sheet_transfer_options is invalid. Received: ");
                    sb7.append(tag);
                    throw new IllegalArgumentException(sb7.toString());
                }
                BottomSheetTransferOptionsBindingImpl bottomSheetTransferOptionsBindingImpl = new BottomSheetTransferOptionsBindingImpl(dataBindingComponent, view);
                int i6 = IsEnabledMessage + 51;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return bottomSheetTransferOptionsBindingImpl;
            case 8:
                if ("layout/card_share_option_view_0".equals(tag)) {
                    return new CardShareOptionViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb8 = new StringBuilder("The tag for card_share_option_view is invalid. Received: ");
                sb8.append(tag);
                throw new IllegalArgumentException(sb8.toString());
            case 9:
                if ("layout/checkbox_digital_account_activation_0".equals(tag)) {
                    return new CheckboxDigitalAccountActivationBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb9 = new StringBuilder("The tag for checkbox_digital_account_activation is invalid. Received: ");
                sb9.append(tag);
                throw new IllegalArgumentException(sb9.toString());
            case 10:
                if ("layout/copy_cell_view_item_0".equals(tag)) {
                    return new CopyCellViewItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb10 = new StringBuilder("The tag for copy_cell_view_item is invalid. Received: ");
                sb10.append(tag);
                throw new IllegalArgumentException(sb10.toString());
            case 11:
                if ("layout/date_option_view_0".equals(tag)) {
                    return new DateOptionViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb11 = new StringBuilder("The tag for date_option_view is invalid. Received: ");
                sb11.append(tag);
                throw new IllegalArgumentException(sb11.toString());
            case 12:
                if ("layout/finance_card_text_default_view_0".equals(tag)) {
                    return new FinanceCardTextDefaultViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb12 = new StringBuilder("The tag for finance_card_text_default_view is invalid. Received: ");
                sb12.append(tag);
                throw new IllegalArgumentException(sb12.toString());
            case 13:
                if ("layout/finance_item_cell_bank_statement_item_0".equals(tag)) {
                    return new FinanceItemCellBankStatementItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb13 = new StringBuilder("The tag for finance_item_cell_bank_statement_item is invalid. Received: ");
                sb13.append(tag);
                throw new IllegalArgumentException(sb13.toString());
            case 14:
                if ("layout/finance_shortcut_0".equals(tag)) {
                    return new FinanceShortcutBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb14 = new StringBuilder("The tag for finance_shortcut is invalid. Received: ");
                sb14.append(tag);
                throw new IllegalArgumentException(sb14.toString());
            case 15:
                if ("layout/finance_view_balance_widget_0".equals(tag)) {
                    return new FinanceViewBalanceWidgetBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb15 = new StringBuilder("The tag for finance_view_balance_widget is invalid. Received: ");
                sb15.append(tag);
                throw new IllegalArgumentException(sb15.toString());
            case 16:
                if ("layout/finance_view_box_info_0".equals(tag)) {
                    return new FinanceViewBoxInfoBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb16 = new StringBuilder("The tag for finance_view_box_info is invalid. Received: ");
                sb16.append(tag);
                throw new IllegalArgumentException(sb16.toString());
            case 17:
                if ("layout/finance_view_cell_future_statement_item_0".equals(tag)) {
                    return new FinanceViewCellFutureStatementItemBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb17 = new StringBuilder("The tag for finance_view_cell_future_statement_item is invalid. Received: ");
                sb17.append(tag);
                throw new IllegalArgumentException(sb17.toString());
            case 18:
                if ("layout/finance_view_cell_list_one_line_default_0".equals(tag)) {
                    return new FinanceViewCellListOneLineDefaultBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb18 = new StringBuilder("The tag for finance_view_cell_list_one_line_default is invalid. Received: ");
                sb18.append(tag);
                throw new IllegalArgumentException(sb18.toString());
            case 19:
                if ("layout/finance_view_cell_list_with_initials_avatar_0".equals(tag)) {
                    return new FinanceViewCellListWithInitialsAvatarBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb19 = new StringBuilder("The tag for finance_view_cell_list_with_initials_avatar is invalid. Received: ");
                sb19.append(tag);
                throw new IllegalArgumentException(sb19.toString());
            case 20:
                if ("layout/finance_view_chip_filter_0".equals(tag)) {
                    return new FinanceViewChipFilterBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb20 = new StringBuilder("The tag for finance_view_chip_filter is invalid. Received: ");
                sb20.append(tag);
                throw new IllegalArgumentException(sb20.toString());
            case 21:
                if ("layout/finance_view_future_information_0".equals(tag)) {
                    return new FinanceViewFutureInformationBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb21 = new StringBuilder("The tag for finance_view_future_information is invalid. Received: ");
                sb21.append(tag);
                throw new IllegalArgumentException(sb21.toString());
            case 22:
                if ("layout/finance_view_title_and_description_0".equals(tag)) {
                    return new FinanceViewTitleAndDescriptionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb22 = new StringBuilder("The tag for finance_view_title_and_description is invalid. Received: ");
                sb22.append(tag);
                throw new IllegalArgumentException(sb22.toString());
            case 23:
                if ("layout/finance_xp_card_balance_view_0".equals(tag)) {
                    return new FinanceXpCardBalanceViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb23 = new StringBuilder("The tag for finance_xp_card_balance_view is invalid. Received: ");
                sb23.append(tag);
                throw new IllegalArgumentException(sb23.toString());
            case 24:
                if ("layout/footer_info_view_0".equals(tag)) {
                    return new FooterInfoViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb24 = new StringBuilder("The tag for footer_info_view is invalid. Received: ");
                sb24.append(tag);
                throw new IllegalArgumentException(sb24.toString());
            case 25:
                if ("layout/input_value_0".equals(tag)) {
                    return new InputValueBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb25 = new StringBuilder("The tag for input_value is invalid. Received: ");
                sb25.append(tag);
                throw new IllegalArgumentException(sb25.toString());
            case 26:
                if ("layout/item_cell_header_0".equals(tag)) {
                    return new ItemCellHeaderBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb26 = new StringBuilder("The tag for item_cell_header is invalid. Received: ");
                sb26.append(tag);
                throw new IllegalArgumentException(sb26.toString());
            case 27:
                if ("layout/item_cell_service_section_0".equals(tag)) {
                    return new ItemCellServiceSectionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb27 = new StringBuilder("The tag for item_cell_service_section is invalid. Received: ");
                sb27.append(tag);
                throw new IllegalArgumentException(sb27.toString());
            case 28:
                if ("layout/item_cell_shortcut_section_0".equals(tag)) {
                    return new ItemCellShortcutSectionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb28 = new StringBuilder("The tag for item_cell_shortcut_section is invalid. Received: ");
                sb28.append(tag);
                throw new IllegalArgumentException(sb28.toString());
            case 29:
                if ("layout/item_cell_transaction_0".equals(tag)) {
                    return new ItemCellTransactionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb29 = new StringBuilder("The tag for item_cell_transaction is invalid. Received: ");
                sb29.append(tag);
                throw new IllegalArgumentException(sb29.toString());
            case 30:
                if ("layout/item_portability_section_0".equals(tag)) {
                    return new ItemPortabilitySectionBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb30 = new StringBuilder("The tag for item_portability_section is invalid. Received: ");
                sb30.append(tag);
                throw new IllegalArgumentException(sb30.toString());
            case 31:
                if (!"layout/item_transaction_skeleton_0".equals(tag)) {
                    StringBuilder sb31 = new StringBuilder("The tag for item_transaction_skeleton is invalid. Received: ");
                    sb31.append(tag);
                    throw new IllegalArgumentException(sb31.toString());
                }
                ItemTransactionSkeletonBindingImpl itemTransactionSkeletonBindingImpl = new ItemTransactionSkeletonBindingImpl(dataBindingComponent, view);
                int i8 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return itemTransactionSkeletonBindingImpl;
            case 32:
                if ("layout/item_transactions_0".equals(tag)) {
                    return new ItemTransactionsBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb32 = new StringBuilder("The tag for item_transactions is invalid. Received: ");
                sb32.append(tag);
                throw new IllegalArgumentException(sb32.toString());
            case 33:
                if ("layout/item_view_empty_state_0".equals(tag)) {
                    return new ItemViewEmptyStateBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb33 = new StringBuilder("The tag for item_view_empty_state is invalid. Received: ");
                sb33.append(tag);
                throw new IllegalArgumentException(sb33.toString());
            case 34:
                if ("layout/item_view_error_0".equals(tag)) {
                    return new ItemViewErrorBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb34 = new StringBuilder("The tag for item_view_error is invalid. Received: ");
                sb34.append(tag);
                throw new IllegalArgumentException(sb34.toString());
            case 35:
                if ("layout/message_view_0".equals(tag)) {
                    return new MessageViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb35 = new StringBuilder("The tag for message_view is invalid. Received: ");
                sb35.append(tag);
                throw new IllegalArgumentException(sb35.toString());
            case 36:
                if ("layout/pulse_view_0".equals(tag)) {
                    return new PulseViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb36 = new StringBuilder("The tag for pulse_view is invalid. Received: ");
                sb36.append(tag);
                throw new IllegalArgumentException(sb36.toString());
            case 37:
                if ("layout/simple_feedback_view_0".equals(tag)) {
                    return new SimpleFeedbackViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb37 = new StringBuilder("The tag for simple_feedback_view is invalid. Received: ");
                sb37.append(tag);
                throw new IllegalArgumentException(sb37.toString());
            case 38:
                if ("layout/soma_card_refresh_view_0".equals(tag)) {
                    return new SomaCardRefreshViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb38 = new StringBuilder("The tag for soma_card_refresh_view is invalid. Received: ");
                sb38.append(tag);
                throw new IllegalArgumentException(sb38.toString());
            case 39:
                if ("layout/soma_service_shortcut_0".equals(tag)) {
                    return new SomaServiceShortcutBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb39 = new StringBuilder("The tag for soma_service_shortcut is invalid. Received: ");
                sb39.append(tag);
                throw new IllegalArgumentException(sb39.toString());
            case 40:
                if ("layout/summary_container_info_0".equals(tag)) {
                    return new SummaryContainerInfoBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb40 = new StringBuilder("The tag for summary_container_info is invalid. Received: ");
                sb40.append(tag);
                throw new IllegalArgumentException(sb40.toString());
            case 41:
                if ("layout/view_error_retry_0".equals(tag)) {
                    return new ViewErrorRetryBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb41 = new StringBuilder("The tag for view_error_retry is invalid. Received: ");
                sb41.append(tag);
                throw new IllegalArgumentException(sb41.toString());
            case 42:
                if ("layout/view_finance_cell_between_my_accounts_0".equals(tag)) {
                    return new ViewFinanceCellBetweenMyAccountsBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb42 = new StringBuilder("The tag for view_finance_cell_between_my_accounts is invalid. Received: ");
                sb42.append(tag);
                throw new IllegalArgumentException(sb42.toString());
            case 43:
                if ("layout/view_open_banking_cell_list_0".equals(tag)) {
                    return new ViewOpenBankingCellListBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb43 = new StringBuilder("The tag for view_open_banking_cell_list is invalid. Received: ");
                sb43.append(tag);
                throw new IllegalArgumentException(sb43.toString());
            case 44:
                if ("layout/view_open_banking_payment_status_cell_list_0".equals(tag)) {
                    return new ViewOpenBankingPaymentStatusCellListBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb44 = new StringBuilder("The tag for view_open_banking_payment_status_cell_list is invalid. Received: ");
                sb44.append(tag);
                throw new IllegalArgumentException(sb44.toString());
            case 45:
                if ("layout/warning_info_view_0".equals(tag)) {
                    return new WarningInfoViewBindingImpl(dataBindingComponent, view);
                }
                StringBuilder sb45 = new StringBuilder("The tag for warning_info_view is invalid. Received: ");
                sb45.append(tag);
                throw new IllegalArgumentException(sb45.toString());
            default:
                return null;
        }
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr == null) {
            return null;
        }
        int i3 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 86 / 0;
            if (viewArr.length == 0) {
                return null;
            }
        } else if (viewArr.length == 0) {
            return null;
        }
        if (ColorUtilsCompanion.get(i) <= 0) {
            return null;
        }
        int i5 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if (viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = 0;
        if (str == null) {
            return 0;
        }
        Integer num = InnerLayoutIdLookup.FlutterError.get(str);
        if (num != null) {
            int i4 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                num.intValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iIntValue = num.intValue();
            int i5 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 / 2;
            }
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessageCompanion.get(i);
        int i5 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(16);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.legacy.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.sse.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.bindingadapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 37 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        static final SparseArray<String> IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(5);
            IsEnabledMessageCompanion = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "description");
            sparseArray.put(2, "title");
            sparseArray.put(3, "viewmodel");
            sparseArray.put(4, "vm");
            int i = ColorUtilsCompanion + 81;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 0 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> FlutterError;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(45);
            FlutterError = map;
            map.put("layout/activity_coming_soon_0", Integer.valueOf(R.layout.IsEnabledMessageCompanion));
            map.put("layout/activity_feedback_0", Integer.valueOf(R.layout.FlutterError));
            map.put("layout/activity_retry_0", Integer.valueOf(R.layout.IsEnabledMessage));
            map.put("layout/bottom_sheet_filter_selection_0", Integer.valueOf(R.layout.ColorUtils));
            map.put("layout/bottom_sheet_future_information_0", Integer.valueOf(R.layout.ColorUtilsCompanion));
            map.put("layout/bottom_sheet_term_0", Integer.valueOf(R.layout.WakelockPlusApiCompanion));
            map.put("layout/bottom_sheet_transfer_options_0", Integer.valueOf(R.layout.ToggleMessageCompanion));
            map.put("layout/card_share_option_view_0", Integer.valueOf(R.layout.WakelockPlusApi));
            map.put("layout/checkbox_digital_account_activation_0", Integer.valueOf(R.layout.ToggleMessage));
            map.put("layout/copy_cell_view_item_0", Integer.valueOf(R.layout.Messages_gKt));
            map.put("layout/date_option_view_0", Integer.valueOf(R.layout.ArtificialStackFrames));
            map.put("layout/finance_card_text_default_view_0", Integer.valueOf(R.layout.WakelockPlusApiCodec));
            map.put("layout/finance_item_cell_bank_statement_item_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0));
            map.put("layout/finance_shortcut_0", Integer.valueOf(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1));
            map.put("layout/finance_view_balance_widget_0", Integer.valueOf(R.layout.WakelockPlusApiCompanioncodec2));
            map.put("layout/finance_view_box_info_0", Integer.valueOf(R.layout.CoroutineDebuggingKt));
            map.put("layout/finance_view_cell_future_statement_item_0", Integer.valueOf(R.layout._BOUNDARY));
            map.put("layout/finance_view_cell_list_one_line_default_0", Integer.valueOf(R.layout.ICustomTabsCallback));
            map.put("layout/finance_view_cell_list_with_initials_avatar_0", Integer.valueOf(R.layout.ICustomTabsCallbackDefault));
            map.put("layout/finance_view_chip_filter_0", Integer.valueOf(R.layout._CREATION));
            map.put("layout/finance_view_future_information_0", Integer.valueOf(R.layout.ICustomTabsCallbackStub));
            map.put("layout/finance_view_title_and_description_0", Integer.valueOf(R.layout.ICustomTabsServiceDefault));
            map.put("layout/finance_xp_card_balance_view_0", Integer.valueOf(R.layout.ICustomTabsCallbackStubProxy));
            map.put("layout/footer_info_view_0", Integer.valueOf(R.layout.ICustomTabsService));
            map.put("layout/input_value_0", Integer.valueOf(R.layout.ICustomTabsService_Parcel));
            map.put("layout/item_cell_header_0", Integer.valueOf(R.layout.ICustomTabsServiceStub));
            map.put("layout/item_cell_service_section_0", Integer.valueOf(R.layout.IEngagementSignalsCallbackDefault));
            map.put("layout/item_cell_shortcut_section_0", Integer.valueOf(R.layout.ICustomTabsServiceStubProxy));
            map.put("layout/item_cell_transaction_0", Integer.valueOf(R.layout.IEngagementSignalsCallback));
            map.put("layout/item_portability_section_0", Integer.valueOf(R.layout.IEngagementSignalsCallback_Parcel));
            map.put("layout/item_transaction_skeleton_0", Integer.valueOf(R.layout.IEngagementSignalsCallbackStubProxy));
            map.put("layout/item_transactions_0", Integer.valueOf(R.layout.IEngagementSignalsCallbackStub));
            map.put("layout/item_view_empty_state_0", Integer.valueOf(R.layout.IPostMessageServiceDefault));
            map.put("layout/item_view_error_0", Integer.valueOf(R.layout.IPostMessageService));
            map.put("layout/message_view_0", Integer.valueOf(R.layout.IPostMessageService_Parcel));
            map.put("layout/pulse_view_0", Integer.valueOf(R.layout.ITrustedWebActivityCallback));
            map.put("layout/simple_feedback_view_0", Integer.valueOf(R.layout.IPostMessageServiceStub));
            map.put("layout/soma_card_refresh_view_0", Integer.valueOf(R.layout.ITrustedWebActivityCallbackDefault));
            map.put("layout/soma_service_shortcut_0", Integer.valueOf(R.layout.IPostMessageServiceStubProxy));
            map.put("layout/summary_container_info_0", Integer.valueOf(R.layout.ITrustedWebActivityServiceDefault));
            map.put("layout/view_error_retry_0", Integer.valueOf(R.layout.ITrustedWebActivityCallback_Parcel));
            map.put("layout/view_finance_cell_between_my_accounts_0", Integer.valueOf(R.layout.ITrustedWebActivityService));
            map.put("layout/view_open_banking_cell_list_0", Integer.valueOf(R.layout.ITrustedWebActivityCallbackStubProxy));
            map.put("layout/view_open_banking_payment_status_cell_list_0", Integer.valueOf(R.layout.ITrustedWebActivityCallbackStub));
            map.put("layout/warning_info_view_0", Integer.valueOf(R.layout.ITrustedWebActivityServiceStub));
            int i = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
