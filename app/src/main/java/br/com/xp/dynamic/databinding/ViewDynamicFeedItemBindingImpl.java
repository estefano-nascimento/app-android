package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.FeedItemVO;
import br.com.xp.dynamic.domain.ActionFeedControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicFeedItemBindingImpl extends ViewDynamicFeedItemBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 1;
    private static int ICustomTabsCallback = 1;
    private static final SparseIntArray Messages_gKt;
    private static final ViewDataBinding.IncludedLayouts ToggleMessageCompanion = null;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int WakelockPlusApiCompanioncodec2;
    private final View.OnClickListener WakelockPlusApiCodec;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Messages_gKt = sparseIntArray;
        sparseIntArray.put(R.id.IPostMessageServiceDefault, 4);
        sparseIntArray.put(R.id.MediaDescriptionCompatBuilder, 5);
        int i = WakelockPlusApiCompanioncodec2 + 63;
        ArtificialStackFrames = i % 128;
        if (i % 2 == 0) {
            int i2 = 46 / 0;
        }
    }

    public ViewDynamicFeedItemBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, ToggleMessageCompanion, Messages_gKt));
    }

    private ViewDynamicFeedItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[4], (ImageView) objArr[1], (ConstraintLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[2], (View) objArr[5]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        this.FlutterError.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCodec = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.WakelockPlusApiCodec == i) {
                IsEnabledMessageCompanion((FeedItemVO) obj);
            } else {
                if (BR.ToggleMessage != i) {
                    return false;
                }
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
                ICustomTabsCallback = i4 % 128;
                int i5 = i4 % 2;
                ColorUtils((ActionFeedControl) obj);
            }
            int i6 = ICustomTabsCallback + 83;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        int i8 = BR.WakelockPlusApiCodec;
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicFeedItemBinding
    public final void IsEnabledMessageCompanion(FeedItemVO feedItemVO) {
        this.ColorUtils = feedItemVO;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicFeedItemBinding
    public final void ColorUtils(ActionFeedControl actionFeedControl) {
        this.ColorUtilsCompanion = actionFeedControl;
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 |= 2;
        }
        notifyPropertyChanged(BR.ToggleMessage);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        String image;
        String subtitle;
        String title;
        synchronized (this) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
        FeedItemVO feedItemVO = this.ColorUtils;
        ActionFeedControl actionFeedControl = this.ColorUtilsCompanion;
        long j2 = 5 & j;
        if (j2 == 0 || feedItemVO == null) {
            image = null;
            subtitle = null;
            title = null;
        } else {
            image = feedItemVO.getImage();
            title = feedItemVO.getTitle();
            subtitle = feedItemVO.getSubtitle();
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(this.IsEnabledMessageCompanion, image);
            TextViewBindingAdapter.setText(this.WakelockPlusApi, title);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanion, subtitle);
        }
        if ((j & 4) != 0) {
            this.FlutterError.setOnClickListener(this.WakelockPlusApiCodec);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        FeedItemVO feedItemVO = this.ColorUtils;
        ActionFeedControl actionFeedControl = this.ColorUtilsCompanion;
        if (actionFeedControl != null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            actionFeedControl.onActionFeedControl(feedItemVO);
            int i7 = ICustomTabsCallback + 27;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallback + 25;
        int i5 = i4 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 99;
        ICustomTabsCallback = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
