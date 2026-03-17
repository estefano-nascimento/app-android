package br.com.xpinc.stock.analysis.watchlistdetail.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.analysis.watchlistdetail.BR;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartDescription;
import br.com.xpinc.stock.widget.xpviewcomponents.XPTitleDescriptionRowView;

/* JADX INFO: loaded from: classes3.dex */
public class LayoutDescriptionChartBindingImpl extends LayoutDescriptionChartBinding {
    private static int ArtificialStackFrames = 0;
    private static int ICustomTabsCallbackDefault = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY = 1;
    private static int _CREATION = 1;
    private long WakelockPlusApiCodec;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.FlutterError, 7);
        sparseIntArray.put(R.id.ICustomTabsCallback, 8);
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 9);
        int i = ArtificialStackFrames + 15;
        _BOUNDARY = i % 128;
        int i2 = i % 2;
    }

    public LayoutDescriptionChartBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 10, WakelockPlusApiCompanionExternalSyntheticLambda1, WakelockPlusApiCompanioncodec2));
    }

    private LayoutDescriptionChartBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[9], (XPTitleDescriptionRowView) objArr[5], (XPTitleDescriptionRowView) objArr[1], (XPTitleDescriptionRowView) objArr[4], (XPTitleDescriptionRowView) objArr[2], (XPTitleDescriptionRowView) objArr[6], (XPTitleDescriptionRowView) objArr[3], (View) objArr[8]);
        this.WakelockPlusApiCodec = -1L;
        this.ColorUtils.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.FlutterError.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        constraintLayout.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCodec != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = _CREATION + 21;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        if (BR.FlutterError == i) {
            int i5 = _CREATION + 53;
            ICustomTabsCallbackDefault = i5 % 128;
            int i6 = i5 % 2;
            ColorUtils((ChartDescription) obj);
            z = true;
        } else {
            z = false;
        }
        int i7 = ICustomTabsCallbackDefault + 63;
        _CREATION = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 81 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.databinding.LayoutDescriptionChartBinding
    public final void ColorUtils(ChartDescription chartDescription) {
        this.ToggleMessage = chartDescription;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String low;
        String open;
        String high;
        String amountVolume;
        String dateAndTime;
        String close;
        synchronized (this) {
            j = this.WakelockPlusApiCodec;
            this.WakelockPlusApiCodec = 0L;
        }
        ChartDescription chartDescription = this.ToggleMessage;
        long j2 = j & 3;
        if (j2 == 0 || chartDescription == null) {
            low = null;
            open = null;
            high = null;
            amountVolume = null;
            dateAndTime = null;
            close = null;
        } else {
            low = chartDescription.getLow();
            open = chartDescription.getOpen();
            high = chartDescription.getHigh();
            dateAndTime = chartDescription.getDateAndTime();
            close = chartDescription.getClose();
            amountVolume = chartDescription.getAmountVolume();
        }
        if (j2 != 0) {
            this.ColorUtils.setDescriptionRow(low);
            this.IsEnabledMessageCompanion.setDescriptionRow(open);
            this.FlutterError.setDescriptionRow(high);
            this.ToggleMessageCompanion.setDescriptionRow(close);
            this.WakelockPlusApi.setDescriptionRow(dateAndTime);
            this.WakelockPlusApiCompanion.setDescriptionRow(amountVolume);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallbackDefault + 45;
        int i5 = i4 % 128;
        _CREATION = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 13;
        ICustomTabsCallbackDefault = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
