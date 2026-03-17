package br.com.xp.main;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.databinding.DataBinderMapper;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final SparseIntArray IsEnabledMessageCompanion = new SparseIntArray(0);

    static {
        int i = FlutterError + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r3.getTag() != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        throw new java.lang.RuntimeException("view must have a tag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r3.getTag() != null) goto L14;
     */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r2, android.view.View r3, int r4) {
        /*
            r1 = this;
            r2 = 2
            int r0 = r2 % r2
            android.util.SparseIntArray r0 = br.com.xp.main.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r4 = r0.get(r4)
            if (r4 <= 0) goto L30
            int r4 = br.com.xp.main.DataBinderMapperImpl.ColorUtilsCompanion
            int r4 = r4 + 83
            int r0 = r4 % 128
            br.com.xp.main.DataBinderMapperImpl.ColorUtils = r0
            int r4 = r4 % r2
            if (r4 != 0) goto L21
            java.lang.Object r3 = r3.getTag()
            r4 = 30
            int r4 = r4 / 0
            if (r3 == 0) goto L28
            goto L30
        L21:
            java.lang.Object r3 = r3.getTag()
            if (r3 == 0) goto L28
            goto L30
        L28:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "view must have a tag"
            r2.<init>(r3)
            throw r2
        L30:
            int r3 = br.com.xp.main.DataBinderMapperImpl.ColorUtilsCompanion
            int r3 = r3 + 81
            int r4 = r3 % 128
            br.com.xp.main.DataBinderMapperImpl.ColorUtils = r4
            int r3 = r3 % r2
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View, int):androidx.databinding.ViewDataBinding");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // androidx.databinding.DataBinderMapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.databinding.ViewDataBinding getDataBinder(androidx.databinding.DataBindingComponent r4, android.view.View[] r5, int r6) {
        /*
            r3 = this;
            r4 = 2
            int r0 = r4 % r4
            int r0 = br.com.xp.main.DataBinderMapperImpl.ColorUtilsCompanion
            int r1 = r0 + 67
            int r2 = r1 % 128
            br.com.xp.main.DataBinderMapperImpl.ColorUtils = r2
            int r1 = r1 % r4
            r2 = 0
            if (r1 == 0) goto L3f
            if (r5 == 0) goto L3e
            int r0 = r0 + 51
            int r1 = r0 % 128
            br.com.xp.main.DataBinderMapperImpl.ColorUtils = r1
            int r0 = r0 % r4
            r4 = 0
            if (r0 != 0) goto L22
            int r0 = r5.length
            r1 = 40
            int r1 = r1 / r4
            if (r0 == 0) goto L3e
            goto L25
        L22:
            int r0 = r5.length
            if (r0 == 0) goto L3e
        L25:
            android.util.SparseIntArray r0 = br.com.xp.main.DataBinderMapperImpl.IsEnabledMessageCompanion
            int r6 = r0.get(r6)
            if (r6 <= 0) goto L3e
            r4 = r5[r4]
            java.lang.Object r4 = r4.getTag()
            if (r4 == 0) goto L36
            goto L3e
        L36:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "view must have a tag"
            r4.<init>(r5)
            throw r4
        L3e:
            return r2
        L3f:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.DataBinderMapperImpl.getDataBinder(androidx.databinding.DataBindingComponent, android.view.View[], int):androidx.databinding.ViewDataBinding");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (str == null) {
            int i5 = i2 + 15;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }
        Integer num = InnerLayoutIdLookup.IsEnabledMessageCompanion.get(str);
        if (num == null) {
            return 0;
        }
        int i7 = ColorUtilsCompanion + 77;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        int iIntValue = num.intValue();
        if (i8 == 0) {
            int i9 = 89 / 0;
        }
        return iIntValue;
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = InnerBrLookup.ColorUtilsCompanion.get(i);
        int i5 = ColorUtilsCompanion + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        int i = 2 % 2;
        ArrayList arrayList = new ArrayList(82);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.dynamic.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.notificationcenter.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.push.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.shared.DataBinderMapperImpl());
        arrayList.add(new br.com.xp.xpviewcomponents.DataBinderMapperImpl());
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
        arrayList.add(new br.com.xpinc.mobile.commons.rasp.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.commons.session.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cards.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.cells.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.feedback.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.filters.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.transactionauth.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.widgets.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.mobile.soma.xpComponents.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_charge.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.pix_receipts.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.selectkeytype.DataBinderMapperImpl());
        arrayList.add(new br.com.xpinc.pix.withdraw.DataBinderMapperImpl());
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
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return arrayList;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerBrLookup {
        static final SparseArray<String> ColorUtilsCompanion;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(29);
            ColorUtilsCompanion = sparseArray;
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
            sparseArray.put(24, "vm");
            sparseArray.put(25, "vmMain");
            sparseArray.put(26, "vo");
            sparseArray.put(27, "vo1");
            sparseArray.put(28, "wd");
            int i = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class InnerLayoutIdLookup {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final HashMap<String, Integer> IsEnabledMessageCompanion = new HashMap<>(0);

        private InnerLayoutIdLookup() {
        }

        static {
            int i = ColorUtilsCompanion + 5;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
