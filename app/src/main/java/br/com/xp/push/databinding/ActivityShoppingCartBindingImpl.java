package br.com.xp.push.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.BR;
import br.com.xp.push.R;
import br.com.xp.push.generated.callback.OnClickListener;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel;
import br.com.xp.xpviewcomponents.databinding.ToolbarWhiteBinding;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import com.google.firebase.firestore.local.SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityShoppingCartBindingImpl extends ActivityShoppingCartBinding implements OnClickListener.Listener {
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsService = 1;
    private static int ICustomTabsServiceDefault;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
    private static final SparseIntArray WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY;
    private final View.OnClickListener CoroutineDebuggingKt;
    private final View.OnClickListener ICustomTabsCallback;
    private final View.OnClickListener ICustomTabsCallbackDefault;
    private final View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long _CREATION;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = ~i3;
        int i10 = (~(i7 | i8 | i9)) | (~(i | i2));
        int i11 = ~(i3 | i2);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i2);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i + i2 + i4 + (1349231875 * i5) + (1735201104 * i6);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i) + 1558183936 + (237349861 * i2) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i4) + ((-1337982976) * i5) + (469762048 * i6) + (1272971264 * i16);
        int i18 = ((i * 236314795) - 374860141) + (i2 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i4 * 236313959) + (i5 * (-66979019)) + (i6 * (-1872492752)) + (i16 * (-417333248));
        return i17 + ((i18 * i18) * 639631360) != 1 ? ColorUtils(objArr) : IsEnabledMessage(objArr);
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanioncodec2 = sparseIntArray;
        sparseIntArray.put(R.id.RemoteActionCompatParcelizer, 8);
        sparseIntArray.put(R.id._CREATION, 9);
        sparseIntArray.put(R.id.ICustomTabsServiceDefault, 10);
        int i = _BOUNDARY + 47;
        ICustomTabsService = i % 128;
        int i2 = i % 2;
    }

    public ActivityShoppingCartBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 11, WakelockPlusApiCompanionExternalSyntheticLambda0, WakelockPlusApiCompanioncodec2));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ActivityShoppingCartBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        ToolbarWhiteBinding toolbarWhiteBinding;
        SomaButton somaButton = (SomaButton) objArr[2];
        SomaButton somaButton2 = (SomaButton) objArr[4];
        SomaButton somaButton3 = (SomaButton) objArr[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        SomaButton somaButton4 = (SomaButton) objArr[7];
        FrameLayout frameLayout = (FrameLayout) objArr[9];
        ImageView imageView = (ImageView) objArr[10];
        TextView textView = (TextView) objArr[6];
        TextView textView2 = (TextView) objArr[5];
        Object obj = objArr[8];
        if (obj != null) {
            int i = ICustomTabsServiceDefault + 37;
            ICustomTabsCallback_Parcel = i % 128;
            int i2 = i % 2;
            ToolbarWhiteBinding toolbarWhiteBindingFlutterError = ToolbarWhiteBinding.FlutterError((View) obj);
            int i3 = ICustomTabsCallback_Parcel + 25;
            ICustomTabsServiceDefault = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            toolbarWhiteBinding = toolbarWhiteBindingFlutterError;
        } else {
            toolbarWhiteBinding = null;
        }
        super(dataBindingComponent, view, somaButton, somaButton2, somaButton3, constraintLayout, somaButton4, frameLayout, imageView, textView, textView2, toolbarWhiteBinding, (ViewFlipper) objArr[0]);
        this._CREATION = -1L;
        this.ColorUtilsCompanion.setTag(null);
        this.IsEnabledMessageCompanion.setTag(null);
        this.ColorUtils.setTag(null);
        this.FlutterError.setTag(null);
        this.IsEnabledMessage.setTag(null);
        this.Messages_gKt.setTag(null);
        this.ToggleMessage.setTag(null);
        this.ArtificialStackFrames.setTag(null);
        setRootTag(view);
        this.ICustomTabsCallback = new OnClickListener(this, 4);
        this.ICustomTabsCallbackDefault = new OnClickListener(this, 2);
        this.CoroutineDebuggingKt = new OnClickListener(this, 3);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new OnClickListener(this, 1);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this._CREATION = 512L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this._CREATION != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        boolean z;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 119;
        ICustomTabsServiceDefault = i3 % 128;
        if (i3 % 2 == 0) {
            if (BR.FlutterError == i) {
                FlutterError((ShoppingCartViewModel) obj);
                z = true;
            } else {
                int i4 = ICustomTabsServiceDefault + 5;
                ICustomTabsCallback_Parcel = i4 % 128;
                int i5 = i4 % 2;
                z = false;
            }
            int i6 = ICustomTabsServiceDefault + 77;
            ICustomTabsCallback_Parcel = i6 % 128;
            int i7 = i6 % 2;
            return z;
        }
        int i8 = BR.FlutterError;
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ActivityShoppingCartBindingImpl activityShoppingCartBindingImpl = (ActivityShoppingCartBindingImpl) objArr[0];
        activityShoppingCartBindingImpl.ToggleMessageCompanion = (ShoppingCartViewModel) objArr[1];
        synchronized (activityShoppingCartBindingImpl) {
            activityShoppingCartBindingImpl._CREATION |= 256;
        }
        activityShoppingCartBindingImpl.notifyPropertyChanged(BR.FlutterError);
        super.requestRebind();
        return null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ICustomTabsServiceDefault + 105;
        int i5 = i4 % 128;
        ICustomTabsCallback_Parcel = i5;
        if (i4 % 2 == 0) {
            throw null;
        }
        switch (i) {
            case 0:
                return ((Boolean) IsEnabledMessageCompanion(new Object[]{this, Integer.valueOf(i2)}, -1728827855, 1728827856, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage())).booleanValue();
            case 1:
                return FlutterError(i2);
            case 2:
                return IsEnabledMessage(i2);
            case 3:
                return WakelockPlusApiCompanion(i2);
            case 4:
                return ColorUtilsCompanion(i2);
            case 5:
                return Messages_gKt(i2);
            case 6:
                return ColorUtils(i2);
            case 7:
                return ToggleMessage(i2);
            default:
                int i6 = i5 + 49;
                ICustomTabsServiceDefault = i6 % 128;
                if (i6 % 2 == 0) {
                    return false;
                }
                throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ActivityShoppingCartBindingImpl activityShoppingCartBindingImpl = (ActivityShoppingCartBindingImpl) objArr[0];
        if (((Number) objArr[1]).intValue() != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (activityShoppingCartBindingImpl) {
            activityShoppingCartBindingImpl._CREATION |= 1;
        }
        return true;
    }

    private boolean FlutterError(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 2;
        }
        return true;
    }

    private boolean IsEnabledMessage(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 4;
        }
        return true;
    }

    private boolean WakelockPlusApiCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 8;
        }
        return true;
    }

    private boolean ColorUtilsCompanion(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 16;
        }
        return true;
    }

    private boolean Messages_gKt(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 32;
        }
        return true;
    }

    private boolean ColorUtils(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 64;
        }
        return true;
    }

    private boolean ToggleMessage(int i) {
        if (i != BR.ColorUtilsCompanion) {
            return false;
        }
        synchronized (this) {
            this._CREATION |= 128;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015d  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void executeBindings() {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.ActivityShoppingCartBindingImpl.executeBindings():void");
    }

    @Override // br.com.xp.push.generated.callback.OnClickListener.Listener
    public final void IsEnabledMessageCompanion(int i) {
        ShoppingCartViewModel shoppingCartViewModel;
        int i2 = 2 % 2;
        int i3 = ICustomTabsCallback_Parcel + 29;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        if (i == 1) {
            ShoppingCartViewModel shoppingCartViewModel2 = this.ToggleMessageCompanion;
            if (shoppingCartViewModel2 != null) {
                ShoppingCartViewModel.ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -339153419, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{shoppingCartViewModel2}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 339153421);
                return;
            }
            return;
        }
        if (i == 2) {
            ShoppingCartViewModel shoppingCartViewModel3 = this.ToggleMessageCompanion;
            if (shoppingCartViewModel3 != null) {
                ShoppingCartViewModel.ColorUtilsCompanion(DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1498333290, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), new Object[]{shoppingCartViewModel3}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1498333294);
                return;
            }
            return;
        }
        if (i != 3) {
            if (i != 4 || (shoppingCartViewModel = this.ToggleMessageCompanion) == null) {
                return;
            }
            shoppingCartViewModel.WakelockPlusApiCompanioncodec2();
            return;
        }
        ShoppingCartViewModel shoppingCartViewModel4 = this.ToggleMessageCompanion;
        if (shoppingCartViewModel4 != null) {
            int i5 = ICustomTabsCallback_Parcel + 97;
            ICustomTabsServiceDefault = i5 % 128;
            int i6 = i5 % 2;
            shoppingCartViewModel4.ColorUtils();
        }
    }

    @Override // br.com.xp.push.databinding.ActivityShoppingCartBinding
    public final void FlutterError(ShoppingCartViewModel shoppingCartViewModel) {
        IsEnabledMessageCompanion(new Object[]{this, shoppingCartViewModel}, 1469573512, -1469573512, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage());
    }

    private boolean WakelockPlusApi(int i) {
        return ((Boolean) IsEnabledMessageCompanion(new Object[]{this, Integer.valueOf(i)}, -1728827855, 1728827856, SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage(), SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0.IsEnabledMessage())).booleanValue();
    }
}
