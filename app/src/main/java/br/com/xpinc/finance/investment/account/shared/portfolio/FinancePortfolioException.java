package br.com.xpinc.finance.investment.account.shared.portfolio;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB!\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n"}, d2 = {"Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioException;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;)V", "Timeout", "ItemLoadError", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioException$ItemLoadError;", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioException$Timeout;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FinancePortfolioException extends Throwable {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinancePortfolioException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                defaultConstructorMarker2.hashCode();
                throw null;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 35;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 63 / 0;
            }
            int i5 = 2 % 2;
            th = null;
        }
        this(str, th, defaultConstructorMarker2);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioException$Timeout;", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioException;", "", "p0", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Timeout extends FinancePortfolioException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Timeout(String str) {
            super(str, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(str, "");
        }
    }

    private FinancePortfolioException(String str) {
        super(str);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioException$ItemLoadError;", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioException;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ItemLoadError extends FinancePortfolioException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemLoadError(Throwable th) {
            super(null, th, 1, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(th, "");
        }
    }

    public /* synthetic */ FinancePortfolioException(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
