package br.com.xpinc.stock.management.position.table.presentation.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.table.domain.model.Cell;
import br.com.xpinc.stock.management.position.table.domain.model.ColumnHeader;
import br.com.xpinc.stock.management.position.table.domain.model.RowHeader;
import com.evrencoskun.tableview.adapter.AbstractTableAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.qualtrics.digital.SamplingUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u001bJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)"}, d2 = {"Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XPTableViewAdapter;", "Lcom/evrencoskun/tableview/adapter/AbstractTableAdapter;", "Lbr/com/xpinc/stock/management/position/table/domain/model/ColumnHeader;", "Lbr/com/xpinc/stock/management/position/table/domain/model/RowHeader;", "Lbr/com/xpinc/stock/management/position/table/domain/model/Cell;", "Lbr/com/xpinc/stock/management/position/table/presentation/adapter/CellListener;", "p0", "Landroid/content/Context;", "p1", "<init>", "(Lbr/com/xpinc/stock/management/position/table/presentation/adapter/CellListener;Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "", "Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;", "p2", "p3", "", "(Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;Lbr/com/xpinc/stock/management/position/table/domain/model/Cell;I)V", "ColorUtilsCompanion", "ColorUtils", "(Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;Lbr/com/xpinc/stock/management/position/table/domain/model/ColumnHeader;)V", "(Lcom/evrencoskun/tableview/adapter/recyclerview/holder/AbstractViewHolder;Lbr/com/xpinc/stock/management/position/table/domain/model/RowHeader;I)V", "Landroid/view/View;", "FlutterError", "(Landroid/view/ViewGroup;)Landroid/view/View;", "(I)I", "IsEnabledMessageCompanion", "_CREATION", "Lbr/com/xpinc/stock/management/position/table/presentation/adapter/CellListener;", "WakelockPlusApiCodec", "Landroid/content/Context;", "WakelockPlusApiCompanioncodec2", "I", "_BOUNDARY", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApi", "Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XPTableViewAdapter$listenerRecycler$1;", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/stock/management/position/table/presentation/adapter/XPTableViewAdapter$listenerRecycler$1;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPTableViewAdapter extends AbstractTableAdapter<ColumnHeader, RowHeader, Cell> {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 1;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final XPTableViewAdapter$listenerRecycler$1 Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final CellListener FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~((~i5) | i6);
        int i11 = i9 | i10 | (~(i6 | i4));
        int i12 = (~(i4 | i5)) | (~(i7 | i5));
        int i13 = i8 | i10;
        int i14 = i5 + i6 + i2 + (793188503 * i) + (2090109681 * i3);
        int i15 = i14 * i14;
        int i16 = (837707615 * i5) + 1286602752 + ((-1676358574) * i6) + (i11 * (-838022063)) + (1676044126 * i12) + ((-838022063) * i13) + ((-838336512) * i2) + (1186463744 * i) + (1166540800 * i3) + ((-1956446208) * i15);
        int i17 = ((i5 * 1389925299) - 652765764) + (i6 * 1389927018) + (i11 * 573) + (i12 * (-1146)) + (i13 * 573) + (i2 * 1389926445) + (i * (-1551828341)) + (i3 * (-2047638435)) + (i15 * 1214709760);
        return i16 + ((i17 * i17) * 445972480) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [br.com.xpinc.stock.management.position.table.presentation.adapter.XPTableViewAdapter$listenerRecycler$1] */
    public XPTableViewAdapter(CellListener cellListener, Context context) {
        Intrinsics.checkNotNullParameter(cellListener, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = cellListener;
        this.ColorUtilsCompanion = context;
        this.IsEnabledMessage = ViewExtensionsKt.FlutterError(context, R.attr.ColorUtilsCompanion);
        this.IsEnabledMessageCompanion = ViewExtensionsKt.FlutterError(context, R.attr.FlutterError);
        this.ColorUtils = ViewExtensionsKt.FlutterError(context, R.attr.FlutterError);
        this.WakelockPlusApi = ViewExtensionsKt.FlutterError(context, android.R.attr.textColorPrimary);
        this.Messages_gKt = new RecyclerView.OnScrollListener() { // from class: br.com.xpinc.stock.management.position.table.presentation.adapter.XPTableViewAdapter$listenerRecycler$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView p0, int p1) {
                boolean z;
                int i = 2 % 2;
                int i2 = FlutterError + 61;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    super.onScrollStateChanged(p0, p1);
                    XPTableViewAdapter.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                super.onScrollStateChanged(p0, p1);
                CellListener cellListenerColorUtilsCompanion = XPTableViewAdapter.ColorUtilsCompanion(this.ColorUtilsCompanion);
                if (p1 != 0) {
                    int i3 = IsEnabledMessage + 45;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    z = true;
                } else {
                    z = false;
                }
                cellListenerColorUtilsCompanion.ColorUtilsCompanion(z);
            }
        };
    }

    public static final /* synthetic */ CellListener ColorUtilsCompanion(XPTableViewAdapter xPTableViewAdapter) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 123;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        CellListener cellListener = xPTableViewAdapter.FlutterError;
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        return cellListener;
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final /* synthetic */ void ColorUtilsCompanion(AbstractViewHolder abstractViewHolder, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 5;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(abstractViewHolder, (ColumnHeader) obj);
        int i4 = CoroutineDebuggingKt + 15;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final /* synthetic */ void ColorUtilsCompanion(AbstractViewHolder abstractViewHolder, Object obj, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 79;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        Object obj2 = null;
        IsEnabledMessage(abstractViewHolder, (Cell) obj, i);
        if (i4 != 0) {
            throw null;
        }
        int i5 = CoroutineDebuggingKt + 53;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final /* synthetic */ void IsEnabledMessageCompanion(AbstractViewHolder abstractViewHolder, Object obj, int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 59;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion(abstractViewHolder, (RowHeader) obj, i);
        int i5 = CoroutineDebuggingKt + 25;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final AbstractViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        RecyclerView recyclerView = (RecyclerView) viewGroup;
        recyclerView.removeOnScrollListener(this.Messages_gKt);
        recyclerView.addOnScrollListener(this.Messages_gKt);
        View viewInflate = LayoutInflater.from(recyclerView.getContext()).inflate(R.layout._BOUNDARY, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        XpCellViewHolder xpCellViewHolder = new XpCellViewHolder(viewInflate);
        int i2 = ICustomTabsCallback + 83;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 70 / 0;
        }
        return xpCellViewHolder;
    }

    private void IsEnabledMessage(AbstractViewHolder abstractViewHolder, Cell cell, int i) {
        int i2;
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(abstractViewHolder, "");
        XpCellViewHolder xpCellViewHolder = (XpCellViewHolder) abstractViewHolder;
        ViewParent parent = xpCellViewHolder.IsEnabledMessage().getParent();
        Intrinsics.checkNotNull(parent, "");
        ViewGroup viewGroup = (ViewGroup) parent;
        TextView textViewIsEnabledMessage = xpCellViewHolder.IsEnabledMessage();
        Intrinsics.checkNotNull(cell);
        textViewIsEnabledMessage.setText(cell.getValue());
        xpCellViewHolder.IsEnabledMessage().setTextColor(this.WakelockPlusApi);
        if (i % 2 == 0) {
            i2 = this.IsEnabledMessage;
            int i4 = ICustomTabsCallback + 5;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
        } else {
            i2 = this.IsEnabledMessageCompanion;
        }
        viewGroup.setBackgroundColor(i2);
        ViewGroup.LayoutParams layoutParams = xpCellViewHolder.IsEnabledMessage().getLayoutParams();
        layoutParams.width = (int) this.ColorUtilsCompanion.getResources().getDimension(cell.getTypeColumnEnum().getWidth());
        xpCellViewHolder.IsEnabledMessage().setLayoutParams(layoutParams);
        Integer colorText = cell.getColorText();
        if (colorText != null) {
            int i6 = CoroutineDebuggingKt + 63;
            ICustomTabsCallback = i6 % 128;
            if (i6 % 2 != 0) {
                xpCellViewHolder.IsEnabledMessage().setTextColor(ContextCompat.getColor(viewGroup.getContext(), colorText.intValue()));
            } else {
                xpCellViewHolder.IsEnabledMessage().setTextColor(ContextCompat.getColor(viewGroup.getContext(), colorText.intValue()));
                throw null;
            }
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ViewGroup viewGroup = (ViewGroup) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout._CREATION, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        XpColumnHeaderViewHolder xpColumnHeaderViewHolder = new XpColumnHeaderViewHolder(viewInflate);
        int i2 = ICustomTabsCallback + 79;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return xpColumnHeaderViewHolder;
    }

    private void ColorUtils(AbstractViewHolder abstractViewHolder, ColumnHeader columnHeader) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 15;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(abstractViewHolder, "");
        XpColumnHeaderViewHolder xpColumnHeaderViewHolder = (XpColumnHeaderViewHolder) abstractViewHolder;
        ViewParent parent = xpColumnHeaderViewHolder.IsEnabledMessage().getParent();
        Intrinsics.checkNotNull(parent, "");
        TextView textViewIsEnabledMessage = xpColumnHeaderViewHolder.IsEnabledMessage();
        Intrinsics.checkNotNull(columnHeader);
        textViewIsEnabledMessage.setText(columnHeader.getName());
        ViewGroup.LayoutParams layoutParams = xpColumnHeaderViewHolder.IsEnabledMessage().getLayoutParams();
        layoutParams.width = (int) this.ColorUtilsCompanion.getResources().getDimension(columnHeader.getTypeColumnEnum().getWidth());
        xpColumnHeaderViewHolder.IsEnabledMessage().setLayoutParams(layoutParams);
        xpColumnHeaderViewHolder.IsEnabledMessage().setLayoutParams(layoutParams);
        ((ViewGroup) parent).setBackgroundColor(this.ColorUtils);
        int i4 = ICustomTabsCallback + 87;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final AbstractViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.CoroutineDebuggingKt, viewGroup, false);
        Intrinsics.checkNotNull(viewInflate);
        XpRowHeaderViewHolder xpRowHeaderViewHolder = new XpRowHeaderViewHolder(viewInflate);
        int i2 = ICustomTabsCallback + 117;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return xpRowHeaderViewHolder;
    }

    private void ColorUtilsCompanion(AbstractViewHolder p0, RowHeader p1, int p2) {
        int i;
        int i2;
        int i3;
        int i4 = 2 % 2;
        int i5 = ICustomTabsCallback + 17;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        XpRowHeaderViewHolder xpRowHeaderViewHolder = (XpRowHeaderViewHolder) p0;
        ViewParent parent = xpRowHeaderViewHolder.IsEnabledMessageCompanion().getParent();
        Intrinsics.checkNotNull(parent, "");
        ViewGroup viewGroup = (ViewGroup) parent;
        TextView textViewIsEnabledMessageCompanion = xpRowHeaderViewHolder.IsEnabledMessageCompanion();
        Intrinsics.checkNotNull(p1);
        textViewIsEnabledMessageCompanion.setText(p1.getName());
        xpRowHeaderViewHolder.IsEnabledMessage().setVisibility(p1.getShowUndefinedPriceImage() ? 0 : 8);
        if (p2 % 2 == 0) {
            int i7 = ICustomTabsCallback + 1;
            int i8 = i7 % 128;
            CoroutineDebuggingKt = i8;
            int i9 = i7 % 2;
            i = this.IsEnabledMessage;
            i2 = i8 + 105;
            i3 = i2 % 128;
        } else {
            i = this.IsEnabledMessageCompanion;
            i2 = CoroutineDebuggingKt + 123;
            i3 = i2 % 128;
        }
        ICustomTabsCallback = i3;
        int i10 = i2 % 2;
        viewGroup.setBackgroundColor(i);
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final View FlutterError(ViewGroup p0) {
        LayoutInflater layoutInflaterFrom;
        int i;
        int i2 = 2 % 2;
        int i3 = CoroutineDebuggingKt + 57;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            layoutInflaterFrom = LayoutInflater.from(p0.getContext());
            i = R.layout.ICustomTabsCallbackDefault;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            layoutInflaterFrom = LayoutInflater.from(p0.getContext());
            i = R.layout.ICustomTabsCallbackDefault;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        int i4 = ICustomTabsCallback + 63;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return viewInflate;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 69;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        if (i2 % 2 != 0) {
            int i4 = 46 / 0;
        }
        int i5 = i3 + 41;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return Integer.valueOf(iIntValue);
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final AbstractViewHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        return (AbstractViewHolder) ColorUtilsCompanion(SamplingUtil.IsEnabledMessage(), new Object[]{this, viewGroup}, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), -1313586367, 1313586368);
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final int FlutterError(int p0) {
        return ((Integer) ColorUtilsCompanion(SamplingUtil.IsEnabledMessage(), new Object[]{this, Integer.valueOf(p0)}, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), -915693629, 915693629)).intValue();
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final int IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback;
        int i3 = i2 + 17;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 31;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return p0;
    }

    @Override // com.evrencoskun.tableview.adapter.ITableAdapter
    public final int IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 39;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = i3 + 105;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return p0;
    }
}
