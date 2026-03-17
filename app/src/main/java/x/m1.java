package x;

import android.content.Context;
import android.nfc.NfcAdapter;
import android.os.Build;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 implements g2 {
    public final t2 ColorUtilsCompanion;
    public final Lazy FlutterError;
    public final Context IsEnabledMessageCompanion;

    private String IsEnabledMessageCompanion() {
        Object objM1872constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            NfcAdapter defaultAdapter = y0.ColorUtils(this.IsEnabledMessageCompanion).getDefaultAdapter();
            if (defaultAdapter != null) {
                Intrinsics.checkNotNullExpressionValue(defaultAdapter, "");
                String str = Build.VERSION.SDK_INT < 29 ? "_NC_" : !defaultAdapter.isSecureNfcSupported() ? "NOT_SUPPORTED" : defaultAdapter.isSecureNfcEnabled() ? "ENABLED" : "NOT_ENABLED";
                objM1872constructorimpl = Result.m1872constructorimpl(str);
            } else {
                objM1872constructorimpl = Result.m1872constructorimpl(str);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
        if (thM1875exceptionOrNullimpl != null) {
            List list = (List) this.FlutterError.getValue();
            String name = thM1875exceptionOrNullimpl.getClass().getName();
            String message = thM1875exceptionOrNullimpl.getMessage();
            String strTake = message != null ? StringsKt.take(message, 50) : null;
            StringBuilder sb = new StringBuilder("nfcSecure: ");
            sb.append(name);
            sb.append(Global.COLON);
            sb.append(strTake);
            list.add(sb.toString());
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0369  */
    @Override // x.g2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final x.h2 FlutterError(x.j0 r20) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instruction units count: 987
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.m1.FlutterError(x.j0):x.h2");
    }

    private String ColorUtilsCompanion() {
        Object objM1872constructorimpl;
        String str;
        try {
            Result.Companion companion = Result.INSTANCE;
            NfcAdapter defaultAdapter = y0.ColorUtils(this.IsEnabledMessageCompanion).getDefaultAdapter();
            if (defaultAdapter != null) {
                Intrinsics.checkNotNullExpressionValue(defaultAdapter, "");
                str = defaultAdapter.isEnabled() ? "ENABLED" : "NOT_ENABLED";
            } else {
                str = "NOT_SUPPORTED";
            }
            objM1872constructorimpl = Result.m1872constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
        if (thM1875exceptionOrNullimpl != null) {
            List list = (List) this.FlutterError.getValue();
            String name = thM1875exceptionOrNullimpl.getClass().getName();
            String message = thM1875exceptionOrNullimpl.getMessage();
            String strTake = message != null ? StringsKt.take(message, 50) : null;
            StringBuilder sb = new StringBuilder("nfc: ");
            sb.append(name);
            sb.append(Global.COLON);
            sb.append(strTake);
            list.add(sb.toString());
            objM1872constructorimpl = "_EC_";
        }
        return (String) objM1872constructorimpl;
    }

    public static final class a extends Lambda implements Function0<List<String>> {
        public static final a IsEnabledMessageCompanion = new a();

        @Override // kotlin.jvm.functions.Function0
        public final List<String> invoke() {
            return new ArrayList();
        }

        public a() {
            super(0);
        }
    }

    public m1(Context context, t2 t2Var) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(t2Var, "");
        this.IsEnabledMessageCompanion = context;
        this.ColorUtilsCompanion = t2Var;
        this.FlutterError = LazyKt.lazy(a.IsEnabledMessageCompanion);
        new UUID(-1301668207276963122L, -6645017420763422227L);
    }
}
