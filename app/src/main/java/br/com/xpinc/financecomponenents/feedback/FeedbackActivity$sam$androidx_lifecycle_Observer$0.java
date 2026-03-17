package br.com.xpinc.financecomponenents.feedback;

import androidx.view.Observer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class FeedbackActivity$sam$androidx_lifecycle_Observer$0 implements Observer, FunctionAdapter {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // androidx.view.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion.invoke(obj);
        int i4 = ColorUtils + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            getFunctionDelegate().hashCode();
            obj.hashCode();
            throw null;
        }
        int iHashCode = getFunctionDelegate().hashCode();
        int i3 = IsEnabledMessage + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.ColorUtilsCompanion;
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 37 / 0;
        }
        return function1;
    }

    public final boolean equals(Object obj) {
        boolean zAreEqual;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (!(obj instanceof Observer) || (!(obj instanceof FunctionAdapter))) {
            zAreEqual = false;
        } else {
            int i5 = i2 + 87;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                throw null;
            }
            zAreEqual = Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            int i6 = ColorUtils + 43;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = ColorUtils + 41;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 48 / 0;
        }
        return zAreEqual;
    }

    FeedbackActivity$sam$androidx_lifecycle_Observer$0(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = function1;
    }
}
