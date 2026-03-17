package br.com.xp.carteira;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray ColorUtils = new SparseIntArray(0);
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = ColorUtilsCompanion + 107;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (ColorUtils.get(i) > 0 && view.getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i5 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        int i2 = 2 % 2;
        if (viewArr == null) {
            return null;
        }
        int i3 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (viewArr.length == 0 || ColorUtils.get(i) <= 0) {
            return null;
        }
        int i5 = IsEnabledMessageCompanion + 39;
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
        if (str != null) {
            Integer num = InnerLayoutIdLookup.IsEnabledMessage.get(str);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.IsEnabledMessage.get(i);
        if (i4 == 0) {
            return str;
        }
        int i5 = 47 / 0;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(96);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.main.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.notificationcenter.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.productoperations.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.push.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.selectionfilter.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.legacy.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.xpviewcomponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.antifraud.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.antifraud.sse.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.commons.security.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.credit.component.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.databinding.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.deeplinkhandler.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.di.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.digitalaccount.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.allowlist.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.bottomsheet.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.error.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.extensions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.financecomponents.otp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.investment.account.home.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.pix.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.service.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transfer.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transfer.service.commons.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.lobby.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.receipt.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.scheduled_list.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ted.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.finance.transference.ui.components.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financecomponenents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.contacts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.financeui.bankcontacts.model.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.global.customeradditionalquestions.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.global.security.antifraud.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.bindingadapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.mvp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.webview.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.facialbiometrics.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.feedback.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.mygoalprojection.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_charge.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_receipts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.selectkeytype.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.withdraw.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.preferencecenter.DataBinderMapperImpl());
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
        arrayList.add(new br.com.xpinc.widgets.cache.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.core.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.widgets.shared.DataBinderMapperImpl());
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return arrayList;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        private static int ColorUtilsCompanion = 1;
        static final SparseArray<String> IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(30);
            IsEnabledMessage = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionCardControl");
            sparseArray.put(2, "actionControl");
            sparseArray.put(3, "activityVM");
            sparseArray.put(4, "activityViewModel");
            sparseArray.put(5, "adapter");
            sparseArray.put(6, "barChatAdapter");
            sparseArray.put(7, "candle");
            sparseArray.put(8, "clickCardControl");
            sparseArray.put(9, "contract");
            sparseArray.put(10, "control");
            sparseArray.put(11, "description");
            sparseArray.put(12, "dynamic");
            sparseArray.put(13, TtmlNode.END);
            sparseArray.put(14, "indexListener");
            sparseArray.put(15, "indexerChangeListener");
            sparseArray.put(16, "isContainerVisible");
            sparseArray.put(17, "renderer");
            sparseArray.put(18, "riskColor");
            sparseArray.put(19, "start");
            sparseArray.put(20, "text");
            sparseArray.put(21, "textSelectedListener");
            sparseArray.put(22, "title");
            sparseArray.put(23, "viewModel");
            sparseArray.put(24, "viewmodel");
            sparseArray.put(25, "vm");
            sparseArray.put(26, "vmMain");
            sparseArray.put(27, "vo");
            sparseArray.put(28, "vo1");
            sparseArray.put(29, "wd");
            int i = ColorUtilsCompanion + 99;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 4 / 0;
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int FlutterError;
        static final HashMap<String, Integer> IsEnabledMessage = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = FlutterError + 77;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
