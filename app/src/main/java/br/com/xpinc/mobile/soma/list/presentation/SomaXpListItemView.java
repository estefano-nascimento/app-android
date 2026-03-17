package br.com.xpinc.mobile.soma.list.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.statecomponent.StateComponent;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.mobile.soma.list.data.ItemType;
import br.com.xpinc.mobile.soma.list.data.SomaXpListItemVO;
import br.com.xpinc.mobile.soma.list.data.TimelineItemCardType;
import br.com.xpinc.mobile.soma.list.data.TitleSubtitleVO;
import br.com.xpinc.mobile.soma.list.util.transform.CircleTransform;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterEmptyBinding;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0017J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0017J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u001bJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u0010\u0010\u001dJ\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0017R\u0016\u0010\u0013\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0016\u0010\u001a\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u0018\u0010\u0015\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\"\u0010'\u001a\u00020&8\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010/\u001a\u00020-2\u0006\u0010.\u001a\u00020-8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/presentation/SomaXpListItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;", "p0", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;)V", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Empty;", "FlutterError", "(Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Empty;)V", "ColorUtilsCompanion", "Messages_gKt", "()V", "WakelockPlusApi", "IsEnabledMessageCompanion", "IsEnabledMessage", "(I)V", "", "(Ljava/lang/String;)V", "ToggleMessage", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterItemBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterItemBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterEmptyBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterEmptyBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterItemSkeletonBinding;", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ListAdapterItemSkeletonBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "value", "currentState", "Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "getCurrentState", "()Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;", "setCurrentState", "(Lbr/com/xpinc/mobile/soma/base/statecomponent/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpListItemView extends ConstraintLayout implements StateComponent {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private ListAdapterEmptyBinding ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SomaXpListItemVO.Item FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ListAdapterItemBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ListAdapterItemSkeletonBinding ColorUtilsCompanion;
    private StateComponent.State currentState;
    private View currentView;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i3) | i8)) | i9;
        int i11 = i6 | i5;
        int i12 = (~(i3 | i8)) | i9;
        int i13 = i6 + i5 + i4 + (1258674323 * i2) + ((-126594725) * i);
        int i14 = i13 * i13;
        int i15 = ((-1449289074) * i6) + 1954676736 + ((-212912869) * i5) + (i10 * (-1236376205)) + (i11 * (-1236376205)) + ((-1236376205) * i12) + (1609302016 * i4) + (881065984 * i2) + ((-991690752) * i) + ((-541982720) * i14);
        int i16 = ((i6 * (-1656160718)) - 817430035) + (i5 * (-1656161339)) + (i10 * 621) + (i11 * 621) + (i12 * 621) + (i4 * (-1656160097)) + (i2 * (-2121497779)) + (i * 1378977669) + (i14 * (-275906560));
        int i17 = i15 + (i16 * i16 * (-372375552));
        if (i17 != 1) {
            return i17 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
        }
        final SomaXpListItemView somaXpListItemView = (SomaXpListItemView) objArr[0];
        String str = (String) objArr[1];
        int i18 = 2 % 2;
        int i19 = IsEnabledMessageCompanion + 39;
        WakelockPlusApiCompanion = i19 % 128;
        if (i19 % 2 != 0 ? (true ^ StringsKt.isBlank(str)) : (true ^ StringsKt.isBlank(str))) {
            ImageView imageView = somaXpListItemView.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ExtentionsKt.ColorUtils(imageView, str, new CircleTransform(), new Function1() { // from class: br.com.xpinc.mobile.soma.list.presentation.SomaXpListItemView$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i20 = 2 % 2;
                    int i21 = IsEnabledMessage + 29;
                    IsEnabledMessageCompanion = i21 % 128;
                    int i22 = i21 % 2;
                    Unit unitColorUtils = SomaXpListItemView.ColorUtils(this.ColorUtils, ((Boolean) obj).booleanValue());
                    int i23 = IsEnabledMessageCompanion + 5;
                    IsEnabledMessage = i23 % 128;
                    if (i23 % 2 == 0) {
                        int i24 = 93 / 0;
                    }
                    return unitColorUtils;
                }
            });
            int i20 = WakelockPlusApiCompanion + 15;
            IsEnabledMessageCompanion = i20 % 128;
            int i21 = i20 % 2;
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpListItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 111;
            WakelockPlusApiCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 33;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpListItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ListAdapterItemBinding listAdapterItemBindingIsEnabledMessageCompanion = ListAdapterItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(listAdapterItemBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessage = listAdapterItemBindingIsEnabledMessageCompanion;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = listAdapterItemBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessageCompanion, "");
        this.currentView = constraintLayoutIsEnabledMessageCompanion;
        this.currentState = StateComponent.State.Normal.INSTANCE;
    }

    @Override // br.com.xpinc.mobile.soma.base.statecomponent.StateComponent
    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ToggleMessage();
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            ToggleMessage();
            int i3 = 32 / 0;
        }
    }

    public final void ColorUtils(SomaXpListItemVO.Item item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(item, "");
            this.FlutterError = item;
            setCurrentState(StateComponent.State.Normal.INSTANCE);
            this.IsEnabledMessage.ColorUtilsCompanion.removeAllViews();
            IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this, item}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 220697718, -220697716);
            ColorUtilsCompanion(item);
            throw null;
        }
        Intrinsics.checkNotNullParameter(item, "");
        this.FlutterError = item;
        setCurrentState(StateComponent.State.Normal.INSTANCE);
        this.IsEnabledMessage.ColorUtilsCompanion.removeAllViews();
        IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this, item}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 220697718, -220697716);
        ColorUtilsCompanion(item);
        int i3 = WakelockPlusApiCompanion + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ImageView imageView;
        SomaTextView somaTextView;
        SomaXpListItemView somaXpListItemView = (SomaXpListItemView) objArr[0];
        SomaXpListItemVO.Empty empty = (SomaXpListItemVO.Empty) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(empty, "");
        somaXpListItemView.setCurrentState(StateComponent.State.Empty.INSTANCE);
        ListAdapterEmptyBinding listAdapterEmptyBinding = somaXpListItemView.ColorUtils;
        if (listAdapterEmptyBinding != null && (somaTextView = listAdapterEmptyBinding.IsEnabledMessageCompanion) != null) {
            somaTextView.setText(empty.getTitle());
        }
        ListAdapterEmptyBinding listAdapterEmptyBinding2 = somaXpListItemView.ColorUtils;
        if (listAdapterEmptyBinding2 != null && (imageView = listAdapterEmptyBinding2.ColorUtilsCompanion) != null) {
            int i2 = IsEnabledMessageCompanion + 85;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            imageView.setImageDrawable(ContextCompat.getDrawable(somaXpListItemView.getContext(), empty.getIconRes()));
        }
        ListAdapterEmptyBinding listAdapterEmptyBinding3 = somaXpListItemView.ColorUtils;
        if (listAdapterEmptyBinding3 != null) {
            int i4 = WakelockPlusApiCompanion + 77;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                ImageView imageView2 = listAdapterEmptyBinding3.ColorUtilsCompanion;
                throw null;
            }
            ImageView imageView3 = listAdapterEmptyBinding3.ColorUtilsCompanion;
            if (imageView3 != null) {
                int i5 = WakelockPlusApiCompanion + 89;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(imageView3, empty.getIconTint());
                int i7 = IsEnabledMessageCompanion + 117;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        }
        return null;
    }

    private final void ColorUtilsCompanion(SomaXpListItemVO.Item p0) {
        int i = 2 % 2;
        String strIsEnabledMessageCompanion = br.com.xpinc.mobile.soma.base.ExtentionsKt.IsEnabledMessageCompanion(p0.getTitle());
        TextView textView = this.IsEnabledMessage.ColorUtils;
        if (strIsEnabledMessageCompanion.length() > 2) {
            strIsEnabledMessageCompanion = strIsEnabledMessageCompanion.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion, "");
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "");
        String upperCase = strIsEnabledMessageCompanion.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        textView.setText(upperCase);
        TimelineItemCardType cardType = p0.getCardType();
        if (cardType != null) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[cardType.ordinal()];
            if (i2 == 1) {
                WakelockPlusApi();
                return;
            }
            if (i2 == 2) {
                IsEnabledMessageCompanion();
                return;
            }
            int i3 = IsEnabledMessageCompanion + 1;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (i2 == 3) {
                IsEnabledMessage();
                return;
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        int i5 = WhenMappings.$EnumSwitchMapping$1[p0.getType().ordinal()];
        if (i5 == 1) {
            Messages_gKt();
            return;
        }
        if (i5 == 2) {
            ColorUtilsCompanion();
            return;
        }
        int i6 = WakelockPlusApiCompanion;
        int i7 = i6 + 115;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        if (i5 == 3) {
            FlutterError();
            return;
        }
        int i9 = i6 + 15;
        int i10 = i9 % 128;
        IsEnabledMessageCompanion = i10;
        Object obj = null;
        if (i9 % 2 == 0 ? i5 == 4 : i5 == 5) {
            ColorUtils();
            int i11 = WakelockPlusApiCompanion + 65;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        int i12 = i10 + 77;
        WakelockPlusApiCompanion = i12 % 128;
        if (i12 % 2 == 0) {
            p0.getImageUrl();
            obj.hashCode();
            throw null;
        }
        String imageUrl = p0.getImageUrl();
        if (imageUrl != null) {
            IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this, imageUrl}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1732783808, 1732783809);
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(R.drawable.ColorUtilsCompanion);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(R.drawable.IsEnabledMessageCompanion);
            int i3 = 43 / 0;
        } else {
            FlutterError(R.drawable.IsEnabledMessageCompanion);
        }
        int i4 = IsEnabledMessageCompanion + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(R.drawable.IsEnabledMessage);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(R.drawable.ToggleMessageCompanion);
        int i4 = IsEnabledMessageCompanion + 99;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(R.drawable.WakelockPlusApiCompanion);
        int i4 = WakelockPlusApiCompanion + 81;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(R.drawable.WakelockPlusApi);
        int i4 = IsEnabledMessageCompanion + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(R.drawable.FlutterError);
        int i4 = IsEnabledMessageCompanion + 121;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.IsEnabledMessage.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(textView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(textView);
        this.IsEnabledMessage.FlutterError.setImageResource(p0);
        int i4 = WakelockPlusApiCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(SomaXpListItemView somaXpListItemView, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpListItemView, "");
        if (z) {
            TextView textView = somaXpListItemView.IsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(textView, "");
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(textView);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaXpInfoSheetView.InfoType infoType;
        SomaXpInfoSheetView.InfoType infoType2;
        SomaXpListItemView somaXpListItemView = (SomaXpListItemView) objArr[0];
        SomaXpListItemVO.Item item = (SomaXpListItemVO.Item) objArr[1];
        int i = 2 % 2;
        if (item.getType() == ItemType.FlutterError) {
            infoType = SomaXpInfoSheetView.InfoType.IsEnabledMessageCompanion;
        } else {
            infoType = SomaXpInfoSheetView.InfoType.ColorUtils;
        }
        Context context = somaXpListItemView.getCurrentView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaXpInfoSheetView somaXpInfoSheetView = new SomaXpInfoSheetView(context, null, 0, infoType, 6, null);
        somaXpInfoSheetView.setLabel(item.getTitle());
        somaXpInfoSheetView.setValue(item.getValue());
        if (ArraysKt.contains(new ItemType[]{ItemType.IsEnabledMessage, ItemType.WakelockPlusApi}, item.getType())) {
            somaXpInfoSheetView.ColorUtilsCompanion();
            somaXpInfoSheetView.FlutterError();
        }
        somaXpListItemView.IsEnabledMessage.ColorUtilsCompanion.addView(somaXpInfoSheetView);
        int i2 = WhenMappings.$EnumSwitchMapping$1[item.getType().ordinal()];
        if (i2 == 1) {
            infoType2 = SomaXpInfoSheetView.InfoType.WakelockPlusApi;
        } else if (i2 == 5 || i2 == 6) {
            infoType2 = SomaXpInfoSheetView.InfoType.FlutterError;
        } else if (i2 == 7) {
            infoType2 = SomaXpInfoSheetView.InfoType.ColorUtilsCompanion;
        } else {
            int i3 = IsEnabledMessageCompanion + 55;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                infoType2 = SomaXpInfoSheetView.InfoType.Messages_gKt;
                int i4 = 62 / 0;
            } else {
                infoType2 = SomaXpInfoSheetView.InfoType.Messages_gKt;
            }
        }
        for (TitleSubtitleVO titleSubtitleVO : item.getSubtitle()) {
            Context context2 = somaXpListItemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            SomaXpInfoSheetView somaXpInfoSheetView2 = new SomaXpInfoSheetView(context2, null, 0, infoType2, 6, null);
            somaXpInfoSheetView2.setLabel(titleSubtitleVO.getLabel());
            somaXpInfoSheetView2.setValue(titleSubtitleVO.getValue());
            if (ArraysKt.contains(new ItemType[]{ItemType.IsEnabledMessage, ItemType.WakelockPlusApi}, item.getType())) {
                int i5 = IsEnabledMessageCompanion + 81;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    somaXpInfoSheetView2.FlutterError();
                    int i6 = 72 / 0;
                } else {
                    somaXpInfoSheetView2.FlutterError();
                }
            }
            somaXpListItemView.IsEnabledMessage.ColorUtilsCompanion.addView(somaXpInfoSheetView2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9 A[PHI: r1
      0x00b9: PHI (r1v9 br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterEmptyBinding) = 
      (r1v8 br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterEmptyBinding)
      (r1v14 br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterEmptyBinding)
     binds: [B:27:0x00b7, B:24:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ToggleMessage() {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.list.presentation.SomaXpListItemView.ToggleMessage():void");
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        if (i3 == 0) {
            throw null;
        }
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentView;
        }
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StateComponent.State state = this.currentState;
        int i4 = i2 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return state;
        }
        throw null;
    }

    public final void FlutterError(SomaXpListItemVO.Empty p0) {
        IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this, p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 194394857, -194394857);
    }

    private final void ColorUtils(String p0) {
        IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this, p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1732783808, 1732783809);
    }

    private final void FlutterError(SomaXpListItemVO.Item p0) {
        IsEnabledMessageCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), new Object[]{this, p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 220697718, -220697716);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[TimelineItemCardType.values().length];
            try {
                iArr[TimelineItemCardType.ColorUtils.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimelineItemCardType.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimelineItemCardType.FlutterError.ordinal()] = 3;
                int i = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimelineItemCardType.IsEnabledMessage.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ItemType.values().length];
            try {
                iArr2[ItemType.Messages_gKt.ordinal()] = 1;
                int i2 = IsEnabledMessage + 29;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ItemType.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ItemType.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ItemType.WakelockPlusApiCompanion.ordinal()] = 4;
                int i4 = ColorUtils + 43;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ItemType.IsEnabledMessage.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[ItemType.WakelockPlusApi.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ItemType.FlutterError.ordinal()] = 7;
                int i7 = 2 % 2;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpListItemView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit ColorUtils(SomaXpListItemView somaXpListItemView, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaXpListItemView, z);
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 69;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }
}
