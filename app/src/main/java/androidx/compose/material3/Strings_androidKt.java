package androidx.compose.material3;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.os.ConfigurationCompat;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a.\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/Strings;", "p0", "", "IsEnabledMessage", "(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;", "", "", "p1", "FlutterError", "(I[Ljava/lang/Object;Landroidx/compose/runtime/Composer;)Ljava/lang/String;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Strings_androidKt {
    public static final String IsEnabledMessage(int i, Composer composer) {
        composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError());
        return ((Context) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion())).getResources().getString(i);
    }

    public static final String FlutterError(int i, Object[] objArr, Composer composer) {
        String strIsEnabledMessage = IsEnabledMessage(i, composer);
        Locale localeIsEnabledMessage = ConfigurationCompat.IsEnabledMessageCompanion((Configuration) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError())).IsEnabledMessage(0);
        if (localeIsEnabledMessage == null) {
            localeIsEnabledMessage = Locale.getDefault();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str = String.format(localeIsEnabledMessage, strIsEnabledMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "");
        return str;
    }
}
