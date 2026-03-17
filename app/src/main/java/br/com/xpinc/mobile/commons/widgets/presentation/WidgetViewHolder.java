package br.com.xpinc.mobile.commons.widgets.presentation;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.commons.widgets.extension.ViewExtensionKt;
import br.com.xpinc.mobile.commons.widgets.presentation.adapter.WidgetsAdapter;
import br.com.xpinc.mobile.commons.widgets.presentation.model.WidgetBounds;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u000f\u0010\u001eJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u000f\u0010\u001fJ(\u0010\u0011\u001a\u00020\n2\u0017\u0010\u000e\u001a\u0013\u0012\t\u0012\u00070\b¢\u0006\u0002\b!\u0012\u0004\u0012\u00020\n0 H\u0002¢\u0006\u0004\b\u0011\u0010\"J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010#"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/presentation/WidgetViewHolder;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;", "item", "", "setContent", "(Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;)V", "Landroidx/fragment/app/FragmentManager;", "p0", "FlutterError", "(Landroidx/fragment/app/FragmentManager;)V", "ColorUtils", "onDetachedFromWindow", "()V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "p1", "IsEnabledMessage", "(Landroidx/fragment/app/FragmentManager;Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;)V", "", "", "p2", "Landroidx/fragment/app/Fragment;", "p3", "(Landroidx/fragment/app/FragmentManager;ILjava/lang/String;Landroidx/fragment/app/Fragment;)V", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/mobile/commons/widgets/presentation/adapter/WidgetsAdapter$Item;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetViewHolder extends FrameLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private WidgetsAdapter.Item ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i4;
        int i11 = i9 | (~(i8 | i10));
        int i12 = ~(i4 | i6 | i5);
        int i13 = i11 | i12;
        int i14 = i10 | i6;
        int i15 = i6 + i5 + i3 + (112060874 * i) + ((-1891258303) * i2);
        int i16 = i15 * i15;
        int i17 = (i6 * 1286644997) + 1783103488 + (1286644997 * i5) + (i13 * (-1821943044)) + ((-651081208) * i12) + ((-1821943044) * i14) + ((-535298048) * i3) + ((-1427111936) * i) + (1712848896 * i2) + (159514624 * i16);
        int i18 = ((i6 * (-1669307009)) - 1771304782) + (i5 * (-1669307009)) + (i13 * 564) + (i12 * (-1128)) + (i14 * 564) + (i3 * (-1669306445)) + (i * (-1582645698)) + (i2 * (-198941581)) + (i16 * (-203030528));
        int i19 = i17 + (i18 * i18 * (-2008154112));
        if (i19 != 1) {
            return i19 != 2 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
        }
        FragmentManager fragmentManager = (FragmentManager) objArr[0];
        Fragment fragment = (Fragment) objArr[1];
        int i20 = 2 % 2;
        new BackStackRecord(fragmentManager).ColorUtils(fragment).FlutterError();
        int i21 = ColorUtilsCompanion + 17;
        ColorUtils = i21 % 128;
        int i22 = i21 % 2;
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WidgetViewHolder(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 17;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetViewHolder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public final void setContent(WidgetsAdapter.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        this.ColorUtilsCompanion = item;
        setId(item.FlutterError());
        int i4 = ColorUtils + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(FragmentManager p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtilsCompanion(p0);
        int i3 = ColorUtils + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(WidgetViewHolder widgetViewHolder, FragmentManager fragmentManager, WidgetsAdapter.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(widgetViewHolder, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(item, "");
        IsEnabledMessage(fragmentManager, item);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return unit;
    }

    public final void ColorUtils(final FragmentManager p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(new Function1() { // from class: br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 51;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WidgetViewHolder widgetViewHolder = this.ColorUtils;
                if (i4 == 0) {
                    return WidgetViewHolder.IsEnabledMessageCompanion(widgetViewHolder, p0, (WidgetsAdapter.Item) obj);
                }
                WidgetViewHolder.IsEnabledMessageCompanion(widgetViewHolder, p0, (WidgetsAdapter.Item) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        IsEnabledMessage();
        ViewExtentionKt.IsEnabledMessageCompanion(this);
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage();
        super.onDetachedFromWindow();
        int i4 = ColorUtils + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(FragmentManager p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), -996841488, 996841488);
            ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{this, p0}, d.g.ColorUtils(), d.g.ColorUtils(), 1041116821, -1041116819);
            int i3 = ColorUtilsCompanion + 45;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), -996841488, 996841488);
        ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{this, p0}, d.g.ColorUtils(), d.g.ColorUtils(), 1041116821, -1041116819);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final WidgetViewHolder widgetViewHolder = (WidgetViewHolder) objArr[0];
        int i = 2 % 2;
        widgetViewHolder.ColorUtils(new Function1() { // from class: br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WidgetViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (WidgetsAdapter.Item) obj);
                int i5 = FlutterError + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(WidgetViewHolder widgetViewHolder, WidgetsAdapter.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(widgetViewHolder, "");
        Intrinsics.checkNotNullParameter(item, "");
        WidgetBounds widgetBoundsColorUtils = item.ColorUtils();
        if (widgetBoundsColorUtils != null) {
            Context context = widgetViewHolder.getContext();
            Intrinsics.checkNotNull(context);
            int iIsEnabledMessageCompanion = ViewExtensionKt.IsEnabledMessageCompanion(context, widgetBoundsColorUtils.getLeft());
            int iIsEnabledMessageCompanion2 = ViewExtensionKt.IsEnabledMessageCompanion(context, widgetBoundsColorUtils.getTop());
            int iIsEnabledMessageCompanion3 = ViewExtensionKt.IsEnabledMessageCompanion(context, widgetBoundsColorUtils.getRight());
            int iIsEnabledMessageCompanion4 = ViewExtensionKt.IsEnabledMessageCompanion(context, widgetBoundsColorUtils.getBottom());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion3, iIsEnabledMessageCompanion4);
            widgetViewHolder.setLayoutParams(layoutParams);
            int i4 = ColorUtilsCompanion + 121;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final WidgetViewHolder widgetViewHolder = (WidgetViewHolder) objArr[0];
        final FragmentManager fragmentManager = (FragmentManager) objArr[1];
        int i = 2 % 2;
        widgetViewHolder.ColorUtils(new Function1() { // from class: br.com.xpinc.mobile.commons.widgets.presentation.WidgetViewHolder$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                WidgetViewHolder widgetViewHolder2 = this.ColorUtilsCompanion;
                if (i4 == 0) {
                    return WidgetViewHolder.ColorUtils(widgetViewHolder2, fragmentManager, (WidgetsAdapter.Item) obj);
                }
                Unit unitColorUtils = WidgetViewHolder.ColorUtils(widgetViewHolder2, fragmentManager, (WidgetsAdapter.Item) obj);
                int i5 = 11 / 0;
                return unitColorUtils;
            }
        });
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(WidgetViewHolder widgetViewHolder, FragmentManager fragmentManager, WidgetsAdapter.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(widgetViewHolder, "");
            Intrinsics.checkNotNullParameter(fragmentManager, "");
            Intrinsics.checkNotNullParameter(item, "");
            IsEnabledMessage(fragmentManager, item);
            FlutterError(fragmentManager, item.FlutterError(), item.IsEnabledMessageCompanion(), item.ColorUtilsCompanion().FlutterError());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(widgetViewHolder, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(item, "");
        IsEnabledMessage(fragmentManager, item);
        FlutterError(fragmentManager, item.FlutterError(), item.IsEnabledMessageCompanion(), item.ColorUtilsCompanion().FlutterError());
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static void IsEnabledMessage(FragmentManager p0, WidgetsAdapter.Item p1) {
        int i = 2 % 2;
        Fragment fragmentFindFragmentByTag = p0.findFragmentByTag(p1.IsEnabledMessageCompanion());
        if (fragmentFindFragmentByTag != null) {
            int i2 = ColorUtils + 101;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{p0, fragmentFindFragmentByTag}, d.g.ColorUtils(), d.g.ColorUtils(), -344844436, 344844437);
            int i4 = ColorUtilsCompanion + 19;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static void FlutterError(FragmentManager p0, int p1, String p2, Fragment p3) {
        int i = 2 % 2;
        BackStackRecord backStackRecord = new BackStackRecord(p0);
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = R.anim.fade_in;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = R.anim.fade_out;
        backStackRecord.ICustomTabsCallback = 0;
        backStackRecord._BOUNDARY = 0;
        if (p1 != 0) {
            int i2 = ColorUtils + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            backStackRecord.ColorUtils(p1, p3, p2, 2);
            int i4 = ColorUtilsCompanion + 93;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            backStackRecord.FlutterError();
            int i6 = ColorUtilsCompanion + 59;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    private final void ColorUtils(Function1<? super WidgetsAdapter.Item, Unit> p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        WidgetsAdapter.Item item = this.ColorUtilsCompanion;
        if (item != null) {
            int i4 = i3 + 23;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            p0.invoke(item);
        }
        int i6 = ColorUtils + 79;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(FragmentManager p0) {
        ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{this, p0}, d.g.ColorUtils(), d.g.ColorUtils(), 1041116821, -1041116819);
    }

    private final void ColorUtils() {
        ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{this}, d.g.ColorUtils(), d.g.ColorUtils(), -996841488, 996841488);
    }

    private static void FlutterError(FragmentManager p0, Fragment p1) {
        ColorUtils(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{p0, p1}, d.g.ColorUtils(), d.g.ColorUtils(), -344844436, 344844437);
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.ColorUtilsCompanion = null;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WidgetViewHolder(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WidgetViewHolder widgetViewHolder, WidgetsAdapter.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(widgetViewHolder, item);
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WidgetViewHolder widgetViewHolder, FragmentManager fragmentManager, WidgetsAdapter.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(widgetViewHolder, fragmentManager, item);
        int i4 = ColorUtils + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(WidgetViewHolder widgetViewHolder, FragmentManager fragmentManager, WidgetsAdapter.Item item) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(widgetViewHolder, fragmentManager, item);
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
