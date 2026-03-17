package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler;

import android.content.res.Resources;
import br.com.xpinc.finance.investment.account.home.R;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeSections;
import br.com.xpinc.financecomponenents.patterns.IMarginStrategy;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections;
import br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/recycler/VerticalMarginStrategy;", "Lbr/com/xpinc/financecomponenents/patterns/IMarginStrategy;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;", "p1", "p2", "Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "IsEnabledMessageCompanion", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "IsEnabledMessage", "(ILbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "()Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "FlutterError", "ColorUtils", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSections;)Lbr/com/xpinc/financecomponenents/recycler/home/model/OutRectSpacing;", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalMarginStrategy implements IMarginStrategy {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources FlutterError;

    public VerticalMarginStrategy(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = resources;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessageCompanion(int p0, IHomeSections p1, IHomeSections p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p1 == InvestmentAccountHomeSections.TITLE) {
            return FlutterError(p0, p2);
        }
        if (p1 != InvestmentAccountHomeSections.TRANSACTIONS) {
            StringBuilder sb = new StringBuilder("This currentItemViewType: ");
            sb.append(p1);
            sb.append(" should no be treated here");
            throw new RuntimeException(sb.toString());
        }
        int i4 = IsEnabledMessage + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return ColorUtilsCompanion(p2);
        }
        int i5 = 8 / 0;
        return ColorUtilsCompanion(p2);
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMarginStrategy
    public final OutRectSpacing IsEnabledMessage(int p0, IHomeSections p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (p1 == InvestmentAccountHomeSections.SHORTCUT) {
            return IsEnabledMessage();
        }
        if (p1 == InvestmentAccountHomeSections.ASSISTANCE) {
            int i2 = ColorUtils + 27;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return FlutterError();
            }
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p1 == InvestmentAccountHomeSections.BANK_CARD) {
            int i3 = IsEnabledMessage + 89;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return ColorUtils();
        }
        StringBuilder sb = new StringBuilder("This currentItemViewType: ");
        sb.append(p1);
        sb.append(" should no be treated here");
        throw new RuntimeException(sb.toString());
    }

    private final OutRectSpacing IsEnabledMessage() {
        int i = 2 % 2;
        OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.ColorUtils), 0, 0, 0, 14, null);
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return outRectSpacing;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final OutRectSpacing FlutterError() {
        int i = 2 % 2;
        OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion), this.FlutterError.getDimensionPixelOffset(R.dimen.FlutterError), 0, 0, 12, null);
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return outRectSpacing;
        }
        throw null;
    }

    private final OutRectSpacing FlutterError(int p0, IHomeSections p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (p0 == 0) {
            return new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.ColorUtils), this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion), 0, 0, 12, null);
        }
        if (p1 == InvestmentAccountHomeSections.TITLE) {
            return new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.ColorUtilsCompanion), 0, 0, 0, 14, null);
        }
        if (p1 == InvestmentAccountHomeSections.ASSISTANCE) {
            OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessage), 0, 0, 0, 14, null);
            int i3 = ColorUtils + 45;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return outRectSpacing;
            }
            int i4 = 3 / 2;
            return outRectSpacing;
        }
        return new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.IsEnabledMessageCompanion), 0, 0, 0, 14, null);
    }

    private final OutRectSpacing ColorUtils() {
        int i = 2 % 2;
        OutRectSpacing outRectSpacing = new OutRectSpacing(this.FlutterError.getDimensionPixelOffset(R.dimen.ToggleMessage), 0, 0, 0, 14, null);
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return outRectSpacing;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing ColorUtilsCompanion(br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy.IsEnabledMessage
            int r3 = r3 + 65
            int r4 = r3 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy.ColorUtils = r4
            int r3 = r3 % r2
            if (r3 != 0) goto L1b
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeSections r3 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeSections.TRANSACTIONS
            r4 = 63
            int r4 = r4 / 0
            if (r1 != r3) goto L34
            goto L1f
        L1b:
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeSections r3 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeSections.TRANSACTIONS
            if (r1 != r3) goto L34
        L1f:
            br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing r1 = new br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing
            android.content.res.Resources r3 = r0.FlutterError
            int r4 = br.com.xpinc.finance.investment.account.home.R.dimen.IsEnabledMessage
            int r5 = r3.getDimensionPixelOffset(r4)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 14
            r10 = 0
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            goto L52
        L34:
            br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing r1 = new br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing
            android.content.res.Resources r3 = r0.FlutterError
            int r4 = br.com.xpinc.finance.investment.account.home.R.dimen.Messages_gKt
            int r12 = r3.getDimensionPixelOffset(r4)
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 14
            r17 = 0
            r11 = r1
            r11.<init>(r12, r13, r14, r15, r16, r17)
            int r3 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy.ColorUtils
            int r3 = r3 + 25
            int r4 = r3 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy.IsEnabledMessage = r4
            int r3 = r3 % r2
        L52:
            int r3 = br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy.IsEnabledMessage
            int r3 = r3 + 25
            int r4 = r3 % 128
            br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy.ColorUtils = r4
            int r3 = r3 % r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.VerticalMarginStrategy.ColorUtilsCompanion(br.com.xpinc.financecomponenents.recycler.home.model.IHomeSections):br.com.xpinc.financecomponenents.recycler.home.model.OutRectSpacing");
    }
}
