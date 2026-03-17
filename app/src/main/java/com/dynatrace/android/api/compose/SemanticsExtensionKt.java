package com.dynatrace.android.api.compose;

import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\" \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"/\u0010\r\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00018G@GX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0004\u0010\b\"\u0004\b\t\u0010\n*\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "DtActionName", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "getDtActionName", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "<set-?>", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", "setDtActionName", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;)V", "getDtActionName$delegate", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/Object;", "dtActionName"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SemanticsExtensionKt {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SemanticsExtensionKt.class, "dtActionName", "getDtActionName(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1))};
    private static final SemanticsPropertyKey<String> DtActionName = new SemanticsPropertyKey<>("DtActionName", null, 2, null);

    public static final SemanticsPropertyKey<String> getDtActionName() {
        return DtActionName;
    }

    public static final String getDtActionName(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Intrinsics.checkNotNullParameter(semanticsPropertyReceiver, "<this>");
        return DtActionName.FlutterError(semanticsPropertyReceiver, $$delegatedProperties[0]);
    }

    public static final void setDtActionName(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        Intrinsics.checkNotNullParameter(semanticsPropertyReceiver, "<this>");
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        DtActionName.IsEnabledMessage(semanticsPropertyReceiver, $$delegatedProperties[0], str);
    }
}
