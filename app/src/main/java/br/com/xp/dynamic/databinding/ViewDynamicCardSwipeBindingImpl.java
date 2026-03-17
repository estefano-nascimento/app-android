package br.com.xp.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.dynamic.BR;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.ActionImageViewGroup;
import br.com.xp.dynamic.component.PopulateItemsViewGroup;
import br.com.xp.dynamic.component.XPDynamicButtonsViewGroup;
import br.com.xp.dynamic.component.XPDynamicCard;
import br.com.xp.dynamic.data.model.BodyVO;
import br.com.xp.dynamic.data.model.ButtonVO;
import br.com.xp.dynamic.data.model.CardVO;
import br.com.xp.dynamic.data.model.FooterItemVO;
import br.com.xp.dynamic.data.model.FooterVO;
import br.com.xp.dynamic.data.model.HeaderDetailVO;
import br.com.xp.dynamic.data.model.HeaderVO;
import br.com.xp.dynamic.data.model.IconVO;
import br.com.xp.dynamic.domain.ActionCardControl;
import br.com.xp.dynamic.domain.ClickCardControl;
import br.com.xp.dynamic.generated.callback.OnClickListener;
import br.com.xp.shared.binding.BindingAdapters;
import com.daimajia.swipe.SwipeLayout;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewDynamicCardSwipeBindingImpl extends ViewDynamicCardSwipeBinding implements OnClickListener.Listener {
    private static final SparseIntArray CoroutineDebuggingKt;
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceStub = 1;
    private static int IEngagementSignalsCallback;
    private static final ViewDataBinding.IncludedLayouts _CREATION = null;
    private long ICustomTabsCallbackStubProxy;
    private final View.OnClickListener ICustomTabsService;
    private final CardView ICustomTabsServiceDefault;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        CoroutineDebuggingKt = sparseIntArray;
        sparseIntArray.put(R.id.ICustomTabsServiceStubProxy, 14);
        sparseIntArray.put(R.id.MediaDescriptionCompatBuilder, 15);
        int i = ICustomTabsCallback_Parcel + 51;
        ICustomTabsCallbackStub = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ViewDynamicCardSwipeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 16, _CREATION, CoroutineDebuggingKt));
    }

    private ViewDynamicCardSwipeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPDynamicButtonsViewGroup) objArr[13], (LinearLayout) objArr[4], (Barrier) objArr[14], (ImageView) objArr[5], (PopulateItemsViewGroup) objArr[10], (ActionImageViewGroup) objArr[11], (ActionImageViewGroup) objArr[3], (SwipeLayout) objArr[0], (TextView) objArr[12], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[9], (View) objArr[15], (View) objArr[2]);
        this.ICustomTabsCallbackStubProxy = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessage.setTag(null);
        CardView cardView = (CardView) objArr[1];
        this.ICustomTabsServiceDefault = cardView;
        cardView.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        this.ToggleMessage.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        this.ArtificialStackFrames.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        this._BOUNDARY.setTag(null);
        this.ICustomTabsCallback.setTag(null);
        setRootTag(view);
        this.ICustomTabsService = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackStubProxy = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackStubProxy != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.IEngagementSignalsCallback
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.ICustomTabsServiceStub = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            int r1 = br.com.xp.dynamic.BR.WakelockPlusApiCodec
            r3 = 56
            int r3 = r3 / r2
            if (r1 != r5) goto L36
            goto L1b
        L17:
            int r1 = br.com.xp.dynamic.BR.WakelockPlusApiCodec
            if (r1 != r5) goto L36
        L1b:
            int r5 = br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.IEngagementSignalsCallback
            int r5 = r5 + 21
            int r1 = r5 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.ICustomTabsServiceStub = r1
            int r5 = r5 % r0
            if (r5 == 0) goto L2c
            br.com.xp.dynamic.data.model.CardVO r6 = (br.com.xp.dynamic.data.model.CardVO) r6
            r4.FlutterError(r6)
            goto L56
        L2c:
            br.com.xp.dynamic.data.model.CardVO r6 = (br.com.xp.dynamic.data.model.CardVO) r6
            r4.FlutterError(r6)
            r5 = 0
            r5.hashCode()
            throw r5
        L36:
            int r1 = br.com.xp.dynamic.BR.WakelockPlusApiCompanion
            if (r1 != r5) goto L4d
            br.com.xp.dynamic.domain.ClickCardControl r6 = (br.com.xp.dynamic.domain.ClickCardControl) r6
            r4.IsEnabledMessage(r6)
            int r5 = br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.ICustomTabsServiceStub
            int r5 = r5 + 117
            int r6 = r5 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.IEngagementSignalsCallback = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L56
            r5 = 4
            int r5 = r5 % r5
            goto L56
        L4d:
            int r1 = br.com.xp.dynamic.BR.FlutterError
            if (r1 != r5) goto L57
            br.com.xp.dynamic.domain.ActionCardControl r6 = (br.com.xp.dynamic.domain.ActionCardControl) r6
            r4.FlutterError(r6)
        L56:
            r2 = 1
        L57:
            int r5 = br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.ICustomTabsServiceStub
            int r5 = r5 + 125
            int r6 = r5 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.IEngagementSignalsCallback = r6
            int r5 = r5 % r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBinding
    public final void FlutterError(CardVO cardVO) {
        this.ToggleMessageCompanion = cardVO;
        synchronized (this) {
            this.ICustomTabsCallbackStubProxy |= 1;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCodec);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBinding
    public final void IsEnabledMessage(ClickCardControl clickCardControl) {
        this.WakelockPlusApi = clickCardControl;
        synchronized (this) {
            this.ICustomTabsCallbackStubProxy |= 2;
        }
        notifyPropertyChanged(BR.WakelockPlusApiCompanion);
        super.requestRebind();
    }

    @Override // br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBinding
    public final void FlutterError(ActionCardControl actionCardControl) {
        this.FlutterError = actionCardControl;
        synchronized (this) {
            this.ICustomTabsCallbackStubProxy |= 4;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        long j;
        List<ButtonVO> buttons;
        List<IconVO> list;
        List<FooterItemVO> items;
        String name;
        String color;
        String title;
        String value;
        String str;
        List<IconVO> list2;
        String str2;
        String str3;
        String favoriteIcon;
        List<IconVO> icons;
        String text;
        List<IconVO> icons2;
        String text2;
        BodyVO body;
        HeaderVO header;
        HeaderDetailVO detail;
        synchronized (this) {
            j = this.ICustomTabsCallbackStubProxy;
            this.ICustomTabsCallbackStubProxy = 0L;
        }
        CardVO cardVO = this.ToggleMessageCompanion;
        ClickCardControl clickCardControl = this.WakelockPlusApi;
        ActionCardControl actionCardControl = this.FlutterError;
        long j2 = 13 & j;
        if (j2 != 0) {
            long j3 = j & 9;
            if (j3 != 0) {
                if (cardVO != null) {
                    body = cardVO.getBody();
                    header = cardVO.getHeader();
                } else {
                    body = null;
                    header = null;
                }
                if (body != null) {
                    title = body.getTitle();
                    value = body.getValue();
                    name = body.getName();
                } else {
                    name = null;
                    title = null;
                    value = null;
                }
                if (header != null) {
                    favoriteIcon = header.getFavoriteIcon();
                    icons = header.getIcons();
                    detail = header.getDetail();
                } else {
                    detail = null;
                    favoriteIcon = null;
                    icons = null;
                }
                if (detail != null) {
                    text = detail.getText();
                    color = detail.getColor();
                } else {
                    color = null;
                    text = null;
                }
            } else {
                name = null;
                color = null;
                title = null;
                value = null;
                favoriteIcon = null;
                icons = null;
                text = null;
            }
            FooterVO footer = cardVO != null ? cardVO.getFooter() : null;
            if (j3 == 0 || footer == null) {
                items = null;
                icons2 = null;
                text2 = null;
            } else {
                items = footer.getItems();
                icons2 = footer.getIcons();
                text2 = footer.getText();
            }
            str = favoriteIcon;
            list2 = icons;
            str2 = text;
            buttons = footer != null ? footer.getButtons() : null;
            list = icons2;
            str3 = text2;
        } else {
            buttons = null;
            list = null;
            items = null;
            name = null;
            color = null;
            title = null;
            value = null;
            str = null;
            list2 = null;
            str2 = null;
            str3 = null;
        }
        if (j2 != 0) {
            XPDynamicButtonsViewGroup.setButtons(this.IsEnabledMessageCompanion, buttons, actionCardControl, null, cardVO);
            XPDynamicCard.setActions(this.WakelockPlusApiCompanionExternalSyntheticLambda1, actionCardControl, cardVO);
        }
        if ((j & 9) != 0) {
            String str4 = str;
            XPDynamicCard.showFavoriteContent(this.ColorUtilsCompanion, str4);
            BindingAdapters.IsEnabledMessageCompanion(this.IsEnabledMessage, str4);
            PopulateItemsViewGroup.setItems(this.WakelockPlusApiCompanion, items);
            ActionImageViewGroup.setImages(this.ToggleMessage, list);
            ActionImageViewGroup.setImages(this.Messages_gKt, list2);
            XPDynamicCard.setTextViewFooter(this.WakelockPlusApiCompanioncodec2, str3);
            XPDynamicCard.setTextViewHeader(this.WakelockPlusApiCompanionExternalSyntheticLambda0, str2);
            TextViewBindingAdapter.setText(this.ArtificialStackFrames, name);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCodec, title);
            TextViewBindingAdapter.setText(this._BOUNDARY, value);
            XPDynamicCard.setTintRiskIndicator(this.ICustomTabsCallback, color);
        }
        if ((j & 8) != 0) {
            this.ICustomTabsServiceDefault.setOnClickListener(this.ICustomTabsService);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r0 r1
      0x001f: PHI (r0v5 br.com.xp.dynamic.domain.ClickCardControl) = (r0v4 br.com.xp.dynamic.domain.ClickCardControl), (r0v9 br.com.xp.dynamic.domain.ClickCardControl) binds: [B:8:0x001d, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r1v2 br.com.xp.dynamic.data.model.CardVO) = (r1v1 br.com.xp.dynamic.data.model.CardVO), (r1v4 br.com.xp.dynamic.data.model.CardVO) binds: [B:8:0x001d, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.dynamic.generated.callback.OnClickListener.Listener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(int r4) {
        /*
            r3 = this;
            r4 = 2
            int r0 = r4 % r4
            int r0 = br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.ICustomTabsServiceStub
            int r0 = r0 + 53
            int r1 = r0 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.IEngagementSignalsCallback = r1
            int r0 = r0 % r4
            if (r0 == 0) goto L19
            br.com.xp.dynamic.domain.ClickCardControl r0 = r3.WakelockPlusApi
            br.com.xp.dynamic.data.model.CardVO r1 = r3.ToggleMessageCompanion
            r2 = 51
            int r2 = r2 / 0
            if (r0 == 0) goto L22
            goto L1f
        L19:
            br.com.xp.dynamic.domain.ClickCardControl r0 = r3.WakelockPlusApi
            br.com.xp.dynamic.data.model.CardVO r1 = r3.ToggleMessageCompanion
            if (r0 == 0) goto L22
        L1f:
            r0.onCardClicked(r1)
        L22:
            int r0 = br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.IEngagementSignalsCallback
            int r0 = r0 + 77
            int r1 = r0 % 128
            br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.ICustomTabsServiceStub = r1
            int r0 = r0 % r4
            if (r0 == 0) goto L2e
            return
        L2e:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBindingImpl.FlutterError(int):void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsServiceStub + 49;
        int i5 = i4 % 128;
        IEngagementSignalsCallback = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 81;
        ICustomTabsServiceStub = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }
}
