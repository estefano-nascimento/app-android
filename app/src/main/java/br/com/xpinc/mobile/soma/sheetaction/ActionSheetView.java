package br.com.xpinc.mobile.soma.sheetaction;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.sheetaction.ActionCellView;
import br.com.xpinc.mobile.soma.sheetaction.adapter.ActionSheetCellAdapter;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\r2\u0016\u0010\u0012\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0017\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/mobile/soma/sheetaction/ActionSheetView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionCellView$ActionViewVO;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnActionClickListener", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "FlutterError", "Landroid/graphics/drawable/Drawable;", "ColorUtilsCompanion", "Landroid/graphics/drawable/Drawable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActionSheetView extends RecyclerView {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Drawable IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function1<? super ActionViewData<?>, Unit> FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ActionSheetView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        if ((i3 & 4) != 0) {
            i = R.attr.WakelockPlusApi;
            int i4 = FlutterError + 25;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i7 = FlutterError + 69;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = R.style.IsEnabledMessage;
                obj.hashCode();
                throw null;
            }
            i2 = R.style.IsEnabledMessage;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ActionSheetView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        setLayoutManager(new LinearLayoutManager(context));
        setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WakelockPlusApiCodec, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0);
        if (drawable != null) {
            this.IsEnabledMessageCompanion = drawable;
            int i3 = IsEnabledMessageCompanion + 27;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        int i6 = FlutterError + 115;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r3
      0x0029: PHI (r3v2 kotlin.jvm.functions.Function1<? super br.com.xpinc.mobile.soma.sheetaction.ActionViewData<?>, kotlin.Unit>) = 
      (r3v1 kotlin.jvm.functions.Function1<? super br.com.xpinc.mobile.soma.sheetaction.ActionViewData<?>, kotlin.Unit>)
      (r3v4 kotlin.jvm.functions.Function1<? super br.com.xpinc.mobile.soma.sheetaction.ActionViewData<?>, kotlin.Unit>)
     binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xpinc.mobile.soma.sheetaction.ActionSheetView r3, br.com.xpinc.mobile.soma.sheetaction.ActionViewData r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.sheetaction.ActionSheetView.IsEnabledMessageCompanion
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.sheetaction.ActionSheetView.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super br.com.xpinc.mobile.soma.sheetaction.ActionViewData<?>, kotlin.Unit> r3 = r3.FlutterError
            r1 = 48
            int r1 = r1 / 0
            if (r3 == 0) goto L2c
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.functions.Function1<? super br.com.xpinc.mobile.soma.sheetaction.ActionViewData<?>, kotlin.Unit> r3 = r3.FlutterError
            if (r3 == 0) goto L2c
        L29:
            r3.invoke(r4)
        L2c:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xpinc.mobile.soma.sheetaction.ActionSheetView.FlutterError
            int r4 = r4 + 1
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.sheetaction.ActionSheetView.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.sheetaction.ActionSheetView.IsEnabledMessageCompanion(br.com.xpinc.mobile.soma.sheetaction.ActionSheetView, br.com.xpinc.mobile.soma.sheetaction.ActionViewData):kotlin.Unit");
    }

    private static final Unit FlutterError(ActionSheetView actionSheetView, ActionViewData actionViewData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(actionSheetView, "");
            Intrinsics.checkNotNullParameter(actionViewData, "");
            Function1<? super ActionViewData<?>, Unit> function1 = actionSheetView.FlutterError;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(actionSheetView, "");
        Intrinsics.checkNotNullParameter(actionViewData, "");
        Function1<? super ActionViewData<?>, Unit> function12 = actionSheetView.FlutterError;
        if (function12 != null) {
            function12.invoke(actionViewData);
        }
        Unit unit = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 5;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public final void IsEnabledMessageCompanion(List<? extends ActionCellView.ActionViewVO<?>> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        setAdapter(new ActionSheetCellAdapter(p0, new Function1() { // from class: br.com.xpinc.mobile.soma.sheetaction.ActionSheetView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ActionSheetView actionSheetView = this.ColorUtils;
                ActionViewData actionViewData = (ActionViewData) obj;
                if (i4 == 0) {
                    return ActionSheetView.ColorUtils(actionSheetView, actionViewData);
                }
                ActionSheetView.ColorUtils(actionSheetView, actionViewData);
                throw null;
            }
        }));
        Drawable drawable = this.IsEnabledMessageCompanion;
        if (drawable != null) {
            DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getContext(), 1);
            if (drawable == null) {
                throw new IllegalArgumentException("Drawable cannot be null.");
            }
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                dividerItemDecoration.IsEnabledMessageCompanion = drawable;
                obj.hashCode();
                throw null;
            }
            dividerItemDecoration.IsEnabledMessageCompanion = drawable;
            int i3 = IsEnabledMessageCompanion + 115;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            addItemDecoration(dividerItemDecoration);
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
        }
        int i5 = IsEnabledMessageCompanion + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnActionClickListener(Function1<? super ActionViewData<?>, Unit> listener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(listener, "");
        if (!isClickable()) {
            setClickable(true);
        }
        this.FlutterError = listener;
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionSheetView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionSheetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionSheetView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit IsEnabledMessage(ActionSheetView actionSheetView, ActionViewData actionViewData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(actionSheetView, actionViewData);
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(ActionSheetView actionSheetView, ActionViewData actionViewData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(actionSheetView, actionViewData);
        int i4 = IsEnabledMessageCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
