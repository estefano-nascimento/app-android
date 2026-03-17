package br.com.xpinc.mobile.commons.widgets.extension;

import android.content.Context;
import android.content.res.Resources;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroid/content/Context;", "", "p0", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)I", "Lcom/xpinc/soma/view/StateComponent$State;", "FlutterError", "(Ljava/lang/String;)Lcom/xpinc/soma/view/StateComponent$State;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtensionKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static final int IsEnabledMessageCompanion(Context context, String str) {
        Integer numValueOf;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        Resources resources = context.getResources();
        Object obj = null;
        if (resources != null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 7;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (str == null) {
                int i5 = i2 + 13;
                int i6 = i5 % 128;
                IsEnabledMessageCompanion = i6;
                if (i5 % 2 != 0) {
                    throw null;
                }
                int i7 = i6 + 3;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                str = "";
            }
            numValueOf = Integer.valueOf(resources.getIdentifier(str, "dimen", context.getPackageName()));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int i9 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
        }
        if (numValueOf == null) {
            return 0;
        }
        int i11 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i11 % 128;
        if (i11 % 2 != 0) {
            return (int) ContextExtensionKt.IsEnabledMessage(context, numValueOf.intValue());
        }
        ContextExtensionKt.IsEnabledMessage(context, numValueOf.intValue());
        obj.hashCode();
        throw null;
    }

    public static final StateComponent.State FlutterError(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        switch (str.hashCode()) {
            case -1867169789:
                if (!(!str.equals(FirebaseAnalytics.Param.SUCCESS))) {
                    return StateComponent.State.ColorUtilsCompanion;
                }
                break;
            case 96634189:
                if (str.equals("empty")) {
                    int i2 = IsEnabledMessage + 9;
                    IsEnabledMessageCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        return StateComponent.State.FlutterError;
                    }
                    int i3 = 75 / 0;
                    return StateComponent.State.FlutterError;
                }
                break;
            case 96784904:
                if (str.equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                    int i4 = IsEnabledMessage + 7;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        return StateComponent.State.ColorUtils;
                    }
                    int i5 = 21 / 0;
                    return StateComponent.State.ColorUtils;
                }
                break;
            case 336650556:
                if (!(!str.equals("loading"))) {
                    return StateComponent.State.WakelockPlusApi;
                }
                break;
        }
        return StateComponent.State.IsEnabledMessageCompanion;
    }
}
