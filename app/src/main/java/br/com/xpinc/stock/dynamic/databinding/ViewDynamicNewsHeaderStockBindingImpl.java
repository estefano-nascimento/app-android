package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.data.model.InsightHeaderVO;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicNewsHeaderStockBindingImpl extends ViewDynamicNewsHeaderStockBinding {
    private static int ArtificialStackFrames = 1;
    private static final SparseIntArray ToggleMessage;
    private static int WakelockPlusApiCodec = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private long Messages_gKt;
    private final RelativeLayout ToggleMessageCompanion;
    private final SomaTextView WakelockPlusApi;
    private final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ToggleMessage = sparseIntArray;
        sparseIntArray.put(R.id.IsEnabledMessageCompanion, 6);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    public ViewDynamicNewsHeaderStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, WakelockPlusApiCompanion, ToggleMessage));
    }

    private ViewDynamicNewsHeaderStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (LinearLayout) objArr[6], (ImageView) objArr[2], (SomaTextView) objArr[5], (SomaTextView) objArr[4]);
        this.Messages_gKt = -1L;
        this.ColorUtilsCompanion.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.ToggleMessageCompanion = relativeLayout;
        relativeLayout.setTag(null);
        SomaTextView somaTextView = (SomaTextView) objArr[1];
        this.WakelockPlusApi = somaTextView;
        somaTextView.setTag(null);
        SomaTextView somaTextView2 = (SomaTextView) objArr[3];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView2;
        somaTextView2.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Messages_gKt = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Messages_gKt != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i3 % 128;
        Object obj2 = null;
        if (i3 % 2 != 0) {
            if (BR.FlutterError == i) {
                ColorUtils((InsightHeaderVO) obj);
                z = true;
            } else {
                int i4 = WakelockPlusApiCompanioncodec2 + 109;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                z = false;
            }
            int i6 = WakelockPlusApiCompanioncodec2 + 75;
            ArtificialStackFrames = i6 % 128;
            if (i6 % 2 != 0) {
                return z;
            }
            obj2.hashCode();
            throw null;
        }
        int i7 = BR.FlutterError;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsHeaderStockBinding
    public final void ColorUtils(InsightHeaderVO insightHeaderVO) {
        this.IsEnabledMessage = insightHeaderVO;
        synchronized (this) {
            this.Messages_gKt |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String image;
        String category;
        String header;
        String subtitle;
        String title;
        synchronized (this) {
            j = this.Messages_gKt;
            this.Messages_gKt = 0L;
        }
        InsightHeaderVO insightHeaderVO = this.IsEnabledMessage;
        long j2 = j & 3;
        if (j2 == 0 || insightHeaderVO == null) {
            image = null;
            category = null;
            header = null;
            subtitle = null;
            title = null;
        } else {
            image = insightHeaderVO.getImage();
            category = insightHeaderVO.getCategory();
            header = insightHeaderVO.getHeader();
            title = insightHeaderVO.getTitle();
            subtitle = insightHeaderVO.getSubtitle();
        }
        if (j2 != 0) {
            BindingAdapters.IsEnabledMessageCompanion(this.ColorUtilsCompanion, image);
            TextViewBindingAdapter.setText(this.WakelockPlusApi, header);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanionExternalSyntheticLambda0, category);
            TextViewBindingAdapter.setText(this.IsEnabledMessageCompanion, subtitle);
            TextViewBindingAdapter.setText(this.ColorUtils, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2;
        int i5 = i4 + 73;
        ArtificialStackFrames = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 51;
        ArtificialStackFrames = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
