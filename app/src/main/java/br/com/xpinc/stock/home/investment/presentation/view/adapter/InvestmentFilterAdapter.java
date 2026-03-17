package br.com.xpinc.stock.home.investment.presentation.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.home.investment.R;
import br.com.xpinc.stock.home.investment.databinding.InvestmentTagFilterBinding;
import br.com.xpinc.stock.home.investment.domain.model.Asset;
import br.com.xpinc.stock.home.investment.domain.model.AssetList;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.xpinc.soma.tagfilter.SomaTagFilterV2;
import com.xpinc.soma.tagfilter.SomaTagFilterV2VO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 .2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002-.B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0013J\u001c\u0010\u001b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0010H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u001c\u0010 \u001a\u00020\u00162\n\u0010!\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\"\u001a\u00020\u0010H\u0016J\r\u0010#\u001a\u00020\u0016H\u0000¢\u0006\u0002\b$J\u001a\u0010%\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020'H\u0002J\u0018\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentFilterAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentFilterAdapter$FilterHolder;", "onFilterClicked", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/OnInvestmentFilterListener;", "onWatchlistClicked", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/OnWatchlistFilterListener;", "<init>", "(Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/OnInvestmentFilterListener;Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/OnWatchlistFilterListener;)V", "investmentItems", "", "Lbr/com/xpinc/stock/home/investment/domain/model/AssetList;", "assets", "Lbr/com/xpinc/stock/home/investment/domain/model/Asset;", "selectedAssetList", "lastPositionSelected", "", "Ljava/lang/Integer;", "lastSelectedWatchlistId", "", "myLists", "setInvestmentListFilter", "", "investmentLists", "Lbr/com/xpinc/stock/home/investment/domain/model/InvestmentLists;", "setWatchlistSelected", "watchlistId", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "getItemCount", "onBindViewHolder", "holder", "position", "selectInitialTab", "selectInitialTab$investment_release", "selectInvestmentFilterItem", "canShowWatchlistSelection", "", "getSomaTagFilter", "Lcom/xpinc/soma/tagfilter/SomaTagFilterV2VO;", "assetList", "context", "Landroid/content/Context;", "FilterHolder", "Companion", "investment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentFilterAdapter extends RecyclerView.Adapter<FilterHolder> {
    private static int ArtificialStackFrames = 1;
    public static final Companion IsEnabledMessage = new Companion(null);
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private Integer ColorUtils;
    private final List<AssetList> ColorUtilsCompanion;
    private final List<Asset> FlutterError;
    private String IsEnabledMessageCompanion;
    private final OnWatchlistFilterListener Messages_gKt;
    private List<AssetList> ToggleMessage;
    private final OnInvestmentFilterListener ToggleMessageCompanion;
    private AssetList WakelockPlusApi;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = ~i4;
        int i9 = ~i3;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i3 | i4);
        int i12 = i10 | i11;
        int i13 = (~(i7 | i4)) | (~(i7 | i9)) | (~(i9 | i4));
        int i14 = i4 + i5 + i + (669352129 * i6) + (266941808 * i2);
        int i15 = i14 * i14;
        int i16 = (720661947 * i4) + 1572077568 + ((-1243901369) * i5) + (1165201990 * i12) + (i11 * (-1165201990)) + ((-1165201990) * i13) + (1885863936 * i) + ((-1100480512) * i6) + ((-1249902592) * i2) + ((-491520000) * i15);
        int i17 = (i4 * 1617402437) + 56426783 + (i5 * 1617401273) + (i12 * (-582)) + (i11 * 582) + (i13 * 582) + (i * 1617401855) + (i6 * 1244927807) + (i2 * (-404665712)) + (i15 * (-45350912));
        return i16 + ((i17 * i17) * 1565261824) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        InvestmentFilterAdapter investmentFilterAdapter = (InvestmentFilterAdapter) objArr[0];
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentFilterAdapter.ColorUtils(viewGroup);
        }
        FilterHolder filterHolderColorUtils = investmentFilterAdapter.ColorUtils(viewGroup);
        int i3 = 12 / 0;
        return filterHolderColorUtils;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((FilterHolder) viewHolder, i);
        if (i4 != 0) {
            throw null;
        }
        int i5 = WakelockPlusApiCompanion + 15;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 75 / 0;
        }
    }

    public InvestmentFilterAdapter(OnInvestmentFilterListener onInvestmentFilterListener, OnWatchlistFilterListener onWatchlistFilterListener) {
        Intrinsics.checkNotNullParameter(onInvestmentFilterListener, "");
        Intrinsics.checkNotNullParameter(onWatchlistFilterListener, "");
        this.ToggleMessageCompanion = onInvestmentFilterListener;
        this.Messages_gKt = onWatchlistFilterListener;
        this.ColorUtilsCompanion = new ArrayList();
        this.FlutterError = new ArrayList();
        this.ToggleMessage = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(br.com.xpinc.stock.home.investment.domain.model.InvestmentLists r8, java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentFilterAdapter.IsEnabledMessageCompanion(br.com.xpinc.stock.home.investment.domain.model.InvestmentLists, java.lang.String):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Object next;
        InvestmentFilterAdapter investmentFilterAdapter = (InvestmentFilterAdapter) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        investmentFilterAdapter.IsEnabledMessageCompanion = str;
        Iterator<T> it = investmentFilterAdapter.ToggleMessage.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            int i2 = WakelockPlusApiCompanion + 25;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.areEqual(((AssetList) it.next()).getId(), str);
                throw null;
            }
            next = it.next();
            if (Intrinsics.areEqual(((AssetList) next).getId(), str)) {
                int i3 = ArtificialStackFrames + 87;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 20 / 0;
                }
            }
        }
        AssetList assetList = (AssetList) next;
        investmentFilterAdapter.WakelockPlusApi = assetList;
        if (assetList != null) {
            investmentFilterAdapter.ColorUtilsCompanion.set(0, assetList);
            investmentFilterAdapter.notifyItemChanged(0);
        }
        return null;
    }

    private FilterHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        InvestmentTagFilterBinding investmentTagFilterBindingColorUtils = InvestmentTagFilterBinding.ColorUtils(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(investmentTagFilterBindingColorUtils, "");
        FilterHolder filterHolder = new FilterHolder(this, investmentTagFilterBindingColorUtils);
        int i2 = WakelockPlusApiCompanion + 101;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return filterHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = ArtificialStackFrames + 117;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    private void ColorUtilsCompanion(FilterHolder filterHolder, final int i) {
        String title;
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanion = i3 % 128;
        String title2 = null;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(filterHolder, "");
            this.ColorUtilsCompanion.get(i);
            title2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(filterHolder, "");
        AssetList assetList = this.ColorUtilsCompanion.get(i);
        if (i == 0 && this.ToggleMessage.isEmpty()) {
            filterHolder.ColorUtils().IsEnabledMessageCompanion.setSomaTagFilterV2VO(new SomaTagFilterV2VO(filterHolder.ColorUtils().IsEnabledMessage().getContext().getString(R.string.Messages_gKt), Integer.valueOf(R.drawable.IsEnabledMessage), null, null, null, null, 60, null));
        } else if (i == 0) {
            SomaTagFilterV2 somaTagFilterV2 = filterHolder.ColorUtils().IsEnabledMessageCompanion;
            if (assetList.getTitle().length() > 20) {
                String strSubstring = assetList.getTitle().substring(0, 20);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                String string = StringsKt.trimEnd((CharSequence) strSubstring).toString();
                String string2 = filterHolder.ColorUtils().IsEnabledMessage().getContext().getString(R.string.IsEnabledMessageCompanion);
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(string2);
                title = sb.toString();
            } else {
                title = assetList.getTitle();
                int i4 = WakelockPlusApiCompanion + 123;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
            }
            somaTagFilterV2.setSomaTagFilterV2VO(new SomaTagFilterV2VO(title, null, null, Integer.valueOf(R.drawable.ColorUtils), null, null, 54, null));
            int i6 = ArtificialStackFrames + 69;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            SomaTagFilterV2 somaTagFilterV22 = filterHolder.ColorUtils().IsEnabledMessageCompanion;
            Context context = filterHolder.ColorUtils().IsEnabledMessage().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            somaTagFilterV22.setSomaTagFilterV2VO(IsEnabledMessageCompanion(assetList, context));
        }
        SomaTagFilterV2 somaTagFilterV23 = filterHolder.ColorUtils().IsEnabledMessageCompanion;
        String title3 = assetList.getTitle();
        AssetList assetList2 = this.WakelockPlusApi;
        if (assetList2 != null) {
            title2 = assetList2.getTitle();
        } else {
            int i8 = WakelockPlusApiCompanion + 1;
            ArtificialStackFrames = i8 % 128;
            int i9 = i8 % 2;
        }
        somaTagFilterV23.setSelected(Intrinsics.areEqual(title3, title2));
        somaTagFilterV23.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentFilterAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10 = 2 % 2;
                int i11 = IsEnabledMessage + 23;
                ColorUtils = i11 % 128;
                if (i11 % 2 != 0) {
                    InvestmentFilterAdapter.ColorUtilsCompanion(this.FlutterError, i, view);
                    int i12 = 74 / 0;
                } else {
                    InvestmentFilterAdapter.ColorUtilsCompanion(this.FlutterError, i, view);
                }
                int i13 = IsEnabledMessage + 35;
                ColorUtils = i13 % 128;
                if (i13 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void FlutterError(InvestmentFilterAdapter investmentFilterAdapter, int i) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 123;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(investmentFilterAdapter, "");
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(investmentFilterAdapter, "");
            z = true;
        }
        investmentFilterAdapter.IsEnabledMessage(i, z);
        int i4 = WakelockPlusApiCompanion + 23;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ToggleMessage.isEmpty();
            obj.hashCode();
            throw null;
        }
        boolean zIsEmpty = this.ToggleMessage.isEmpty();
        Integer num = this.ColorUtils;
        int iIntValue = zIsEmpty;
        if (num != null) {
            int i3 = ArtificialStackFrames + 75;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                num.intValue();
                throw null;
            }
            iIntValue = num.intValue();
        }
        IsEnabledMessage(this, iIntValue);
    }

    private static /* synthetic */ void IsEnabledMessage(InvestmentFilterAdapter investmentFilterAdapter, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 105;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        investmentFilterAdapter.IsEnabledMessage(i, false);
        int i5 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(int r5, boolean r6) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentFilterAdapter.IsEnabledMessage(int, boolean):void");
    }

    private static SomaTagFilterV2VO IsEnabledMessageCompanion(AssetList assetList, Context context) {
        SomaTagFilterV2VO somaTagFilterV2VO;
        int i = 2 % 2;
        String lowerCase = assetList.getTitle().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        if (Intrinsics.areEqual(lowerCase, context.getString(R.string.ToggleMessage))) {
            somaTagFilterV2VO = new SomaTagFilterV2VO(assetList.getTitle(), Integer.valueOf(R.drawable.ColorUtilsCompanion), null, null, null, null, 60, null);
        } else if (Intrinsics.areEqual(lowerCase, context.getString(R.string.ToggleMessageCompanion))) {
            somaTagFilterV2VO = new SomaTagFilterV2VO(assetList.getTitle(), Integer.valueOf(R.drawable.FlutterError), null, null, null, null, 60, null);
            int i2 = WakelockPlusApiCompanion + 25;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
        } else {
            somaTagFilterV2VO = new SomaTagFilterV2VO(assetList.getTitle(), null, null, null, null, null, 62, null);
        }
        int i4 = WakelockPlusApiCompanion + 25;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return somaTagFilterV2VO;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentFilterAdapter$FilterHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentTagFilterBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentFilterAdapter;Lbr/com/xpinc/stock/home/investment/databinding/InvestmentTagFilterBinding;)V", "ColorUtils", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentTagFilterBinding;", "()Lbr/com/xpinc/stock/home/investment/databinding/InvestmentTagFilterBinding;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class FilterHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final InvestmentTagFilterBinding IsEnabledMessageCompanion;
        final /* synthetic */ InvestmentFilterAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilterHolder(InvestmentFilterAdapter investmentFilterAdapter, InvestmentTagFilterBinding investmentTagFilterBinding) {
            super(investmentTagFilterBinding.IsEnabledMessage());
            Intrinsics.checkNotNullParameter(investmentTagFilterBinding, "");
            this.IsEnabledMessageCompanion = investmentFilterAdapter;
            this.IsEnabledMessageCompanion = investmentTagFilterBinding;
        }

        public final InvestmentTagFilterBinding ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            InvestmentTagFilterBinding investmentTagFilterBinding = this.IsEnabledMessageCompanion;
            int i4 = i3 + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return investmentTagFilterBinding;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentFilterAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtilsCompanion(String str) {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        FlutterError(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion, -1599491258, 1599491259, new Object[]{this, str}, RxAppBarLayout.ColorUtilsCompanion());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Object[] objArr = {this, viewGroup, Integer.valueOf(i)};
        return (RecyclerView.ViewHolder) FlutterError(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -862936943, 862936943, objArr, RxAppBarLayout.ColorUtilsCompanion());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtils(InvestmentFilterAdapter investmentFilterAdapter, int i, View view) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 85;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        Callback.onClick_enter(view);
        try {
            if (i4 == 0) {
                FlutterError(investmentFilterAdapter, i);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            FlutterError(investmentFilterAdapter, i);
            Callback.onClick_exit();
            int i5 = WakelockPlusApiCompanion + 43;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(InvestmentFilterAdapter investmentFilterAdapter, int i, View view) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 97;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        ColorUtils(investmentFilterAdapter, i, view);
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = WakelockPlusApiCompanion + 81;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }
}
