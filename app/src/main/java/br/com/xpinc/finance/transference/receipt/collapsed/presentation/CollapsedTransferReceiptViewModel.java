package br.com.xpinc.finance.transference.receipt.collapsed.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.transference.receipt.collapsed.domain.analytics.ICollapsedTransferReceiptAnalytics;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptState;
import br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\u000f\u001a\u00020\t\"\u0004\b\u0000\u0010\r2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/transference/receipt/collapsed/presentation/CollapsedTransferReceiptViewModel;", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptViewModel;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p0", "Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/ICollapsedTransferReceiptAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/ICollapsedTransferReceiptAnalytics;)V", "", "onCreate", "()V", "FlutterError", "T", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "ColorUtils", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;)V", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "Lbr/com/xpinc/finance/transference/receipt/collapsed/domain/analytics/ICollapsedTransferReceiptAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollapsedTransferReceiptViewModel extends BaseCollapsedReceiptViewModel implements IActionClickListener {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ICollapsedTransferReceiptAnalytics ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ReceiptVO FlutterError;

    @Inject
    public CollapsedTransferReceiptViewModel(ReceiptVO receiptVO, ICollapsedTransferReceiptAnalytics iCollapsedTransferReceiptAnalytics) {
        Intrinsics.checkNotNullParameter(iCollapsedTransferReceiptAnalytics, "");
        this.FlutterError = receiptVO;
        this.ColorUtils = iCollapsedTransferReceiptAnalytics;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseViewModel
    public final void onCreate() {
        BaseCollapsedReceiptState.PopulateView populateView;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        this.ColorUtils.ColorUtilsCompanion();
        MutableLiveData<BaseCollapsedReceiptState> mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        ReceiptVO receiptVO = this.FlutterError;
        if (receiptVO != null) {
            populateView = new BaseCollapsedReceiptState.PopulateView(receiptVO, receiptVO.getSections().getItemsToShow());
        } else {
            int i4 = ColorUtilsCompanion + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            populateView = null;
        }
        mutableLiveDataToggleMessageCompanion.setValue(populateView);
        ColorUtilsCompanion(this.FlutterError);
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel
    public final void FlutterError() {
        BaseCollapsedReceiptState.OpenReceipt openReceipt;
        int i = 2 % 2;
        this.ColorUtils.ColorUtils();
        MutableLiveData<BaseCollapsedReceiptState> mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        ReceiptVO receiptVOToggleMessage = ToggleMessage();
        if (receiptVOToggleMessage != null) {
            openReceipt = new BaseCollapsedReceiptState.OpenReceipt(receiptVOToggleMessage, false);
            int i2 = ColorUtilsCompanion + 43;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        } else {
            openReceipt = null;
        }
        mutableLiveDataToggleMessageCompanion.setValue(openReceipt);
        int i4 = ColorUtils + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel
    public final <T> void ColorUtils(ActionViewData<T> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError();
        ToggleMessageCompanion().setValue(new BaseCollapsedReceiptState.ExecuteCallToAction(p0));
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptViewModel
    public final void ColorUtils() {
        BaseCollapsedReceiptState.OpenReceipt openReceipt;
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessageCompanion();
        MutableLiveData<BaseCollapsedReceiptState> mutableLiveDataToggleMessageCompanion = ToggleMessageCompanion();
        ReceiptVO receiptVOToggleMessage = ToggleMessage();
        if (receiptVOToggleMessage != null) {
            openReceipt = new BaseCollapsedReceiptState.OpenReceipt(receiptVOToggleMessage, true);
            int i4 = ColorUtils + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            openReceipt = null;
        }
        mutableLiveDataToggleMessageCompanion.setValue(openReceipt);
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IActionClickListener
    public final void ColorUtilsCompanion(IHomeAction p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
