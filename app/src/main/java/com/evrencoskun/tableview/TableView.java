package com.evrencoskun.tableview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.evrencoskun.tableview.adapter.AbstractTableAdapter;
import com.evrencoskun.tableview.adapter.recyclerview.CellRecyclerView;
import com.evrencoskun.tableview.adapter.recyclerview.holder.AbstractViewHolder;
import com.evrencoskun.tableview.handler.ColumnSortHandler;
import com.evrencoskun.tableview.handler.ColumnWidthHandler;
import com.evrencoskun.tableview.handler.FilterHandler;
import com.evrencoskun.tableview.handler.PreferencesHandler;
import com.evrencoskun.tableview.handler.ScrollHandler;
import com.evrencoskun.tableview.handler.SelectionHandler;
import com.evrencoskun.tableview.handler.VisibilityHandler;
import com.evrencoskun.tableview.layoutmanager.CellLayoutManager;
import com.evrencoskun.tableview.layoutmanager.ColumnHeaderLayoutManager;
import com.evrencoskun.tableview.layoutmanager.ColumnLayoutManager;
import com.evrencoskun.tableview.listener.ITableViewListener;
import com.evrencoskun.tableview.listener.TableViewLayoutChangeListener;
import com.evrencoskun.tableview.listener.itemclick.ColumnHeaderRecyclerViewItemClickListener;
import com.evrencoskun.tableview.listener.itemclick.RowHeaderRecyclerViewItemClickListener;
import com.evrencoskun.tableview.listener.scroll.HorizontalRecyclerViewListener;
import com.evrencoskun.tableview.listener.scroll.VerticalRecyclerViewListener;
import com.evrencoskun.tableview.preference.Preferences;
import com.evrencoskun.tableview.preference.SavedState;

/* JADX INFO: loaded from: classes4.dex */
public class TableView extends FrameLayout implements ITableView {
    private FilterHandler ArtificialStackFrames;
    public SelectionHandler ColorUtils;
    protected CellRecyclerView ColorUtilsCompanion;
    private HorizontalRecyclerViewListener CoroutineDebuggingKt;
    public ScrollHandler FlutterError;
    private DividerItemDecoration ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private int ICustomTabsCallbackStub;
    private int ICustomTabsCallbackStubProxy;
    private PreferencesHandler ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private LinearLayoutManager ICustomTabsServiceDefault;
    private ITableViewListener ICustomTabsServiceStub;
    private boolean ICustomTabsServiceStubProxy;
    private int ICustomTabsService_Parcel;
    private boolean IEngagementSignalsCallback;
    private int IEngagementSignalsCallbackDefault;
    private DividerItemDecoration IEngagementSignalsCallbackStub;
    private VerticalRecyclerViewListener IEngagementSignalsCallbackStubProxy;
    private VisibilityHandler IPostMessageServiceDefault;
    protected CellRecyclerView IsEnabledMessage;
    protected CellRecyclerView IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private boolean ToggleMessage;
    protected AbstractTableAdapter ToggleMessageCompanion;
    private CellLayoutManager WakelockPlusApi;
    private ColumnHeaderLayoutManager WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private ColumnWidthHandler WakelockPlusApiCompanionExternalSyntheticLambda0;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private ColumnSortHandler WakelockPlusApiCompanioncodec2;
    private boolean _BOUNDARY;
    private boolean _CREATION;

    public TableView(Context context) {
        super(context);
        this.ICustomTabsService = -1;
        this.ICustomTabsServiceStubProxy = true;
        this.IEngagementSignalsCallback = true;
        this.WakelockPlusApiCompanion = false;
        this.ToggleMessage = false;
        this.Messages_gKt = false;
        FlutterError(null);
        ICustomTabsService();
    }

