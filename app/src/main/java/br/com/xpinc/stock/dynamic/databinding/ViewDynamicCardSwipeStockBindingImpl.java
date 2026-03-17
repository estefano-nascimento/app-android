package br.com.xpinc.stock.dynamic.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.shared.binding.BindingAdapters;
import br.com.xpinc.stock.dynamic.BR;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.component.ActionImageViewGroup;
import br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup;
import br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock;
import br.com.xpinc.stock.dynamic.component.XPDynamicCardStock;
import br.com.xpinc.stock.dynamic.data.model.BodyVO;
import br.com.xpinc.stock.dynamic.data.model.ButtonVO;
import br.com.xpinc.stock.dynamic.data.model.CardVO;
import br.com.xpinc.stock.dynamic.data.model.FooterItemVO;
import br.com.xpinc.stock.dynamic.data.model.FooterVO;
import br.com.xpinc.stock.dynamic.data.model.HeaderDetailVO;
import br.com.xpinc.stock.dynamic.data.model.HeaderVO;
import br.com.xpinc.stock.dynamic.data.model.IconVO;
import br.com.xpinc.stock.dynamic.domain.ActionCardControl;
import br.com.xpinc.stock.dynamic.domain.ClickCardControl;
import br.com.xpinc.stock.dynamic.generated.callback.OnClickListener;
import com.daimajia.swipe.SwipeLayout;
import com.xpinc.soma.typography.SomaTextView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ViewDynamicCardSwipeStockBindingImpl extends ViewDynamicCardSwipeStockBinding implements OnClickListener.Listener {
    private static final SparseIntArray CoroutineDebuggingKt;
    private static int ICustomTabsCallbackStubProxy = 1;
    private static int ICustomTabsCallback_Parcel = 0;
    private static int ICustomTabsServiceStubProxy = 1;
    private static int ICustomTabsService_Parcel;
    private static final ViewDataBinding.IncludedLayouts _CREATION = null;
    private long ICustomTabsCallbackStub;
    private final CardView ICustomTabsService;
    private final View.OnClickListener ICustomTabsServiceDefault;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        CoroutineDebuggingKt = sparseIntArray;
        sparseIntArray.put(R.id.FlutterError, 14);
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, 15);
        int i = ICustomTabsCallbackStubProxy + 43;
        ICustomTabsCallback_Parcel = i % 128;
        if (i % 2 != 0) {
            int i2 = 73 / 0;
        }
    }

    public ViewDynamicCardSwipeStockBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 16, _CREATION, CoroutineDebuggingKt));
    }

    private ViewDynamicCardSwipeStockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (XPDynamicButtonsViewGroupStock) objArr[13], (LinearLayout) objArr[4], (Barrier) objArr[14], (ImageView) objArr[5], (PopulateItemsViewGroup) objArr[10], (ActionImageViewGroup) objArr[11], (ActionImageViewGroup) objArr[3], (SwipeLayout) objArr[0], (SomaTextView) objArr[12], (SomaTextView) objArr[6], (SomaTextView) objArr[7], (SomaTextView) objArr[8], (SomaTextView) objArr[9], (View) objArr[15], (View) objArr[2]);
        this.ICustomTabsCallbackStub = -1L;
        this.IsEnabledMessageCompanion.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.ColorUtilsCompanion.setTag(null);
        CardView cardView = (CardView) objArr[1];
        this.ICustomTabsService = cardView;
        cardView.setTag(null);
        this.Messages_gKt.setTag(null);
        this.WakelockPlusApiCompanion.setTag(null);
        this.ToggleMessage.setTag(null);
        this.WakelockPlusApiCodec.setTag(null);
        this.WakelockPlusApiCompanioncodec2.setTag(null);
        this.ArtificialStackFrames.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setTag(null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.setTag(null);
        this.ICustomTabsCallback.setTag(null);
        this._BOUNDARY.setTag(null);
        setRootTag(view);
        this.ICustomTabsServiceDefault = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.ICustomTabsCallbackStub = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.ICustomTabsCallbackStub != 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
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
            int r1 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsService_Parcel
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsServiceStubProxy = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L69
            int r1 = br.com.xpinc.stock.dynamic.BR.FlutterError
            r3 = 0
            if (r1 != r5) goto L2d
            int r5 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsService_Parcel
            int r5 = r5 + 41
            int r1 = r5 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsServiceStubProxy = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L27
            br.com.xpinc.stock.dynamic.data.model.CardVO r6 = (br.com.xpinc.stock.dynamic.data.model.CardVO) r6
            r4.IsEnabledMessageCompanion(r6)
            r5 = 3
            int r5 = r5 / r3
            goto L52
        L27:
            br.com.xpinc.stock.dynamic.data.model.CardVO r6 = (br.com.xpinc.stock.dynamic.data.model.CardVO) r6
            r4.IsEnabledMessageCompanion(r6)
            goto L52
        L2d:
            int r1 = br.com.xpinc.stock.dynamic.BR.ColorUtils
            if (r1 != r5) goto L37
            br.com.xpinc.stock.dynamic.domain.ClickCardControl r6 = (br.com.xpinc.stock.dynamic.domain.ClickCardControl) r6
            r4.IsEnabledMessage(r6)
            goto L52
        L37:
            int r1 = br.com.xpinc.stock.dynamic.BR.ColorUtilsCompanion
            if (r1 != r5) goto L5c
            int r5 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsServiceStubProxy
            int r5 = r5 + 89
            int r1 = r5 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsService_Parcel = r1
            int r5 = r5 % r0
            br.com.xpinc.stock.dynamic.domain.ActionCardControl r6 = (br.com.xpinc.stock.dynamic.domain.ActionCardControl) r6
            r4.IsEnabledMessage(r6)
            int r5 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsServiceStubProxy
            int r5 = r5 + 13
            int r6 = r5 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsService_Parcel = r6
            int r5 = r5 % r0
        L52:
            int r5 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsServiceStubProxy
            int r5 = r5 + 77
            int r6 = r5 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsService_Parcel = r6
            int r5 = r5 % r0
            r3 = 1
        L5c:
            int r5 = br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsServiceStubProxy
            int r5 = r5 + 89
            int r6 = r5 % 128
            br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.ICustomTabsService_Parcel = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L68
            return r3
        L68:
            throw r2
        L69:
            int r5 = br.com.xpinc.stock.dynamic.BR.FlutterError
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBinding
    public final void IsEnabledMessageCompanion(CardVO cardVO) {
        this.ToggleMessageCompanion = cardVO;
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 1;
        }
        notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBinding
    public final void IsEnabledMessage(ClickCardControl clickCardControl) {
        this.WakelockPlusApi = clickCardControl;
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 2;
        }
        notifyPropertyChanged(BR.ColorUtils);
        super.requestRebind();
    }

    @Override // br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBinding
    public final void IsEnabledMessage(ActionCardControl actionCardControl) {
        this.FlutterError = actionCardControl;
        synchronized (this) {
            this.ICustomTabsCallbackStub |= 4;
        }
        notifyPropertyChanged(BR.ColorUtilsCompanion);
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
            j = this.ICustomTabsCallbackStub;
            this.ICustomTabsCallbackStub = 0L;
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
            XPDynamicButtonsViewGroupStock.setButtons(this.IsEnabledMessageCompanion, buttons, actionCardControl, null, cardVO);
            XPDynamicCardStock.setActions(this.WakelockPlusApiCodec, actionCardControl, cardVO);
        }
        if ((j & 9) != 0) {
            String str4 = str;
            XPDynamicCardStock.ColorUtilsCompanion(this.IsEnabledMessage, str4);
            BindingAdapters.FlutterError(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -74378619, new Object[]{this.ColorUtilsCompanion, str4}, 74378619, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
            PopulateItemsViewGroup.setItems(this.Messages_gKt, items);
            ActionImageViewGroup.setImages(this.WakelockPlusApiCompanion, list);
            ActionImageViewGroup.setImages(this.ToggleMessage, list2);
            XPDynamicCardStock.setTextViewFooter(this.WakelockPlusApiCompanioncodec2, str3);
            XPDynamicCardStock.setTextViewHeader(this.ArtificialStackFrames, str2);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanionExternalSyntheticLambda1, name);
            TextViewBindingAdapter.setText(this.WakelockPlusApiCompanionExternalSyntheticLambda0, title);
            TextViewBindingAdapter.setText(this.ICustomTabsCallback, value);
            BindingAdapters.ColorUtils(this._BOUNDARY, color);
        }
        if ((j & 8) != 0) {
            this.ICustomTabsService.setOnClickListener(this.ICustomTabsServiceDefault);
        }
    }

    @Override // br.com.xpinc.stock.dynamic.generated.callback.OnClickListener.Listener
    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceStubProxy + 5;
        ICustomTabsService_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            ClickCardControl clickCardControl = this.WakelockPlusApi;
            CardVO cardVO = this.ToggleMessageCompanion;
            int i4 = ICustomTabsService_Parcel + 53;
            ICustomTabsServiceStubProxy = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        ClickCardControl clickCardControl2 = this.WakelockPlusApi;
        CardVO cardVO2 = this.ToggleMessageCompanion;
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsService_Parcel + 125;
        ICustomTabsServiceStubProxy = i4 % 128;
        return i4 % 2 == 0;
    }
}
