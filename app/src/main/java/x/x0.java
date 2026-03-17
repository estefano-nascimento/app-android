package x;

import android.content.ContentResolver;
import android.provider.Settings;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x0 {
    public static final String IsEnabledMessage(ContentResolver contentResolver, String str, w0 w0Var, String str2) {
        Object objM1872constructorimpl;
        String string;
        Intrinsics.checkNotNullParameter(contentResolver, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(w0Var, "");
        Intrinsics.checkNotNullParameter(str2, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            int iOrdinal = w0Var.ordinal();
            if (iOrdinal == 0) {
                string = Settings.Global.getString(contentResolver, str);
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                string = Settings.Secure.getString(contentResolver, str);
            }
            if (string != null) {
                str2 = string;
            }
            objM1872constructorimpl = Result.m1872constructorimpl(str2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1875exceptionOrNullimpl(objM1872constructorimpl) != null) {
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }
}
