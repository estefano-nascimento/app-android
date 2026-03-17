package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeSections;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.ShortcutAdapter;
import br.com.xpinc.financecomponenents.recycler.home.model.AssistanceSection;
import br.com.xpinc.financecomponenents.recycler.home.model.AssistanceSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.model.BankCardSection;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.financecomponenents.recycler.home.model.ShortcutSection;
import br.com.xpinc.financecomponenents.recycler.home.model.TitleSection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionMenu;
import br.com.xpinc.financecomponenents.recycler.home.sections.ShortcutSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.sections.TitleSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.sections.TransactionItemViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionsAdapter;
import br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionsTheme;
import br.com.xpinc.financecomponenents.recycler.viewholder.BankCardSectionViewHolder;
import io.flutter.plugins.webviewflutter.ResultCompat;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\u0017\u001a\u00020\u001c8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001fR\u001b\u0010\u001d\u001a\u00020 8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u0017\u0010!"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/recycler/InvestmentAccountHomeOptionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "IsEnabledMessage", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "ColorUtils", "FlutterError", "Ljava/util/List;", "Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "()Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;", "()Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionsAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeOptionsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private List<? extends IHomeSection> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IActionClickListener ColorUtils;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i5)) | i9 | (~(i8 | i5));
        int i11 = ~i5;
        int i12 = (~(i11 | i8 | i3)) | (~(i7 | i11 | i));
        int i13 = i3 + i + i4 + ((-195996979) * i6) + ((-904719387) * i2);
        int i14 = i13 * i13;
        int i15 = (i3 * 1886715248) + 940376064 + (1886715248 * i) + (i10 * (-42925423)) + (i9 * (-42925423)) + ((-42925423) * i12) + (1843789824 * i4) + ((-1389494272) * i6) + (1623064576 * i2) + (1510801408 * i14);
        int i16 = (i3 * 1590984816) + 1398186415 + (i * 1590984816) + (i10 * 737) + (i9 * 737) + (i12 * 737) + (i4 * 1590985553) + (i6 * (-1025631779)) + (i2 * 1121679989) + (i14 * 622657536);
        if (i15 + (i16 * i16 * (-1928134656)) == 1) {
            return FlutterError(objArr);
        }
        InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter = (InvestmentAccountHomeOptionsAdapter) objArr[0];
        int i17 = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeOptionsAdapter, "");
        ShortcutAdapter shortcutAdapter = new ShortcutAdapter(investmentAccountHomeOptionsAdapter.ColorUtils);
        int i18 = ColorUtils + 83;
        ToggleMessage = i18 % 128;
        int i19 = i18 % 2;
        return shortcutAdapter;
    }

    public InvestmentAccountHomeOptionsAdapter(IActionClickListener iActionClickListener) {
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.ColorUtils = iActionClickListener;
        this.IsEnabledMessage = CollectionsKt.emptyList();
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.InvestmentAccountHomeOptionsAdapter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 89;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ShortcutAdapter shortcutAdapterIsEnabledMessageCompanion = InvestmentAccountHomeOptionsAdapter.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                int i4 = FlutterError + 39;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return shortcutAdapterIsEnabledMessageCompanion;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.recycler.InvestmentAccountHomeOptionsAdapter$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 55;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    InvestmentAccountHomeOptionsAdapter.ColorUtilsCompanion(this.IsEnabledMessage);
                    throw null;
                }
                TransactionsAdapter transactionsAdapterColorUtilsCompanion = InvestmentAccountHomeOptionsAdapter.ColorUtilsCompanion(this.IsEnabledMessage);
                int i3 = IsEnabledMessageCompanion + 83;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return transactionsAdapterColorUtilsCompanion;
            }
        });
    }

    private final ShortcutAdapter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ShortcutAdapter shortcutAdapter = (ShortcutAdapter) this.IsEnabledMessageCompanion.getValue();
        int i4 = ToggleMessage + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return shortcutAdapter;
    }

    private final TransactionsAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TransactionsAdapter transactionsAdapter = (TransactionsAdapter) this.ColorUtilsCompanion.getValue();
        int i4 = ColorUtils + 99;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return transactionsAdapter;
    }

    private static final TransactionsAdapter ColorUtils(InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountHomeOptionsAdapter, "");
        TransactionsAdapter transactionsAdapter = new TransactionsAdapter(investmentAccountHomeOptionsAdapter.ColorUtils, TransactionsTheme.Inverse.INSTANCE);
        int i2 = ColorUtils + 39;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return transactionsAdapter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.size();
        }
        this.IsEnabledMessage.size();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            boolean z = this.IsEnabledMessage.get(p0) instanceof TitleSection;
            obj.hashCode();
            throw null;
        }
        IHomeSection iHomeSection = this.IsEnabledMessage.get(p0);
        if (iHomeSection instanceof TitleSection) {
            return InvestmentAccountHomeSections.TITLE.ordinal();
        }
        if (iHomeSection instanceof ShortcutSection) {
            int i3 = ColorUtils + 107;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return InvestmentAccountHomeSections.SHORTCUT.ordinal();
            }
            int i4 = 60 / 0;
            return InvestmentAccountHomeSections.SHORTCUT.ordinal();
        }
        if (iHomeSection instanceof TransactionSectionMenu) {
            int i5 = ToggleMessage + 69;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return InvestmentAccountHomeSections.TRANSACTIONS.ordinal();
            }
            InvestmentAccountHomeSections.TRANSACTIONS.ordinal();
            throw null;
        }
        if (iHomeSection instanceof BankCardSection) {
            return InvestmentAccountHomeSections.BANK_CARD.ordinal();
        }
        if (!(!(iHomeSection instanceof AssistanceSection))) {
            return InvestmentAccountHomeSections.ASSISTANCE.ordinal();
        }
        StringBuilder sb = new StringBuilder("Unknown viewType as ");
        sb.append(p0);
        throw new RuntimeException(sb.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == InvestmentAccountHomeSections.TITLE.ordinal()) {
            TitleSectionViewHolder.Companion companion = TitleSectionViewHolder.INSTANCE;
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            return TitleSectionViewHolder.Companion.IsEnabledMessage(context);
        }
        if (p1 == InvestmentAccountHomeSections.SHORTCUT.ordinal()) {
            ShortcutSectionViewHolder.Companion companion2 = ShortcutSectionViewHolder.INSTANCE;
            Context context2 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            return ShortcutSectionViewHolder.Companion.IsEnabledMessageCompanion(context2, p0, IsEnabledMessage());
        }
        if (p1 == InvestmentAccountHomeSections.TRANSACTIONS.ordinal()) {
            int i2 = ToggleMessage + 15;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                TransactionItemViewHolder.Companion companion3 = TransactionItemViewHolder.INSTANCE;
                Context context3 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "");
                return TransactionItemViewHolder.Companion.ColorUtils(context3, IsEnabledMessageCompanion());
            }
            TransactionItemViewHolder.Companion companion4 = TransactionItemViewHolder.INSTANCE;
            Context context4 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            TransactionItemViewHolder.Companion.ColorUtils(context4, IsEnabledMessageCompanion());
            throw null;
        }
        if (p1 != InvestmentAccountHomeSections.BANK_CARD.ordinal()) {
            if (p1 != InvestmentAccountHomeSections.ASSISTANCE.ordinal()) {
                throw new RuntimeException("Unknown viewType");
            }
            AssistanceSectionViewHolder.Companion companion5 = AssistanceSectionViewHolder.INSTANCE;
            Context context5 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "");
            return AssistanceSectionViewHolder.Companion.ColorUtils(context5, this.ColorUtils);
        }
        int i3 = ColorUtils + 63;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        BankCardSectionViewHolder.Companion companion6 = BankCardSectionViewHolder.INSTANCE;
        Context context6 = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "");
        return BankCardSectionViewHolder.Companion.ColorUtilsCompanion(context6, this.ColorUtils);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof ShortcutSectionViewHolder) {
            IHomeSection iHomeSection = this.IsEnabledMessage.get(p1);
            Intrinsics.checkNotNull(iHomeSection, "");
            ((ShortcutSectionViewHolder) p0).IsEnabledMessage((ShortcutSection) iHomeSection);
            return;
        }
        if (p0 instanceof TitleSectionViewHolder) {
            IHomeSection iHomeSection2 = this.IsEnabledMessage.get(p1);
            Intrinsics.checkNotNull(iHomeSection2, "");
            ((TitleSectionViewHolder) p0).FlutterError((TitleSection) iHomeSection2);
            int i2 = ColorUtils + 27;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        if (p0 instanceof TransactionItemViewHolder) {
            int i4 = ColorUtils + 107;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                IHomeSection iHomeSection3 = this.IsEnabledMessage.get(p1);
                Intrinsics.checkNotNull(iHomeSection3, "");
                ((TransactionItemViewHolder) p0).IsEnabledMessage((TransactionSectionMenu) iHomeSection3);
                return;
            } else {
                IHomeSection iHomeSection4 = this.IsEnabledMessage.get(p1);
                Intrinsics.checkNotNull(iHomeSection4, "");
                ((TransactionItemViewHolder) p0).IsEnabledMessage((TransactionSectionMenu) iHomeSection4);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        if (p0 instanceof BankCardSectionViewHolder) {
            int i5 = ColorUtils + 69;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            IHomeSection iHomeSection5 = this.IsEnabledMessage.get(p1);
            Intrinsics.checkNotNull(iHomeSection5, "");
            ((BankCardSectionViewHolder) p0).ColorUtilsCompanion((BankCardSection) iHomeSection5);
            return;
        }
        if (!(p0 instanceof AssistanceSectionViewHolder)) {
            StringBuilder sb = new StringBuilder("Unknown viewHolder at ");
            sb.append(p1);
            throw new RuntimeException(sb.toString());
        }
        IHomeSection iHomeSection6 = this.IsEnabledMessage.get(p1);
        Intrinsics.checkNotNull(iHomeSection6, "");
        ((AssistanceSectionViewHolder) p0).bind((AssistanceSection) iHomeSection6);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter = (InvestmentAccountHomeOptionsAdapter) objArr[0];
        List<? extends IHomeSection> list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        investmentAccountHomeOptionsAdapter.IsEnabledMessage = list;
        investmentAccountHomeOptionsAdapter.notifyDataSetChanged();
        int i4 = ColorUtils + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void IsEnabledMessage(List<? extends IHomeSection> p0) {
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        ColorUtils(-370713372, ResultCompat.Companion.IsEnabledMessage(), 370713373, ResultCompat.Companion.IsEnabledMessage(), iIsEnabledMessage, new Object[]{this, p0}, ResultCompat.Companion.IsEnabledMessage());
    }

    private static final ShortcutAdapter IsEnabledMessage(InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter) {
        Object[] objArr = {investmentAccountHomeOptionsAdapter};
        return (ShortcutAdapter) ColorUtils(-1241792765, ResultCompat.Companion.IsEnabledMessage(), 1241792765, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), objArr, ResultCompat.Companion.IsEnabledMessage());
    }

    public static /* synthetic */ TransactionsAdapter ColorUtilsCompanion(InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TransactionsAdapter transactionsAdapterColorUtils = ColorUtils(investmentAccountHomeOptionsAdapter);
        int i4 = ColorUtils + 111;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return transactionsAdapterColorUtils;
    }

    public static /* synthetic */ ShortcutAdapter IsEnabledMessageCompanion(InvestmentAccountHomeOptionsAdapter investmentAccountHomeOptionsAdapter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {investmentAccountHomeOptionsAdapter};
            return (ShortcutAdapter) ColorUtils(-1241792765, ResultCompat.Companion.IsEnabledMessage(), 1241792765, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), objArr, ResultCompat.Companion.IsEnabledMessage());
        }
        Object[] objArr2 = {investmentAccountHomeOptionsAdapter};
        int i3 = 47 / 0;
        return (ShortcutAdapter) ColorUtils(-1241792765, ResultCompat.Companion.IsEnabledMessage(), 1241792765, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), objArr2, ResultCompat.Companion.IsEnabledMessage());
    }
}
