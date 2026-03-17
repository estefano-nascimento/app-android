package br.com.xpinc.finance.digitalaccount.home.presentation.recycler;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.ServiceAdapter;
import br.com.xpinc.financecomponenents.recycler.home.ShortcutAdapter;
import br.com.xpinc.financecomponenents.recycler.home.model.AssistanceSection;
import br.com.xpinc.financecomponenents.recycler.home.model.AssistanceSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.model.BankCardSection;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardExpandableSection;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardExpandableSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardSection;
import br.com.xpinc.financecomponenents.recycler.home.model.BannerCardSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import br.com.xpinc.financecomponenents.recycler.home.model.ServiceSection;
import br.com.xpinc.financecomponenents.recycler.home.model.ShortcutSection;
import br.com.xpinc.financecomponenents.recycler.home.model.TitleSection;
import br.com.xpinc.financecomponenents.recycler.home.model.portability.BankCardPortabilitySection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsSection;
import br.com.xpinc.financecomponenents.recycler.home.sections.ServiceSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.sections.ShortcutSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.sections.TitleSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.home.transactions.LastTransactionsStateObservableWrapper;
import br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.viewholder.BankCardPortabilitySectionViewHolder;
import br.com.xpinc.financecomponenents.recycler.viewholder.BankCardSectionViewHolder;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u001b\u0010\u001a\u001a\u00020!8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b\u001a\u0010#R\u001b\u0010\u0016\u001a\u00020$8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b\u001c\u0010%"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/DigitalAccountHomeSectionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionsStateObservableWrapper;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionsStateObservableWrapper;)V", "", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "IsEnabledMessage", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "()V", "ColorUtils", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionsStateObservableWrapper;", "FlutterError", "", "Ljava/util/List;", "Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;", "()Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeSectionsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IActionClickListener ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<IHomeSection> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LastTransactionsStateObservableWrapper FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i5;
        int i9 = i7 | i8;
        int i10 = ~(i9 | i);
        int i11 = (~i) | i7;
        int i12 = i10 | (~(i11 | i5));
        int i13 = (~(i | i7)) | (~i9);
        int i14 = (~i11) | (~(i8 | i2));
        int i15 = i2 + i5 + i6 + (783392123 * i4) + ((-786872706) * i3);
        int i16 = i15 * i15;
        int i17 = ((-1525980173) * i2) + 1729888256 + (218870266 * i5) + (i12 * 1744850439) + ((-805266418) * i13) + (1744850439 * i14) + (1963720704 * i6) + ((-1731985408) * i4) + ((-471334912) * i3) + ((-600899584) * i16);
        int i18 = (i2 * 375823119) + 1642083618 + (i5 * 375823682) + (i12 * 563) + (i13 * 1126) + (i14 * 563) + (i6 * 375824245) + (i4 * (-117547465)) + (i3 * 763984278) + (i16 * (-763691008));
        return i17 + ((i18 * i18) * 1830354944) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public DigitalAccountHomeSectionsAdapter(IActionClickListener iActionClickListener, LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapper) {
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        Intrinsics.checkNotNullParameter(lastTransactionsStateObservableWrapper, "");
        this.ColorUtilsCompanion = iActionClickListener;
        this.FlutterError = lastTransactionsStateObservableWrapper;
        this.IsEnabledMessageCompanion = new ArrayList();
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.recycler.DigitalAccountHomeSectionsAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ShortcutAdapter shortcutAdapterColorUtils;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    shortcutAdapterColorUtils = DigitalAccountHomeSectionsAdapter.ColorUtils(this.ColorUtils);
                    int i3 = 93 / 0;
                } else {
                    shortcutAdapterColorUtils = DigitalAccountHomeSectionsAdapter.ColorUtils(this.ColorUtils);
                }
                int i4 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 57 / 0;
                }
                return shortcutAdapterColorUtils;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.home.presentation.recycler.DigitalAccountHomeSectionsAdapter$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 83;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                ServiceAdapter serviceAdapterFlutterError = DigitalAccountHomeSectionsAdapter.FlutterError(this.ColorUtilsCompanion);
                if (i3 != 0) {
                    int i4 = 57 / 0;
                }
                return serviceAdapterFlutterError;
            }
        });
    }

    private final ShortcutAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ShortcutAdapter shortcutAdapter = (ShortcutAdapter) this.ColorUtils.getValue();
        int i3 = Messages_gKt + 103;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return shortcutAdapter;
    }

    private static final ShortcutAdapter IsEnabledMessageCompanion(DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeSectionsAdapter, "");
        ShortcutAdapter shortcutAdapter = new ShortcutAdapter(digitalAccountHomeSectionsAdapter.ColorUtilsCompanion);
        int i2 = Messages_gKt + 45;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return shortcutAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter = (DigitalAccountHomeSectionsAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ServiceAdapter serviceAdapter = (ServiceAdapter) digitalAccountHomeSectionsAdapter.IsEnabledMessage.getValue();
        int i4 = Messages_gKt + 25;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return serviceAdapter;
    }

    private static final ServiceAdapter IsEnabledMessage(DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountHomeSectionsAdapter, "");
        ServiceAdapter serviceAdapter = new ServiceAdapter(digitalAccountHomeSectionsAdapter.ColorUtilsCompanion);
        int i2 = Messages_gKt + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return serviceAdapter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int size = this.IsEnabledMessageCompanion.size();
        int i4 = ToggleMessage + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int iOrdinal;
        int i = 2 % 2;
        IHomeSection iHomeSection = this.IsEnabledMessageCompanion.get(p0);
        if (iHomeSection instanceof TitleSection) {
            return DigitalAccountHomeSections.ToggleMessage.ordinal();
        }
        if (iHomeSection instanceof ShortcutSection) {
            int i2 = ToggleMessage + 125;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                return DigitalAccountHomeSections.Messages_gKt.ordinal();
            }
            int i3 = 40 / 0;
            return DigitalAccountHomeSections.Messages_gKt.ordinal();
        }
        Object obj = null;
        if (iHomeSection instanceof ServiceSection) {
            int i4 = Messages_gKt + 117;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return DigitalAccountHomeSections.WakelockPlusApiCompanion.ordinal();
            }
            DigitalAccountHomeSections.WakelockPlusApiCompanion.ordinal();
            throw null;
        }
        if (iHomeSection instanceof BankCardSection) {
            int i5 = Messages_gKt + 11;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                iOrdinal = DigitalAccountHomeSections.ColorUtils.ordinal();
                int i6 = 61 / 0;
            } else {
                iOrdinal = DigitalAccountHomeSections.ColorUtils.ordinal();
            }
            int i7 = Messages_gKt + 7;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            return iOrdinal;
        }
        if (iHomeSection instanceof BankCardPortabilitySection) {
            return DigitalAccountHomeSections.IsEnabledMessageCompanion.ordinal();
        }
        if (iHomeSection instanceof AssistanceSection) {
            return DigitalAccountHomeSections.ColorUtilsCompanion.ordinal();
        }
        if (iHomeSection instanceof LastTransactionsSection) {
            return DigitalAccountHomeSections.WakelockPlusApi.ordinal();
        }
        if (iHomeSection instanceof BannerCardSection) {
            return DigitalAccountHomeSections.FlutterError.ordinal();
        }
        if (!(iHomeSection instanceof BannerCardExpandableSection)) {
            StringBuilder sb = new StringBuilder("Unknown viewType as ");
            sb.append(p0);
            throw new RuntimeException(sb.toString());
        }
        int i9 = Messages_gKt + 81;
        ToggleMessage = i9 % 128;
        if (i9 % 2 != 0) {
            return DigitalAccountHomeSections.IsEnabledMessage.ordinal();
        }
        DigitalAccountHomeSections.IsEnabledMessage.ordinal();
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        BankCardSectionViewHolder bankCardSectionViewHolderColorUtilsCompanion;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 103;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == DigitalAccountHomeSections.ToggleMessage.ordinal()) {
            int i5 = ToggleMessage + 105;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            TitleSectionViewHolder.Companion companion = TitleSectionViewHolder.INSTANCE;
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            return TitleSectionViewHolder.Companion.IsEnabledMessage(context);
        }
        if (p1 == DigitalAccountHomeSections.Messages_gKt.ordinal()) {
            ShortcutSectionViewHolder.Companion companion2 = ShortcutSectionViewHolder.INSTANCE;
            Context context2 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            return ShortcutSectionViewHolder.Companion.IsEnabledMessageCompanion(context2, p0, ColorUtils());
        }
        if (p1 == DigitalAccountHomeSections.WakelockPlusApiCompanion.ordinal()) {
            ServiceSectionViewHolder.Companion companion3 = ServiceSectionViewHolder.INSTANCE;
            Context context3 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            bankCardSectionViewHolderColorUtilsCompanion = ServiceSectionViewHolder.Companion.IsEnabledMessageCompanion(context3, p0, (ServiceAdapter) IsEnabledMessageCompanion(iIsEnabledMessageCompanion, -293812755, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, 293812756, iIsEnabledMessageCompanion2));
            i = ToggleMessage + 95;
            Messages_gKt = i % 128;
        } else {
            if (p1 != DigitalAccountHomeSections.ColorUtils.ordinal()) {
                if (p1 == DigitalAccountHomeSections.ColorUtilsCompanion.ordinal()) {
                    AssistanceSectionViewHolder.Companion companion4 = AssistanceSectionViewHolder.INSTANCE;
                    Context context4 = p0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "");
                    return AssistanceSectionViewHolder.Companion.ColorUtils(context4, this.ColorUtilsCompanion);
                }
                if (p1 == DigitalAccountHomeSections.IsEnabledMessageCompanion.ordinal()) {
                    BankCardPortabilitySectionViewHolder.Companion companion5 = BankCardPortabilitySectionViewHolder.INSTANCE;
                    return BankCardPortabilitySectionViewHolder.Companion.ColorUtils(p0, this.ColorUtilsCompanion);
                }
                if (p1 == DigitalAccountHomeSections.WakelockPlusApi.ordinal()) {
                    int i7 = ToggleMessage + 63;
                    Messages_gKt = i7 % 128;
                    if (i7 % 2 == 0) {
                        TransactionSectionViewHolder.Companion companion6 = TransactionSectionViewHolder.IsEnabledMessageCompanion;
                        return TransactionSectionViewHolder.Companion.ColorUtilsCompanion(p0, this.ColorUtilsCompanion);
                    }
                    TransactionSectionViewHolder.Companion companion7 = TransactionSectionViewHolder.IsEnabledMessageCompanion;
                    TransactionSectionViewHolder.Companion.ColorUtilsCompanion(p0, this.ColorUtilsCompanion);
                    throw null;
                }
                if (p1 == DigitalAccountHomeSections.FlutterError.ordinal()) {
                    BannerCardSectionViewHolder.Companion companion8 = BannerCardSectionViewHolder.INSTANCE;
                    Context context5 = p0.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "");
                    return BannerCardSectionViewHolder.Companion.ColorUtilsCompanion(context5, this.ColorUtilsCompanion);
                }
                if (p1 != DigitalAccountHomeSections.IsEnabledMessage.ordinal()) {
                    throw new RuntimeException("Unknown viewType");
                }
                BannerCardExpandableSectionViewHolder.Companion companion9 = BannerCardExpandableSectionViewHolder.INSTANCE;
                Context context6 = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "");
                return BannerCardExpandableSectionViewHolder.Companion.IsEnabledMessage(context6, this.ColorUtilsCompanion);
            }
            BankCardSectionViewHolder.Companion companion10 = BankCardSectionViewHolder.INSTANCE;
            Context context7 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "");
            bankCardSectionViewHolderColorUtilsCompanion = BankCardSectionViewHolder.Companion.ColorUtilsCompanion(context7, this.ColorUtilsCompanion);
            i = Messages_gKt + 79;
            ToggleMessage = i % 128;
        }
        int i8 = i % 2;
        return bankCardSectionViewHolderColorUtilsCompanion;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof ShortcutSectionViewHolder) {
            IHomeSection iHomeSection = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection, "");
            ((ShortcutSectionViewHolder) p0).IsEnabledMessage((ShortcutSection) iHomeSection);
            return;
        }
        if (p0 instanceof TitleSectionViewHolder) {
            IHomeSection iHomeSection2 = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection2, "");
            ((TitleSectionViewHolder) p0).FlutterError((TitleSection) iHomeSection2);
            return;
        }
        Object obj = null;
        if (p0 instanceof ServiceSectionViewHolder) {
            IHomeSection iHomeSection3 = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection3, "");
            ((ServiceSectionViewHolder) p0).ColorUtils((ServiceSection) iHomeSection3);
            int i2 = ToggleMessage + 101;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        if (p0 instanceof BankCardSectionViewHolder) {
            int i3 = Messages_gKt + 121;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            IHomeSection iHomeSection4 = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection4, "");
            ((BankCardSectionViewHolder) p0).ColorUtilsCompanion((BankCardSection) iHomeSection4);
            return;
        }
        if (!(!(p0 instanceof BankCardPortabilitySectionViewHolder))) {
            IActionClickListener iActionClickListener = this.ColorUtilsCompanion;
            IHomeSection iHomeSection5 = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection5, "");
            ((BankCardPortabilitySectionViewHolder) p0).IsEnabledMessageCompanion(iActionClickListener, (BankCardPortabilitySection) iHomeSection5);
            return;
        }
        if (p0 instanceof AssistanceSectionViewHolder) {
            int i5 = Messages_gKt + 37;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            IHomeSection iHomeSection6 = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection6, "");
            ((AssistanceSectionViewHolder) p0).bind((AssistanceSection) iHomeSection6);
            int i7 = ToggleMessage + 75;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            return;
        }
        if (p0 instanceof TransactionSectionViewHolder) {
            IActionClickListener iActionClickListener2 = this.ColorUtilsCompanion;
            IHomeSection iHomeSection7 = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection7, "");
            ((TransactionSectionViewHolder) p0).FlutterError(iActionClickListener2, (LastTransactionsSection) iHomeSection7, this.FlutterError);
            int i9 = ToggleMessage + 87;
            Messages_gKt = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
            return;
        }
        if (p0 instanceof BannerCardSectionViewHolder) {
            int i10 = ToggleMessage + 43;
            Messages_gKt = i10 % 128;
            int i11 = i10 % 2;
            IHomeSection iHomeSection8 = this.IsEnabledMessageCompanion.get(p1);
            Intrinsics.checkNotNull(iHomeSection8, "");
            ((BannerCardSectionViewHolder) p0).bind((BannerCardSection) iHomeSection8);
            return;
        }
        if (!(p0 instanceof BannerCardExpandableSectionViewHolder)) {
            StringBuilder sb = new StringBuilder("Unknown viewHolder at ");
            sb.append(p1);
            throw new RuntimeException(sb.toString());
        }
        IHomeSection iHomeSection9 = this.IsEnabledMessageCompanion.get(p1);
        Intrinsics.checkNotNull(iHomeSection9, "");
        ((BannerCardExpandableSectionViewHolder) p0).bind((BannerCardExpandableSection) iHomeSection9);
    }

    public final void IsEnabledMessage(List<? extends IHomeSection> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion.clear();
        this.IsEnabledMessageCompanion.addAll(p0);
        notifyDataSetChanged();
        int i4 = Messages_gKt + 41;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Object next;
        DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter = (DigitalAccountHomeSectionsAdapter) objArr[0];
        int i = 2 % 2;
        Iterator<T> it = digitalAccountHomeSectionsAdapter.IsEnabledMessageCompanion.iterator();
        int i2 = Messages_gKt + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = ToggleMessage + 5;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                next = it.next();
                int i5 = 0 / 0;
                if (((IHomeSection) next) instanceof BannerCardSection) {
                    int i6 = Messages_gKt + 99;
                    ToggleMessage = i6 % 128;
                    int i7 = i6 % 2;
                    break;
                }
            } else {
                next = it.next();
                if (((IHomeSection) next) instanceof BannerCardSection) {
                    int i62 = Messages_gKt + 99;
                    ToggleMessage = i62 % 128;
                    int i72 = i62 % 2;
                    break;
                }
            }
        }
        next = null;
        IHomeSection iHomeSection = (IHomeSection) next;
        if (iHomeSection != null) {
            int iIndexOf = digitalAccountHomeSectionsAdapter.IsEnabledMessageCompanion.indexOf(iHomeSection) - 1;
            digitalAccountHomeSectionsAdapter.IsEnabledMessageCompanion.removeAll(CollectionsKt.listOf((Object[]) new IHomeSection[]{digitalAccountHomeSectionsAdapter.IsEnabledMessageCompanion.get(iIndexOf), iHomeSection}));
            digitalAccountHomeSectionsAdapter.notifyItemRangeRemoved(iIndexOf, 2);
        }
        return null;
    }

    public final void IsEnabledMessageCompanion() {
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        IsEnabledMessageCompanion(iIsEnabledMessageCompanion, 287313557, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, -287313557, iIsEnabledMessageCompanion2);
    }

    private final ServiceAdapter ColorUtilsCompanion() {
        Object[] objArr = {this};
        return (ServiceAdapter) IsEnabledMessageCompanion(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -293812755, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), objArr, 293812756, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ ServiceAdapter FlutterError(DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ServiceAdapter serviceAdapterIsEnabledMessage = IsEnabledMessage(digitalAccountHomeSectionsAdapter);
        int i4 = Messages_gKt + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return serviceAdapterIsEnabledMessage;
    }

    public static /* synthetic */ ShortcutAdapter ColorUtils(DigitalAccountHomeSectionsAdapter digitalAccountHomeSectionsAdapter) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(digitalAccountHomeSectionsAdapter);
        }
        IsEnabledMessageCompanion(digitalAccountHomeSectionsAdapter);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