    public TableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ICustomTabsService = -1;
        this.ICustomTabsServiceStubProxy = true;
        this.IEngagementSignalsCallback = true;
        this.WakelockPlusApiCompanion = false;
        this.ToggleMessage = false;
        this.Messages_gKt = false;
        FlutterError(attributeSet);
        ICustomTabsService();
    }

    public TableView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ICustomTabsService = -1;
        this.ICustomTabsServiceStubProxy = true;
        this.IEngagementSignalsCallback = true;
        this.WakelockPlusApiCompanion = false;
        this.ToggleMessage = false;
        this.Messages_gKt = false;
        FlutterError(null);
        ICustomTabsService();
    }

    private void FlutterError(AttributeSet attributeSet) {
        this.ICustomTabsCallbackStub = (int) getResources().getDimension(R.dimen.ColorUtils);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (int) getResources().getDimension(R.dimen.IsEnabledMessage);
        this.ICustomTabsCallbackStubProxy = ContextCompat.getColor(getContext(), R.color.ColorUtils);
        this.ICustomTabsService_Parcel = ContextCompat.getColor(getContext(), R.color.ColorUtilsCompanion);
        this.IEngagementSignalsCallbackDefault = ContextCompat.getColor(getContext(), R.color.IsEnabledMessage);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.ToggleMessage, 0, 0);
        try {
            this.ICustomTabsCallbackStub = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.WakelockPlusApiCompanioncodec2, this.ICustomTabsCallbackStub);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.ICustomTabsCallbackStubProxy = typedArrayObtainStyledAttributes.getColor(R.styleable.WakelockPlusApiCodec, this.ICustomTabsCallbackStubProxy);
            this.ICustomTabsService_Parcel = typedArrayObtainStyledAttributes.getColor(R.styleable.ICustomTabsCallback, this.ICustomTabsService_Parcel);
            this.IEngagementSignalsCallbackDefault = typedArrayObtainStyledAttributes.getColor(R.styleable.ArtificialStackFrames, this.IEngagementSignalsCallbackDefault);
            this.ICustomTabsService = typedArrayObtainStyledAttributes.getColor(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda1, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion));
            this.IEngagementSignalsCallback = typedArrayObtainStyledAttributes.getBoolean(R.styleable._BOUNDARY, this.IEngagementSignalsCallback);
            this.ICustomTabsServiceStubProxy = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ICustomTabsCallbackDefault, this.ICustomTabsServiceStubProxy);
            this.WakelockPlusApiCompanion = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ToggleMessageCompanion, this.WakelockPlusApiCompanion);
            this.ToggleMessage = typedArrayObtainStyledAttributes.getBoolean(R.styleable.WakelockPlusApiCompanion, this.ToggleMessage);
            this.Messages_gKt = typedArrayObtainStyledAttributes.getBoolean(R.styleable.WakelockPlusApi, this.Messages_gKt);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void ICustomTabsService() {
        this.IsEnabledMessage = ICustomTabsCallbackStub();
        this.IsEnabledMessageCompanion = ICustomTabsCallbackStubProxy();
        this.ColorUtilsCompanion = ICustomTabsCallback_Parcel();
        addView(this.IsEnabledMessage);
        addView(this.IsEnabledMessageCompanion);
        addView(this.ColorUtilsCompanion);
        this.ColorUtils = new SelectionHandler(this);
        this.IPostMessageServiceDefault = new VisibilityHandler(this);
        this.FlutterError = new ScrollHandler(this);
        this.ICustomTabsCallback_Parcel = new PreferencesHandler(this);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new ColumnWidthHandler(this);
        IEngagementSignalsCallback();
    }

    private void IEngagementSignalsCallback() {
        VerticalRecyclerViewListener verticalRecyclerViewListener = new VerticalRecyclerViewListener(this);
        this.IEngagementSignalsCallbackStubProxy = verticalRecyclerViewListener;
        this.IsEnabledMessageCompanion.addOnItemTouchListener(verticalRecyclerViewListener);
        this.ColorUtilsCompanion.addOnItemTouchListener(this.IEngagementSignalsCallbackStubProxy);
        HorizontalRecyclerViewListener horizontalRecyclerViewListener = new HorizontalRecyclerViewListener(this);
        this.CoroutineDebuggingKt = horizontalRecyclerViewListener;
        this.IsEnabledMessage.addOnItemTouchListener(horizontalRecyclerViewListener);
        if (this.Messages_gKt) {
            this.IsEnabledMessage.addOnItemTouchListener(new ColumnHeaderRecyclerViewItemClickListener(this.IsEnabledMessage, this));
        }
        if (this.ToggleMessage) {
            this.IsEnabledMessageCompanion.addOnItemTouchListener(new RowHeaderRecyclerViewItemClickListener(this.IsEnabledMessageCompanion, this));
        }
        TableViewLayoutChangeListener tableViewLayoutChangeListener = new TableViewLayoutChangeListener(this);
        this.IsEnabledMessage.addOnLayoutChangeListener(tableViewLayoutChangeListener);
        this.ColorUtilsCompanion.addOnLayoutChangeListener(tableViewLayoutChangeListener);
    }

    private CellRecyclerView ICustomTabsCallbackStub() {
        CellRecyclerView cellRecyclerView = new CellRecyclerView(getContext());
        if (this.WakelockPlusApiCodec == null) {
            this.WakelockPlusApiCodec = new ColumnHeaderLayoutManager(getContext(), this);
        }
        cellRecyclerView.setLayoutManager(this.WakelockPlusApiCodec);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        layoutParams.leftMargin = this.ICustomTabsCallbackStub;
        cellRecyclerView.setLayoutParams(layoutParams);
        if (this.ICustomTabsServiceStubProxy) {
            if (this.ICustomTabsCallback == null) {
                this.ICustomTabsCallback = IsEnabledMessageCompanion(0);
            }
            cellRecyclerView.addItemDecoration(this.ICustomTabsCallback);
        }
        return cellRecyclerView;
    }

    private CellRecyclerView ICustomTabsCallbackStubProxy() {
        CellRecyclerView cellRecyclerView = new CellRecyclerView(getContext());
        if (this.ICustomTabsServiceDefault == null) {
            this.ICustomTabsServiceDefault = new LinearLayoutManager(getContext(), 1, false);
        }
        cellRecyclerView.setLayoutManager(this.ICustomTabsServiceDefault);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ICustomTabsCallbackStub, -2);
        layoutParams.topMargin = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        cellRecyclerView.setLayoutParams(layoutParams);
        if (this.IEngagementSignalsCallback) {
            if (this.IEngagementSignalsCallbackStub == null) {
                this.IEngagementSignalsCallbackStub = IsEnabledMessageCompanion(1);
            }
            cellRecyclerView.addItemDecoration(this.IEngagementSignalsCallbackStub);
        }
        return cellRecyclerView;
    }

    private CellRecyclerView ICustomTabsCallback_Parcel() {
        CellRecyclerView cellRecyclerView = new CellRecyclerView(getContext());
        cellRecyclerView.setMotionEventSplittingEnabled(false);
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = new CellLayoutManager(getContext(), this);
        }
        cellRecyclerView.setLayoutManager(this.WakelockPlusApi);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.ICustomTabsCallbackStub;
        layoutParams.topMargin = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        cellRecyclerView.setLayoutParams(layoutParams);
        if (this.IEngagementSignalsCallback) {
            if (this.IEngagementSignalsCallbackStub == null) {
                this.IEngagementSignalsCallbackStub = IsEnabledMessageCompanion(1);
            }
            cellRecyclerView.addItemDecoration(this.IEngagementSignalsCallbackStub);
        }
        return cellRecyclerView;
    }

    public <CH, RH, C> void setAdapter(AbstractTableAdapter<CH, RH, C> abstractTableAdapter) {
        if (abstractTableAdapter != null) {
            this.ToggleMessageCompanion = abstractTableAdapter;
            int i = this.ICustomTabsCallbackStub;
            abstractTableAdapter.ToggleMessageCompanion = i;
            View view = abstractTableAdapter.Messages_gKt;
            if (view != null) {
                view.getLayoutParams().width = i;
            }
            this.ToggleMessageCompanion.IsEnabledMessage = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            AbstractTableAdapter abstractTableAdapter2 = this.ToggleMessageCompanion;
            abstractTableAdapter2.ArtificialStackFrames = this;
            abstractTableAdapter2.FlutterError();
            this.IsEnabledMessage.setAdapter(this.ToggleMessageCompanion.ToggleMessage);
            this.IsEnabledMessageCompanion.setAdapter(this.ToggleMessageCompanion.WakelockPlusApiCompanion);
            this.ColorUtilsCompanion.setAdapter(this.ToggleMessageCompanion.IsEnabledMessageCompanion);
            this.WakelockPlusApiCompanioncodec2 = new ColumnSortHandler(this);
            this.ArtificialStackFrames = new FilterHandler(this);
        }
    }

    public void setHasFixedWidth(boolean z) {
        this._CREATION = z;
        this.IsEnabledMessage.setHasFixedSize(z);
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final ColumnHeaderLayoutManager IsEnabledMessage() {
        if (this.WakelockPlusApiCodec == null) {
            this.WakelockPlusApiCodec = new ColumnHeaderLayoutManager(getContext(), this);
        }
        return this.WakelockPlusApiCodec;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final CellLayoutManager FlutterError() {
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = new CellLayoutManager(getContext(), this);
        }
        return this.WakelockPlusApi;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final LinearLayoutManager ToggleMessageCompanion() {
        if (this.ICustomTabsServiceDefault == null) {
            this.ICustomTabsServiceDefault = new LinearLayoutManager(getContext(), 1, false);
        }
        return this.ICustomTabsServiceDefault;
    }

    public void setSelectedCell(int i, int i2) {
        if (this.WakelockPlusApi == null) {
            this.WakelockPlusApi = new CellLayoutManager(getContext(), this);
        }
        CellRecyclerView cellRecyclerView = (CellRecyclerView) this.WakelockPlusApi.findViewByPosition(i2);
        AbstractViewHolder abstractViewHolder = cellRecyclerView != null ? (AbstractViewHolder) cellRecyclerView.findViewHolderForAdapterPosition(i) : null;
        SelectionHandler selectionHandler = this.ColorUtils;
        selectionHandler.FlutterError(abstractViewHolder);
        selectionHandler.ColorUtilsCompanion = i;
        selectionHandler.IsEnabledMessage = i2;
        if (selectionHandler.IsEnabledMessageCompanion) {
            selectionHandler.IsEnabledMessage();
        }
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final DividerItemDecoration WakelockPlusApi() {
        if (this.ICustomTabsCallback == null) {
            this.ICustomTabsCallback = IsEnabledMessageCompanion(0);
        }
        return this.ICustomTabsCallback;
    }

    private DividerItemDecoration IsEnabledMessageCompanion(int i) {
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getContext(), i);
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.IsEnabledMessage);
        if (drawable == null) {
            return dividerItemDecoration;
        }
        int i2 = this.ICustomTabsService;
        if (i2 != -1) {
            drawable.setColorFilter(i2, PorterDuff.Mode.SRC_ATOP);
        }
        if (drawable != null) {
            dividerItemDecoration.IsEnabledMessageCompanion = drawable;
            return dividerItemDecoration;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void setRowHeaderWidth(int i) {
        this.ICustomTabsCallbackStub = i;
        ViewGroup.LayoutParams layoutParams = this.IsEnabledMessageCompanion.getLayoutParams();
        layoutParams.width = i;
        this.IsEnabledMessageCompanion.setLayoutParams(layoutParams);
        this.IsEnabledMessageCompanion.requestLayout();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.IsEnabledMessage.getLayoutParams();
        layoutParams2.leftMargin = i;
        this.IsEnabledMessage.setLayoutParams(layoutParams2);
        this.IsEnabledMessage.requestLayout();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.ColorUtilsCompanion.getLayoutParams();
        layoutParams3.leftMargin = i;
        this.ColorUtilsCompanion.setLayoutParams(layoutParams3);
        this.ColorUtilsCompanion.requestLayout();
        AbstractTableAdapter abstractTableAdapter = this.ToggleMessageCompanion;
        if (abstractTableAdapter != null) {
            abstractTableAdapter.ToggleMessageCompanion = i;
            View view = abstractTableAdapter.Messages_gKt;
            if (view != null) {
                view.getLayoutParams().width = i;
            }
        }
    }

    public void setColumnWidth(int i, int i2) {
        ColumnWidthHandler columnWidthHandler = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        columnWidthHandler.FlutterError.IsEnabledMessage().IsEnabledMessage.put(i, i2);
        CellLayoutManager cellLayoutManagerFlutterError = columnWidthHandler.FlutterError.FlutterError();
        for (int i3 = 0; i3 < cellLayoutManagerFlutterError.FlutterError.getAdapter().getItemCount(); i3++) {
            cellLayoutManagerFlutterError.IsEnabledMessage(i3, i, i2);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        PreferencesHandler preferencesHandler = this.ICustomTabsCallback_Parcel;
        Preferences preferences = new Preferences();
        preferences.columnPosition = preferencesHandler.ColorUtilsCompanion.IsEnabledMessageCompanion.findFirstVisibleItemPosition();
        ColumnHeaderLayoutManager columnHeaderLayoutManager = preferencesHandler.ColorUtilsCompanion.IsEnabledMessageCompanion;
        View viewFindViewByPosition = columnHeaderLayoutManager.findViewByPosition(columnHeaderLayoutManager.findFirstVisibleItemPosition());
        preferences.columnPositionOffset = viewFindViewByPosition != null ? viewFindViewByPosition.getLeft() : 0;
        preferences.rowPosition = preferencesHandler.ColorUtilsCompanion.FlutterError.findFirstVisibleItemPosition();
        LinearLayoutManager linearLayoutManager = preferencesHandler.ColorUtilsCompanion.FlutterError;
        View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(linearLayoutManager.findFirstVisibleItemPosition());
        preferences.rowPositionOffset = viewFindViewByPosition2 != null ? viewFindViewByPosition2.getLeft() : 0;
        preferences.selectedColumnPosition = preferencesHandler.ColorUtils.ColorUtilsCompanion;
        preferences.selectedRowPosition = preferencesHandler.ColorUtils.IsEnabledMessage;
        savedState.preferences = preferences;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        PreferencesHandler preferencesHandler = this.ICustomTabsCallback_Parcel;
        Preferences preferences = savedState.preferences;
        ScrollHandler scrollHandler = preferencesHandler.ColorUtilsCompanion;
        int i = preferences.columnPosition;
        int i2 = preferences.columnPositionOffset;
        if (!((View) scrollHandler.IsEnabledMessage).isShown()) {
            scrollHandler.IsEnabledMessage.ToggleMessage().IsEnabledMessageCompanion = i;
            scrollHandler.IsEnabledMessage.ToggleMessage().ColorUtils = i2;
        }
        scrollHandler.IsEnabledMessage.IsEnabledMessage().scrollToPositionWithOffset(i, i2);
        CellLayoutManager cellLayoutManagerFlutterError = scrollHandler.IsEnabledMessage.FlutterError();
        for (int iFindFirstVisibleItemPosition = cellLayoutManagerFlutterError.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition < cellLayoutManagerFlutterError.findLastVisibleItemPosition() + 1; iFindFirstVisibleItemPosition++) {
            RecyclerView recyclerView = (RecyclerView) cellLayoutManagerFlutterError.findViewByPosition(iFindFirstVisibleItemPosition);
            if (recyclerView != null) {
                ((ColumnLayoutManager) recyclerView.getLayoutManager()).scrollToPositionWithOffset(i, i2);
            }
        }
        ScrollHandler scrollHandler2 = preferencesHandler.ColorUtilsCompanion;
        int i3 = preferences.rowPosition;
        int i4 = preferences.rowPositionOffset;
        scrollHandler2.FlutterError.scrollToPositionWithOffset(i3, i4);
        scrollHandler2.ColorUtilsCompanion.scrollToPositionWithOffset(i3, i4);
        preferencesHandler.ColorUtils.ColorUtilsCompanion = preferences.selectedColumnPosition;
        preferencesHandler.ColorUtils.IsEnabledMessage = preferences.selectedRowPosition;
    }

    public void setSelectedColumn(int i) {
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) this.IsEnabledMessage.findViewHolderForAdapterPosition(i);
        SelectionHandler selectionHandler = this.ColorUtils;
        selectionHandler.FlutterError(abstractViewHolder);
        selectionHandler.ColorUtilsCompanion = i;
        selectionHandler.ColorUtilsCompanion();
        selectionHandler.IsEnabledMessage = -1;
    }

    public void setSelectedRow(int i) {
        AbstractViewHolder abstractViewHolder = (AbstractViewHolder) this.IsEnabledMessageCompanion.findViewHolderForAdapterPosition(i);
        SelectionHandler selectionHandler = this.ColorUtils;
        selectionHandler.FlutterError(abstractViewHolder);
        selectionHandler.IsEnabledMessage = i;
        selectionHandler.IsEnabledMessageCompanion();
        selectionHandler.ColorUtilsCompanion = -1;
    }

    public void setUnSelectedColor(int i) {
        this.ICustomTabsService_Parcel = i;
    }

    public void setTableViewListener(ITableViewListener iTableViewListener) {
        this.ICustomTabsServiceStub = iTableViewListener;
    }

    public void setShowVerticalSeparators(boolean z) {
        this.IEngagementSignalsCallback = z;
    }

    public void setShowHorizontalSeparators(boolean z) {
        this.ICustomTabsServiceStubProxy = z;
    }

    public void setShadowColor(int i) {
        this.IEngagementSignalsCallbackDefault = i;
    }

    public void setSeparatorColor(int i) {
        this.ICustomTabsService = i;
    }

    public void setSelectedColor(int i) {
        this.ICustomTabsCallbackStubProxy = i;
    }

    public void setIgnoreSelectionColors(boolean z) {
        this.ICustomTabsCallbackDefault = z;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final boolean ICustomTabsServiceDefault() {
        return this._BOUNDARY;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final boolean ICustomTabsCallback() {
        return this.ICustomTabsServiceStubProxy;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final boolean CoroutineDebuggingKt() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final boolean ICustomTabsCallbackDefault() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final boolean _BOUNDARY() {
        return this._CREATION;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final VerticalRecyclerViewListener _CREATION() {
        return this.IEngagementSignalsCallbackStubProxy;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.ICustomTabsService_Parcel;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final ITableViewListener ArtificialStackFrames() {
        return this.ICustomTabsServiceStub;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final int WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IEngagementSignalsCallbackDefault;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final SelectionHandler WakelockPlusApiCodec() {
        return this.ColorUtils;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final int WakelockPlusApiCompanioncodec2() {
        return this.ICustomTabsCallbackStubProxy;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final ScrollHandler Messages_gKt() {
        return this.FlutterError;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final CellRecyclerView WakelockPlusApiCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final HorizontalRecyclerViewListener ToggleMessage() {
        return this.CoroutineDebuggingKt;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final CellRecyclerView ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final CellRecyclerView ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.evrencoskun.tableview.ITableView
    public final AbstractTableAdapter IsEnabledMessageCompanion() {
        return this.ToggleMessageCompanion;
    }
}
