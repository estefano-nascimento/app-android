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
import br.com.xp.dynamic.data.model.VideoContentVO;
import br.com.xp.dynamic.domain.ActionVideoControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.shared.binding.BindingAdapters;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicVideoContentBindingImpl extends ViewDynamicVideoContentBinding implements OnClickListener.Listener {
    private static int ArtificialStackFrames = 0;
    private static int ICustomTabsCallback = 0;
    private static final ViewDataBinding.IncludedLayouts ToggleMessage = null;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private static int _CREATION = 1;
    private long WakelockPlusApiCodec;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda0 = sparseIntArray;
        sparseIntArray.put(R.id.IPostMessageServiceStubProxy, 5);
        sparseIntArray.put(R.id.MediaDescriptionCompatBuilder, 6);
        int i = ArtificialStackFrames + 47;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewDynamicVideoContentBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 7, ToggleMessage, WakelockPlusApiCompanionExternalSyntheticLambda0));
    }

    private ViewDynamicVideoContentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (ImageView) objArr[1], (ImageView) objArr[5], (ImageView) objArr[2], (ConstraintLayout) objArr[0], (TextView) objArr[4], (TextView) objArr[3], (View) objArr[6]);
        this.WakelockPlusApiCodec = -1L;
        this.IsEnabledMessage.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.ToggleMessageCompanion.setTag(null);
        this.WakelockPlusApi.setTag(null);
        this.Messages_gKt.setTag(null);
        setRootTag(view);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCodec = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCodec != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r4, java.lang.Object r5) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl._CREATION
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl.ICustomTabsCallback = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.BR.WakelockPlusApiCodec
            r2 = 0
            if (r1 != r4) goto L2b
            int r4 = br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl.ICustomTabsCallback
            int r4 = r4 + 83
            int r1 = r4 % 128
            br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl._CREATION = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L22
            br.com.xp.dynamic.data.model.VideoContentVO r5 = (br.com.xp.dynamic.data.model.VideoContentVO) r5
            r3.FlutterError(r5)
            goto L3d
        L22:
            br.com.xp.dynamic.data.model.VideoContentVO r5 = (br.com.xp.dynamic.data.model.VideoContentVO) r5
            r3.FlutterError(r5)
            r2.hashCode()
            throw r2
        L2b:
            int r1 = br.com.xp.dynamic.BR.ToggleMessage
            if (r1 != r4) goto L3f
            int r4 = br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl.ICustomTabsCallback
            int r4 = r4 + 125
            int r1 = r4 % 128
            br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl._CREATION = r1
            int r4 = r4 % r0
            br.com.xp.dynamic.domain.ActionVideoControl r5 = (br.com.xp.dynamic.domain.ActionVideoControl) r5
            r3.ColorUtilsCompanion(r5)
        L3d:
            r4 = 1
            goto L40
        L3f:
            r4 = 0
        L40:
            int r5 = br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl.ICustomTabsCallback
            int r5 = r5 + 65
            int r1 = r5 % 128
            br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl._CREATION = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L4c
            return r4
        L4c:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicVideoContentBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicVideoContentBinding
    public final void FlutterError(VideoContentVO videoContentVO) {
        this.IsEnabledMessageCompanion = videoContentVO;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicVideoContentBinding
    public final void ColorUtilsCompanion(ActionVideoControl actionVideoControl) {
        this.FlutterError = actionVideoControl;
        synchronized (this) {
            this.WakelockPlusApiCodec |= 2;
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
        String thumbnail;
        synchronized (this) {
            j = this.WakelockPlusApiCodec;
            this.WakelockPlusApiCodec = 0L;
        }
        VideoContentVO videoContentVO = this.IsEnabledMessageCompanion;
        ActionVideoControl actionVideoControl = this.FlutterError;
        long j2 = 5 & j;
        if (j2 == 0 || videoContentVO == null) {
            image = null;
            subtitle = null;
            title = null;
            thumbnail = null;
        } else {
            image = videoContentVO.getImage();
            title = videoContentVO.getTitle();
            thumbnail = videoContentVO.getThumbnail();
            subtitle = videoContentVO.getSubtitle();
        }
        if (j2 != 0) {
            BindingAdapters.ColorUtilsCompanion(this.IsEnabledMessage, image);
            BindingAdapters.IsEnabledMessage(this.ColorUtilsCompanion, thumbnail);
            TextViewBindingAdapter.setText(this.WakelockPlusApi, title);
            TextViewBindingAdapter.setText(this.Messages_gKt, subtitle);
        }
        if ((j & 4) != 0) {
            this.ToggleMessageCompanion.setOnClickListener(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = _CREATION + 19;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            VideoContentVO videoContentVO = this.IsEnabledMessageCompanion;
            ActionVideoControl actionVideoControl = this.FlutterError;
            if (actionVideoControl != null) {
                actionVideoControl.onActionVideoControl(videoContentVO);
            }
            int i4 = ICustomTabsCallback + 123;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        VideoContentVO videoContentVO2 = this.IsEnabledMessageCompanion;
        ActionVideoControl actionVideoControl2 = this.FlutterError;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsCallback + 111;
        int i5 = i4 % 128;
        _CREATION = i5;
        boolean z = !(i4 % 2 != 0);
        int i6 = i5 + 115;
        ICustomTabsCallback = i6 % 128;
        if (i6 % 2 == 0) {
            return z;
        }
        throw null;
    }
}
