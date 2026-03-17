package br.com.xpinc.mobile.soma.cells.somaXpValidationList;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.mobile.soma.cells.R;
import br.com.xpinc.mobile.soma.cells.somaXpValidationList.model.SomaXpValidationModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R*\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R*\u0010!\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R*\u0010$\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/SomaXpValidationListView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lbr/com/xpinc/mobile/soma/cells/somaXpValidationList/model/SomaXpValidationModel;", FirebaseAnalytics.Param.ITEMS, "", "setItems", "(Ljava/util/List;)V", "value", "validColor", "I", "getValidColor", "()I", "setValidColor", "(I)V", "invalidColor", "getInvalidColor", "setInvalidColor", "alertColor", "getAlertColor", "setAlertColor", "validResource", "getValidResource", "setValidResource", "invalidResource", "getInvalidResource", "setInvalidResource", "alertResource", "getAlertResource", "setAlertResource"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpValidationListView extends RecyclerView {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private int alertColor;
    private int alertResource;
    private int invalidColor;
    private int invalidResource;
    private int validColor;
    private int validResource;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpValidationListView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            i = 0;
        }
        if ((i3 & 8) != 0) {
            int i8 = 2 % 2;
            i2 = 0;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpValidationListView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        setLayoutManager(new LinearLayoutManager(context));
        setAdapter(new SomaXpValidationListAdapter(null, 1, null));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BackEventCompat, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setValidColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ComponentActivity, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.Messages_gKt)));
        setInvalidColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.Api26Impl, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.FlutterError)));
        setAlertColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.BackEventCompatCompanion, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.WakelockPlusApiCompanion)));
        setValidResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0, R.drawable.IsEnabledMessage));
        setInvalidResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.Cancellable, R.drawable.IsEnabledMessageCompanion));
        setAlertResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.Api34Impl, R.drawable.ColorUtilsCompanion));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.BackEventCompatSwipeEdge);
        if (drawable == null) {
            drawable = ContextCompat.getDrawable(context, R.drawable.WakelockPlusApi);
            int i3 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        setBackground(drawable);
        setHasFixedSize(true);
        typedArrayObtainStyledAttributes.recycle();
        int i6 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setValidColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.validColor = i;
        RecyclerView.Adapter adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        SomaXpValidationListAdapter.ColorUtilsCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), new Object[]{(SomaXpValidationListAdapter) adapter, Integer.valueOf(i)}, ItemRadioBinding.IsEnabledMessage(), -721288826, 721288827, ItemRadioBinding.IsEnabledMessage());
        int i5 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
    }

    public final void setInvalidColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.invalidColor = i;
        RecyclerView.Adapter adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((SomaXpValidationListAdapter) adapter).FlutterError(i);
        int i5 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAlertColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.alertColor = i;
        RecyclerView.Adapter adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        SomaXpValidationListAdapter.ColorUtilsCompanion(ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), new Object[]{(SomaXpValidationListAdapter) adapter, Integer.valueOf(i)}, ItemRadioBinding.IsEnabledMessage(), -1257553763, 1257553765, ItemRadioBinding.IsEnabledMessage());
        int i5 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setValidResource(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.validResource = i;
        RecyclerView.Adapter adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((SomaXpValidationListAdapter) adapter).ToggleMessage(i);
        int i5 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setInvalidResource(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.invalidResource = i;
            RecyclerView.Adapter adapter = getAdapter();
            Intrinsics.checkNotNull(adapter, "");
            ((SomaXpValidationListAdapter) adapter).IsEnabledMessageCompanion(i);
            throw null;
        }
        this.invalidResource = i;
        RecyclerView.Adapter adapter2 = getAdapter();
        Intrinsics.checkNotNull(adapter2, "");
        ((SomaXpValidationListAdapter) adapter2).IsEnabledMessageCompanion(i);
        int i4 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setAlertResource(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.alertResource = i;
        RecyclerView.Adapter adapter = getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((SomaXpValidationListAdapter) adapter).IsEnabledMessage(i);
        int i5 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setItems(List<SomaXpValidationModel> items) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(items, "");
        RecyclerView.Adapter adapter = getAdapter();
        SomaXpValidationListAdapter somaXpValidationListAdapter = null;
        if (adapter instanceof SomaXpValidationListAdapter) {
            int i2 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            somaXpValidationListAdapter = (SomaXpValidationListAdapter) adapter;
        } else {
            int i3 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if (somaXpValidationListAdapter != null) {
            somaXpValidationListAdapter.IsEnabledMessageCompanion(items);
        }
        int i5 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 17 / 0;
        }
    }

    public final int getValidResource() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.validResource;
        int i6 = i3 + 11;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getValidColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.validColor;
        int i6 = i3 + 75;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getInvalidResource() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.invalidResource;
        int i6 = i2 + 73;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getInvalidColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.invalidColor;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getAlertResource() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.alertResource;
            int i5 = 91 / 0;
        } else {
            i = this.alertResource;
        }
        int i6 = i3 + 111;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getAlertColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.alertColor;
        int i6 = i3 + 21;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpValidationListView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpValidationListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpValidationListView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
