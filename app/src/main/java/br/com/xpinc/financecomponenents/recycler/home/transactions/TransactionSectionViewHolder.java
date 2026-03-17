package br.com.xpinc.financecomponenents.recycler.home.transactions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.repository.BuildConfig;
import br.com.xpinc.financecomponenents.databinding.ItemTransactionsBinding;
import br.com.xpinc.financecomponenents.databinding.ItemViewEmptyStateBinding;
import br.com.xpinc.financecomponenents.databinding.ItemViewErrorBinding;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsSection;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020*H\u0002J\u0012\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018¨\u00060"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lbr/com/xpinc/financecomponenents/databinding/ItemTransactionsBinding;", "actionListener", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "<init>", "(Lbr/com/xpinc/financecomponenents/databinding/ItemTransactionsBinding;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "mAdapter", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionStatementAdapter;", "getMAdapter", "()Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionStatementAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "context", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "getContext", "()Landroid/content/Context;", "context$delegate", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "bind", "", "section", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsSection;", "observableWrapper", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/LastTransactionsStateObservableWrapper;", "setupUI", "observeState", "onStateReceived", "state", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "showSuccessState", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Success;", "showErrorState", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Error;", "showEmptyState", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState$Empty;", "showLoadingState", "showLoading", "", "createRecyclerView", "Companion", "financecomponents_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionSectionViewHolder extends RecyclerView.ViewHolder {
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final ItemTransactionsBinding ColorUtils;
    private final Lazy ColorUtilsCompanion;
    private IActionClickListener FlutterError;
    private final IActionClickListener IsEnabledMessage;
    private final Lazy Messages_gKt;
    private final Lazy WakelockPlusApiCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i2)) | i8;
        int i10 = ~i;
        int i11 = ~i2;
        int i12 = i9 | (~(i10 | i11 | i3));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i3;
        int i15 = (~(i2 | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i3 + i + i4 + ((-327997910) * i5) + ((-604038433) * i6);
        int i18 = i17 * i17;
        int i19 = ((i3 * 234895570) - 128974848) + (234895570 * i) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i4) + (36700160 * i5) + ((-297271296) * i6) + (1302134784 * i18);
        int i20 = (i3 * (-238133666)) + 182491156 + (i * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i4 * (-238134313)) + (i5 * (-1022231738)) + (i6 * 4118089) + (i18 * (-35979264));
        switch (i19 + (i20 * i20 * 1404239872)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ToggleMessage(objArr);
            default:
                TransactionSectionViewHolder transactionSectionViewHolder = (TransactionSectionViewHolder) objArr[0];
                int i21 = 2 % 2;
                int i22 = ToggleMessage + 63;
                WakelockPlusApi = i22 % 128;
                int i23 = i22 % 2;
                transactionSectionViewHolder.IsEnabledMessageCompanion(true);
                return null;
        }
    }

    public static final /* synthetic */ void ColorUtils(TransactionSectionViewHolder transactionSectionViewHolder, LastTransactionsState lastTransactionsState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(new Object[]{transactionSectionViewHolder, lastTransactionsState}, -1076285371, BuildConfig.ColorUtilsCompanion(), 1076285376, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ColorUtils(new Object[]{transactionSectionViewHolder, lastTransactionsState}, -1076285371, BuildConfig.ColorUtilsCompanion(), 1076285376, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        int i3 = ToggleMessage + 59;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
    }

    public static final /* synthetic */ RecyclerView IsEnabledMessage(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RecyclerView recyclerViewIsEnabledMessageCompanion = transactionSectionViewHolder.IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return recyclerViewIsEnabledMessageCompanion;
    }

    private TransactionSectionViewHolder(ItemTransactionsBinding itemTransactionsBinding, IActionClickListener iActionClickListener) {
        super(itemTransactionsBinding.getRoot());
        this.ColorUtils = itemTransactionsBinding;
        this.IsEnabledMessage = iActionClickListener;
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 103;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                LastTransactionStatementAdapter lastTransactionStatementAdapterColorUtils = TransactionSectionViewHolder.ColorUtils(this.ColorUtils);
                int i4 = IsEnabledMessage + 115;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return lastTransactionStatementAdapterColorUtils;
                }
                throw null;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Context contextIsEnabledMessageCompanion;
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    contextIsEnabledMessageCompanion = TransactionSectionViewHolder.IsEnabledMessageCompanion(this.ColorUtils);
                    int i3 = 29 / 0;
                } else {
                    contextIsEnabledMessageCompanion = TransactionSectionViewHolder.IsEnabledMessageCompanion(this.ColorUtils);
                }
                int i4 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 80 / 0;
                }
                return contextIsEnabledMessageCompanion;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new TransactionSectionViewHolder$recyclerView$2(this));
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionSectionViewHolder;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static TransactionSectionViewHolder ColorUtilsCompanion(ViewGroup p0, IActionClickListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ItemTransactionsBinding itemTransactionsBindingColorUtilsCompanion = ItemTransactionsBinding.ColorUtilsCompanion(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(itemTransactionsBindingColorUtilsCompanion, "");
            DefaultConstructorMarker defaultConstructorMarker = null;
            TransactionSectionViewHolder transactionSectionViewHolder = new TransactionSectionViewHolder(itemTransactionsBindingColorUtilsCompanion, p1, defaultConstructorMarker);
            int i2 = IsEnabledMessage + 19;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return transactionSectionViewHolder;
            }
            defaultConstructorMarker.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final LastTransactionStatementAdapter FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        LastTransactionStatementAdapter lastTransactionStatementAdapter = (LastTransactionStatementAdapter) this.WakelockPlusApiCompanion.getValue();
        int i3 = ToggleMessage + 45;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return lastTransactionStatementAdapter;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TransactionSectionViewHolder transactionSectionViewHolder = (TransactionSectionViewHolder) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transactionSectionViewHolder, "");
        LastTransactionStatementAdapter lastTransactionStatementAdapter = new LastTransactionStatementAdapter(transactionSectionViewHolder.IsEnabledMessage);
        int i2 = WakelockPlusApi + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 72 / 0;
        }
        return lastTransactionStatementAdapter;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TransactionSectionViewHolder transactionSectionViewHolder = (TransactionSectionViewHolder) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        Context context = (Context) transactionSectionViewHolder.ColorUtilsCompanion.getValue();
        int i3 = ToggleMessage + 75;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return context;
        }
        throw null;
    }

    private static final Context FlutterError(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transactionSectionViewHolder, "");
        Context context = transactionSectionViewHolder.ColorUtils.getRoot().getContext();
        int i4 = WakelockPlusApi + 123;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return context;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransactionSectionViewHolder transactionSectionViewHolder = (TransactionSectionViewHolder) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (RecyclerView) transactionSectionViewHolder.Messages_gKt.getValue();
        }
        throw null;
    }

    public final void FlutterError(IActionClickListener iActionClickListener, LastTransactionsSection lastTransactionsSection, LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapper) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(iActionClickListener, "");
            Intrinsics.checkNotNullParameter(lastTransactionsSection, "");
            Intrinsics.checkNotNullParameter(lastTransactionsStateObservableWrapper, "");
            this.FlutterError = iActionClickListener;
            ColorUtils(lastTransactionsSection);
            FlutterError(lastTransactionsStateObservableWrapper);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        Intrinsics.checkNotNullParameter(lastTransactionsSection, "");
        Intrinsics.checkNotNullParameter(lastTransactionsStateObservableWrapper, "");
        this.FlutterError = iActionClickListener;
        ColorUtils(lastTransactionsSection);
        FlutterError(lastTransactionsStateObservableWrapper);
        int i3 = WakelockPlusApi + 117;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ToggleMessageCompanion(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transactionSectionViewHolder, "");
        IActionClickListener iActionClickListener = transactionSectionViewHolder.FlutterError;
        if (iActionClickListener != null) {
            int i4 = ToggleMessage + 35;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            iActionClickListener.ColorUtilsCompanion(TransactionItemAction.OnStatementMenuClicked.INSTANCE);
            if (i5 == 0) {
                throw null;
            }
        }
    }

    private static final void Messages_gKt(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transactionSectionViewHolder, "");
        IActionClickListener iActionClickListener = transactionSectionViewHolder.FlutterError;
        if (iActionClickListener != null) {
            iActionClickListener.ColorUtilsCompanion(TransactionItemAction.OnSchedulingMenuClicked.INSTANCE);
            int i4 = WakelockPlusApi + 7;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ToggleMessage + 77;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtils(LastTransactionsSection lastTransactionsSection) {
        String string;
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ItemTransactionsBinding itemTransactionsBinding = this.ColorUtils;
        SomaTextView somaTextView = itemTransactionsBinding.WakelockPlusApi;
        String header = lastTransactionsSection.getHeader();
        if (header != null) {
            int i4 = WakelockPlusApi + 47;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            str = header;
        } else {
            Integer headerStringRes = lastTransactionsSection.getHeaderStringRes();
            if (headerStringRes != null) {
                string = ((Context) ColorUtils(new Object[]{this}, -1287999642, BuildConfig.ColorUtilsCompanion(), 1287999645, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion())).getString(headerStringRes.intValue());
                int i6 = WakelockPlusApi + 71;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
            } else {
                string = null;
            }
            str = string;
        }
        somaTextView.setText(str);
        itemTransactionsBinding.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 97;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                TransactionSectionViewHolder.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                int i11 = ColorUtils + 49;
                IsEnabledMessage = i11 % 128;
                if (i11 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        itemTransactionsBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    TransactionSectionViewHolder.FlutterError(this.IsEnabledMessage, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                TransactionSectionViewHolder.FlutterError(this.IsEnabledMessage, view);
                int i10 = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
            }
        });
        itemTransactionsBinding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 43;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                TransactionSectionViewHolder.ColorUtils(this.ColorUtilsCompanion, view);
                int i11 = FlutterError + 1;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
            }
        });
    }

    private static final void WakelockPlusApiCompanion(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transactionSectionViewHolder, "");
        IActionClickListener iActionClickListener = transactionSectionViewHolder.FlutterError;
        if (iActionClickListener != null) {
            int i4 = WakelockPlusApi + 83;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                iActionClickListener.ColorUtilsCompanion(TransactionItemAction.OnReceiptsMenuClicked.INSTANCE);
                throw null;
            }
            iActionClickListener.ColorUtilsCompanion(TransactionItemAction.OnReceiptsMenuClicked.INSTANCE);
        }
        int i5 = WakelockPlusApi + 25;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            ((Boolean) function1.invoke(obj)).booleanValue();
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i3 = WakelockPlusApi + 51;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return zBooleanValue;
        }
        obj2.hashCode();
        throw null;
    }

    private static final boolean IsEnabledMessageCompanion(LastTransactionsState lastTransactionsState) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(lastTransactionsState, "");
            z = lastTransactionsState instanceof LastTransactionsState.Idle;
        } else {
            Intrinsics.checkNotNullParameter(lastTransactionsState, "");
            z = !(lastTransactionsState instanceof LastTransactionsState.Idle);
        }
        int i3 = WakelockPlusApi + 75;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return z;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        th.printStackTrace();
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 113;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return unit;
    }

    private final void FlutterError(LastTransactionsStateObservableWrapper lastTransactionsStateObservableWrapper) {
        int i = 2 % 2;
        Observable<LastTransactionsState> observableFlutterError = lastTransactionsStateObservableWrapper.FlutterError();
        CompositeDisposable compositeDisposableColorUtilsCompanion = lastTransactionsStateObservableWrapper.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(TransactionSectionViewHolder.ColorUtilsCompanion((LastTransactionsState) obj));
                if (i4 != 0) {
                    int i5 = 3 / 0;
                }
                int i6 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return boolValueOf;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable<LastTransactionsState> observableDistinctUntilChanged = observableFlutterError.filter(new Predicate() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 83;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                boolean zFlutterError = TransactionSectionViewHolder.FlutterError(function1, obj);
                if (i4 != 0) {
                    int i5 = 53 / 0;
                }
                return zFlutterError;
            }
        }).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(observableDistinctUntilChanged, new Function1() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = TransactionSectionViewHolder.IsEnabledMessageCompanion((Throwable) obj);
                if (i4 == 0) {
                    int i5 = 72 / 0;
                }
                int i6 = IsEnabledMessageCompanion + 61;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }, (Function0) null, new TransactionSectionViewHolder$observeState$2(this), 2, (Object) null), compositeDisposableColorUtilsCompanion);
        int i2 = ToggleMessage + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TransactionSectionViewHolder transactionSectionViewHolder = (TransactionSectionViewHolder) objArr[0];
        LastTransactionsState lastTransactionsState = (LastTransactionsState) objArr[1];
        int i = 2 % 2;
        transactionSectionViewHolder.ColorUtils.IsEnabledMessage.removeAllViews();
        Object obj = null;
        if (!(!(lastTransactionsState instanceof LastTransactionsState.Success))) {
            int i2 = ToggleMessage + 119;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtils(new Object[]{transactionSectionViewHolder, (LastTransactionsState.Success) lastTransactionsState}, 1774468360, BuildConfig.ColorUtilsCompanion(), -1774468358, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
                return null;
            }
            ColorUtils(new Object[]{transactionSectionViewHolder, (LastTransactionsState.Success) lastTransactionsState}, 1774468360, BuildConfig.ColorUtilsCompanion(), -1774468358, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
            throw null;
        }
        if (lastTransactionsState instanceof LastTransactionsState.Error) {
            int i3 = WakelockPlusApi + 121;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                transactionSectionViewHolder.ColorUtilsCompanion((LastTransactionsState.Error) lastTransactionsState);
                return null;
            }
            transactionSectionViewHolder.ColorUtilsCompanion((LastTransactionsState.Error) lastTransactionsState);
            obj.hashCode();
            throw null;
        }
        if (!(lastTransactionsState instanceof LastTransactionsState.Empty)) {
            if (Intrinsics.areEqual(lastTransactionsState, LastTransactionsState.Loading.INSTANCE)) {
                ColorUtils(new Object[]{transactionSectionViewHolder}, 1459654659, BuildConfig.ColorUtilsCompanion(), -1459654659, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
                return null;
            }
            if (Intrinsics.areEqual(lastTransactionsState, LastTransactionsState.Idle.INSTANCE)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i4 = ToggleMessage + 23;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            transactionSectionViewHolder.FlutterError((LastTransactionsState.Empty) lastTransactionsState);
            return null;
        }
        transactionSectionViewHolder.FlutterError((LastTransactionsState.Empty) lastTransactionsState);
        int i5 = 40 / 0;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransactionSectionViewHolder transactionSectionViewHolder = (TransactionSectionViewHolder) objArr[0];
        LastTransactionsState.Success success = (LastTransactionsState.Success) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            transactionSectionViewHolder.ColorUtils.IsEnabledMessage.addView((RecyclerView) ColorUtils(new Object[]{transactionSectionViewHolder}, -2092380278, BuildConfig.ColorUtilsCompanion(), 2092380282, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion()));
            transactionSectionViewHolder.IsEnabledMessageCompanion(true);
        } else {
            transactionSectionViewHolder.ColorUtils.IsEnabledMessage.addView((RecyclerView) ColorUtils(new Object[]{transactionSectionViewHolder}, -2092380278, BuildConfig.ColorUtilsCompanion(), 2092380282, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion()));
            transactionSectionViewHolder.IsEnabledMessageCompanion(false);
        }
        transactionSectionViewHolder.FlutterError().FlutterError(success.getData());
        return null;
    }

    private static final void WakelockPlusApi(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transactionSectionViewHolder, "");
        IActionClickListener iActionClickListener = transactionSectionViewHolder.FlutterError;
        if (iActionClickListener != null) {
            int i4 = WakelockPlusApi + 109;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            iActionClickListener.ColorUtilsCompanion(TransactionItemAction.OnFetchLastTransactions.INSTANCE);
        }
    }

    private final void ColorUtilsCompanion(LastTransactionsState.Error error) {
        int i = 2 % 2;
        ItemViewErrorBinding itemViewErrorBindingFlutterError = ItemViewErrorBinding.FlutterError(LayoutInflater.from(this.ColorUtils.IsEnabledMessage.getContext()), this.ColorUtils.IsEnabledMessage);
        itemViewErrorBindingFlutterError.FlutterError.setImageResource(error.getIconRes());
        itemViewErrorBindingFlutterError.ColorUtilsCompanion.setText(error.getTitleRes());
        itemViewErrorBindingFlutterError.IsEnabledMessage.setText(error.getSubtitleRes());
        itemViewErrorBindingFlutterError.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TransactionSectionViewHolder.ColorUtilsCompanion(this.FlutterError, view);
                int i5 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(itemViewErrorBindingFlutterError, "");
        this.ColorUtils.IsEnabledMessage.addView(itemViewErrorBindingFlutterError.getRoot());
        IsEnabledMessageCompanion(false);
        int i2 = WakelockPlusApi + 33;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void FlutterError(LastTransactionsState.Empty empty) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ItemViewEmptyStateBinding itemViewEmptyStateBindingIsEnabledMessage = ItemViewEmptyStateBinding.IsEnabledMessage(LayoutInflater.from(this.ColorUtils.IsEnabledMessage.getContext()), this.ColorUtils.IsEnabledMessage);
        itemViewEmptyStateBindingIsEnabledMessage.FlutterError.setImageResource(empty.getIconRes());
        AppCompatImageView appCompatImageView = itemViewEmptyStateBindingIsEnabledMessage.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, ContextCompat.getColor((Context) ColorUtils(new Object[]{this}, -1287999642, BuildConfig.ColorUtilsCompanion(), 1287999645, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion()), empty.getIconTint()));
        itemViewEmptyStateBindingIsEnabledMessage.ColorUtils.setText(empty.getDescriptionRes());
        Intrinsics.checkNotNullExpressionValue(itemViewEmptyStateBindingIsEnabledMessage, "");
        this.ColorUtils.IsEnabledMessage.addView(itemViewEmptyStateBindingIsEnabledMessage.getRoot());
        IsEnabledMessageCompanion(false);
        int i4 = WakelockPlusApi + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final RecyclerView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RecyclerView recyclerView = new RecyclerView(this.ColorUtils.IsEnabledMessage.getContext());
        recyclerView.setAdapter(FlutterError());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setNestedScrollingEnabled(true);
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 17 / 0;
        }
        return recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[PHI: r1
      0x0043: PHI (r1v9 android.widget.LinearLayout) = (r1v6 android.widget.LinearLayout), (r1v12 android.widget.LinearLayout) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1
      0x002d: PHI (r1v7 android.widget.LinearLayout) = (r1v6 android.widget.LinearLayout), (r1v12 android.widget.LinearLayout) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(boolean r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder.ToggleMessage
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 8
            java.lang.String r4 = ""
            r5 = 1
            if (r1 != 0) goto L20
            br.com.xpinc.financecomponenents.databinding.ItemTransactionsBinding r1 = r9.ColorUtils
            android.widget.LinearLayout r1 = r1.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.view.View r1 = (android.view.View) r1
            if (r10 == r5) goto L43
            goto L2d
        L20:
            br.com.xpinc.financecomponenents.databinding.ItemTransactionsBinding r1 = r9.ColorUtils
            android.widget.LinearLayout r1 = r1.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            android.view.View r1 = (android.view.View) r1
            r6 = r10 ^ 1
            if (r6 == 0) goto L43
        L2d:
            int r6 = br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder.WakelockPlusApi
            int r7 = r6 + 45
            int r8 = r7 % 128
            br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder.ToggleMessage = r8
            int r7 = r7 % r0
            int r6 = r6 + 7
            int r7 = r6 % 128
            br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder.ToggleMessage = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L41
            r6 = 3
            int r6 = r6 / r0
        L41:
            r0 = r2
            goto L44
        L43:
            r0 = r3
        L44:
            r1.setVisibility(r0)
            br.com.xpinc.financecomponenents.databinding.ItemTransactionsBinding r0 = r9.ColorUtils
            br.com.xpinc.financecomponenents.databinding.ItemTransactionSkeletonBinding r0 = r0.ColorUtilsCompanion
            android.view.View r0 = r0.getRoot()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r10 = r10 ^ r5
            if (r10 == r5) goto L56
            goto L57
        L56:
            r2 = r3
        L57:
            r0.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionSectionViewHolder.IsEnabledMessageCompanion(boolean):void");
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        TransactionSectionViewHolder transactionSectionViewHolder = (TransactionSectionViewHolder) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                WakelockPlusApi(transactionSectionViewHolder);
                return null;
            }
            WakelockPlusApi(transactionSectionViewHolder);
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private final void FlutterError(LastTransactionsState.Success success) {
        ColorUtils(new Object[]{this, success}, 1774468360, BuildConfig.ColorUtilsCompanion(), -1774468358, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private final void ColorUtils(LastTransactionsState lastTransactionsState) {
        ColorUtils(new Object[]{this, lastTransactionsState}, -1076285371, BuildConfig.ColorUtilsCompanion(), 1076285376, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private static final LastTransactionStatementAdapter ColorUtilsCompanion(TransactionSectionViewHolder transactionSectionViewHolder) {
        return (LastTransactionStatementAdapter) ColorUtils(new Object[]{transactionSectionViewHolder}, 1861536117, BuildConfig.ColorUtilsCompanion(), -1861536116, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ToggleMessage(TransactionSectionViewHolder transactionSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                WakelockPlusApiCompanion(transactionSectionViewHolder);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            WakelockPlusApiCompanion(transactionSectionViewHolder);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 117;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 20 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ToggleMessageCompanion(TransactionSectionViewHolder transactionSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            Messages_gKt(transactionSectionViewHolder);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 3;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(TransactionSectionViewHolder transactionSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ToggleMessageCompanion(transactionSectionViewHolder);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 9;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final RecyclerView ColorUtilsCompanion() {
        return (RecyclerView) ColorUtils(new Object[]{this}, -2092380278, BuildConfig.ColorUtilsCompanion(), 2092380282, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    private final Context IsEnabledMessage() {
        return (Context) ColorUtils(new Object[]{this}, -1287999642, BuildConfig.ColorUtilsCompanion(), 1287999645, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
    }

    public /* synthetic */ TransactionSectionViewHolder(ItemTransactionsBinding itemTransactionsBinding, IActionClickListener iActionClickListener, DefaultConstructorMarker defaultConstructorMarker) {
        this(itemTransactionsBinding, iActionClickListener);
    }

    static {
        int i = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError(TransactionSectionViewHolder transactionSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessageCompanion(transactionSectionViewHolder, view);
        int i4 = WakelockPlusApi + 9;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(TransactionSectionViewHolder transactionSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(transactionSectionViewHolder, view);
        int i4 = ToggleMessage + 11;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
    }

    public static /* synthetic */ LastTransactionStatementAdapter ColorUtils(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (LastTransactionStatementAdapter) ColorUtils(new Object[]{transactionSectionViewHolder}, 1861536117, BuildConfig.ColorUtilsCompanion(), -1861536116, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(TransactionSectionViewHolder transactionSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(new Object[]{transactionSectionViewHolder, view}, -697222385, BuildConfig.ColorUtilsCompanion(), 697222391, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion());
        int i4 = WakelockPlusApi + 51;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(LastTransactionsState lastTransactionsState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(lastTransactionsState);
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return zIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Context IsEnabledMessageCompanion(TransactionSectionViewHolder transactionSectionViewHolder) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Context contextFlutterError = FlutterError(transactionSectionViewHolder);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return contextFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessage(TransactionSectionViewHolder transactionSectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(transactionSectionViewHolder, view);
        int i4 = ToggleMessage + 41;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ToggleMessage + 55;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return zIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(th);
        int i4 = ToggleMessage + 81;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
