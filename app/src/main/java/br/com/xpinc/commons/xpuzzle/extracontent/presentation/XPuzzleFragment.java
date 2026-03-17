package br.com.xpinc.commons.xpuzzle.extracontent.presentation;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LiveData;
import br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import com.xpinc.soma.progress.R;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003R\"\u0010\f\u001a\u00020\u000b8\u0005@\u0005X\u0085.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/presentation/XPuzzleFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "dynamicAdapter", "Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "getDynamicAdapter", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "setDynamicAdapter", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;)V", "Lbr/com/xpinc/commons/xpuzzle/extracontent/presentation/XPuzzleViewModel;", "IsEnabledMessage", "()Lbr/com/xpinc/commons/xpuzzle/extracontent/presentation/XPuzzleViewModel;", "FlutterError", "Landroidx/recyclerview/widget/RecyclerView;", "ColorUtils", "Landroidx/recyclerview/widget/RecyclerView;", "()Landroidx/recyclerview/widget/RecyclerView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class XPuzzleFragment extends BaseMvvmFragment {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RecyclerView ColorUtils;

    @Inject
    protected Dynamic dynamicAdapter;

    public abstract XPuzzleViewModel IsEnabledMessage();

    protected final Dynamic getDynamicAdapter() {
        int i = 2 % 2;
        Dynamic dynamic = this.dynamicAdapter;
        Object obj = null;
        if (dynamic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 86 / 0;
        }
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return dynamic;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityCreated(p0);
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r1
      0x001f: PHI (r1v5 androidx.recyclerview.widget.RecyclerView) = (r1v4 androidx.recyclerview.widget.RecyclerView), (r1v9 androidx.recyclerview.widget.RecyclerView) binds: [B:8:0x001d, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment.FlutterError
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L19
            androidx.recyclerview.widget.RecyclerView r1 = r5.ColorUtils()
            r2 = 27
            int r2 = r2 / 0
            if (r1 == 0) goto L4f
            goto L1f
        L19:
            androidx.recyclerview.widget.RecyclerView r1 = r5.ColorUtils()
            if (r1 == 0) goto L4f
        L1f:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r3 = r1.getContext()
            r2.<init>(r3)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = (androidx.recyclerview.widget.RecyclerView.LayoutManager) r2
            r1.setLayoutManager(r2)
            br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic r2 = r5.getDynamicAdapter()
            br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment$setupRecycler$1$1 r3 = new br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment$setupRecycler$1$1
            br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleViewModel r4 = r5.IsEnabledMessage()
            r3.<init>(r4)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r2.FlutterError(r3)
            br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic r2 = r5.getDynamicAdapter()
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r3)
            br.com.xpinc.commons.xpuzzle.dynamic.adapter.DynamicAdapter r2 = (br.com.xpinc.commons.xpuzzle.dynamic.adapter.DynamicAdapter) r2
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = (androidx.recyclerview.widget.RecyclerView.Adapter) r2
            r1.setAdapter(r2)
        L4f:
            int r1 = br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment.IsEnabledMessageCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L5b
            return
        L5b:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment.ColorUtilsCompanion():void");
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ((LiveData) XPuzzleViewModel.IsEnabledMessage(2086669194, R.ColorUtilsCompanion(), new Object[]{IsEnabledMessage()}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -2086669194)).observe(getViewLifecycleOwner(), new XPuzzleFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleFragment$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    XPuzzleFragment.ColorUtilsCompanion(this.ColorUtils, (List) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = XPuzzleFragment.ColorUtilsCompanion(this.ColorUtils, (List) obj);
                int i4 = IsEnabledMessage + 5;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(XPuzzleFragment xPuzzleFragment, List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleFragment, "");
        Dynamic dynamicAdapter = xPuzzleFragment.getDynamicAdapter();
        Intrinsics.checkNotNull(list);
        dynamicAdapter.FlutterError((List<XPuzzleVO>) list);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 2 / 0;
        }
        return unit;
    }

    protected final void setDynamicAdapter(Dynamic dynamic) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dynamic, "");
        this.dynamicAdapter = dynamic;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
    }

    private RecyclerView ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        RecyclerView recyclerView = this.ColorUtils;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return recyclerView;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(XPuzzleFragment xPuzzleFragment, List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(xPuzzleFragment, list);
        int i4 = FlutterError + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}
