package br.com.xpinc.financecomponenents.recycler.viewholder;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import br.com.xpinc.financecomponenents.recycler.home.model.BankCardSection;
import com.xpinc.soma.cards.SomaCardBankInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cards/SomaCardBankInfo;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "<init>", "(Lcom/xpinc/soma/cards/SomaCardBankInfo;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/BankCardSection;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/BankCardSection;)V", "Lcom/xpinc/soma/cards/SomaCardBankInfo;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankCardSectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final SomaCardBankInfo ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IActionClickListener ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankCardSectionViewHolder(SomaCardBankInfo somaCardBankInfo, IActionClickListener iActionClickListener) {
        super(somaCardBankInfo);
        Intrinsics.checkNotNullParameter(somaCardBankInfo, "");
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.ColorUtilsCompanion = somaCardBankInfo;
        this.ColorUtils = iActionClickListener;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardSectionViewHolder;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static BankCardSectionViewHolder ColorUtilsCompanion(Context p0, IActionClickListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            BankCardSectionViewHolder bankCardSectionViewHolder = new BankCardSectionViewHolder(new SomaCardBankInfo(new ContextThemeWrapper(p0, R.style.WakelockPlusApi), null, 0, 0, 14, null), p1);
            int i2 = IsEnabledMessageCompanion + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return bankCardSectionViewHolder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Unit FlutterError(BankCardSectionViewHolder bankCardSectionViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(bankCardSectionViewHolder, "");
            bankCardSectionViewHolder.ColorUtils.ColorUtilsCompanion(OnBankCardAction.CopyAccountClicked.INSTANCE);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankCardSectionViewHolder, "");
        bankCardSectionViewHolder.ColorUtils.ColorUtilsCompanion(OnBankCardAction.CopyAccountClicked.INSTANCE);
        Unit unit2 = Unit.INSTANCE;
        int i3 = FlutterError + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(BankCardSection p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaCardBankInfo somaCardBankInfo = this.ColorUtilsCompanion;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.setMargins(somaCardBankInfo.getResources().getDimensionPixelOffset(R.dimen.FlutterError), 0, somaCardBankInfo.getResources().getDimensionPixelOffset(R.dimen.FlutterError), 0);
        somaCardBankInfo.setLayoutParams(marginLayoutParams);
        somaCardBankInfo.setInstitution(p0.getBank());
        somaCardBankInfo.setAccount(p0.getAccount());
        somaCardBankInfo.setBranch(p0.getBranch());
        somaCardBankInfo.setOnBankAccountCopied(new Function0() { // from class: br.com.xpinc.financecomponenents.recycler.viewholder.BankCardSectionViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    BankCardSectionViewHolder.ColorUtilsCompanion(this.ColorUtils);
                    throw null;
                }
                Unit unitColorUtilsCompanion = BankCardSectionViewHolder.ColorUtilsCompanion(this.ColorUtils);
                int i4 = ColorUtilsCompanion + 71;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        });
        somaCardBankInfo.setOnBankBranchCopied(new Function0() { // from class: br.com.xpinc.financecomponenents.recycler.viewholder.BankCardSectionViewHolder$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = BankCardSectionViewHolder.IsEnabledMessageCompanion(this.ColorUtils);
                int i5 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = IsEnabledMessage + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(BankCardSectionViewHolder bankCardSectionViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankCardSectionViewHolder, "");
            bankCardSectionViewHolder.ColorUtils.ColorUtilsCompanion(OnBankCardAction.CopyBranchClicked.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(bankCardSectionViewHolder, "");
        bankCardSectionViewHolder.ColorUtils.ColorUtilsCompanion(OnBankCardAction.CopyBranchClicked.INSTANCE);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    static {
        int i = ColorUtils + 87;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BankCardSectionViewHolder bankCardSectionViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(bankCardSectionViewHolder);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(BankCardSectionViewHolder bankCardSectionViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(bankCardSectionViewHolder);
        }
        ColorUtils(bankCardSectionViewHolder);
        throw null;
    }
}
