package x;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.StandardIntegrityException;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes6.dex */
public final class p3 implements g2, o2 {
    public final Context ColorUtils;
    public StandardIntegrityManager.StandardIntegrityTokenProvider ColorUtilsCompanion;
    public String FlutterError;
    public final StandardIntegrityManager IsEnabledMessage;
    public long IsEnabledMessageCompanion;

    public static final class a {
        public static final Map<String, Long> IsEnabledMessage = MapsKt.mapOf(TuplesKt.to("br.com.xpinc.clear.app.android", 451971645851L), TuplesKt.to("br.com.xpinc.clear.app.android.homol", 451971645851L), TuplesKt.to("br.com.xpinc.xmd.sample", 451971645851L));
        public static final List<String> FlutterError = CollectionsKt.listOf("AppSecRP2T");
    }

    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) {
        Object objM1872constructorimpl;
        r3 r3Var;
        Intrinsics.checkNotNullParameter(j0Var, "");
        try {
            Result.Companion companion = Result.INSTANCE;
            Map<String, Long> map = a.IsEnabledMessage;
            Context context = this.ColorUtils;
            Intrinsics.checkNotNullParameter(context, "");
            if (a.IsEnabledMessage.containsKey(context.getPackageName()) && a.FlutterError.contains(y0.IsEnabledMessage(context))) {
                b bVarIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                r3Var = new r3();
                String str = bVarIsEnabledMessageCompanion.IsEnabledMessageCompanion;
                r3 r3Var2 = r3Var.IsEnabledMessage;
                KProperty<Object>[] kPropertyArr = r3.ColorUtilsCompanion;
                r3Var2.put(kPropertyArr[0].getName(), str);
                r3Var.ColorUtils.put(kPropertyArr[3].getName(), bVarIsEnabledMessageCompanion.IsEnabledMessage);
                r3Var.FlutterError.put(kPropertyArr[2].getName(), String.valueOf(bVarIsEnabledMessageCompanion.FlutterError));
                r3Var.IsEnabledMessageCompanion.put(kPropertyArr[1].getName(), String.valueOf(this.IsEnabledMessageCompanion));
            } else {
                r3Var = new r3();
            }
            objM1872constructorimpl = Result.m1872constructorimpl(r3Var);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
        Object obj = objM1872constructorimpl;
        if (thM1875exceptionOrNullimpl != null) {
            r3 r3Var3 = new r3();
            r3Var3.ColorUtils.put(r3.ColorUtilsCompanion[3].getName(), FlutterError(thM1875exceptionOrNullimpl, "c-"));
            obj = r3Var3;
        }
        return (h2) obj;
    }

    @Override // x.o2
    public final void IsEnabledMessage() {
        Object objM1872constructorimpl;
        Map<String, Long> map = a.IsEnabledMessage;
        Context context = this.ColorUtils;
        Intrinsics.checkNotNullParameter(context, "");
        Map<String, Long> map2 = a.IsEnabledMessage;
        if (map2.containsKey(context.getPackageName()) && a.FlutterError.contains(y0.IsEnabledMessage(context))) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Context context2 = this.ColorUtils;
                Intrinsics.checkNotNullParameter(context2, "");
                Long l = map2.get(context2.getPackageName());
                if (l != null) {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion()), null, null, new q3(l, this, null), 3, null);
                }
                objM1872constructorimpl = Result.m1872constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
            if (thM1875exceptionOrNullimpl != null) {
                this.FlutterError = FlutterError(thM1875exceptionOrNullimpl, "p-");
            }
        }
    }

    private b IsEnabledMessageCompanion() {
        String str = "_NC_";
        if (this.ColorUtilsCompanion == null) {
            String str2 = this.FlutterError;
            if (str2.length() == 0) {
                str2 = "NotInitialized";
            }
            return new b("_NC_", str2, 0L);
        }
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            return new b("_NC_", "MainThread", 0L);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StandardIntegrityManager.StandardIntegrityTokenProvider standardIntegrityTokenProvider = this.ColorUtilsCompanion;
        String strFlutterError = "";
        if (standardIntegrityTokenProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            standardIntegrityTokenProvider = null;
        }
        Task<StandardIntegrityManager.StandardIntegrityToken> taskRequest = standardIntegrityTokenProvider.request(StandardIntegrityManager.StandardIntegrityTokenRequest.builder().build());
        Intrinsics.checkNotNullExpressionValue(taskRequest, "");
        try {
            Tasks.await(taskRequest);
            String str3 = taskRequest.getResult().token();
            Intrinsics.checkNotNullExpressionValue(str3, "");
            str = str3;
        } catch (Exception e) {
            strFlutterError = FlutterError(e, "t-");
        }
        return new b(str, strFlutterError, System.currentTimeMillis() - jCurrentTimeMillis);
    }

    public static final class b {
        public final long FlutterError;
        public final String IsEnabledMessage;
        public final String IsEnabledMessageCompanion;

        public final String toString() {
            String str = this.IsEnabledMessageCompanion;
            String str2 = this.IsEnabledMessage;
            long j = this.FlutterError;
            StringBuilder sb = new StringBuilder("PlayTokenResult(token=");
            sb.append(str);
            sb.append(", error=");
            sb.append(str2);
            sb.append(", elapsedMs=");
            sb.append(j);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = this.IsEnabledMessageCompanion.hashCode();
            return UByte$$ExternalSyntheticBackport0.m(this.FlutterError) + ((this.IsEnabledMessage.hashCode() + (iHashCode * 31)) * 31);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, bVar.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, bVar.IsEnabledMessage) && this.FlutterError == bVar.FlutterError;
        }

        public b(String str, String str2, long j) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.IsEnabledMessageCompanion = str;
            this.IsEnabledMessage = str2;
            this.FlutterError = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String FlutterError(Throwable th, String str) {
        StringBuilder sb;
        if (th instanceof StandardIntegrityException) {
            int errorCode = ((StandardIntegrityException) th).getErrorCode();
            sb = new StringBuilder();
            sb.append(str);
            sb.append(errorCode);
        } else {
            String localizedMessage = th.getLocalizedMessage();
            if (localizedMessage == null || StringsKt.isBlank(localizedMessage)) {
                return "_EC_";
            }
            String localizedMessage2 = th.getLocalizedMessage();
            sb = new StringBuilder();
            sb.append(str);
            sb.append(localizedMessage2);
        }
        return sb.toString();
    }

    public p3(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = context;
        StandardIntegrityManager standardIntegrityManagerCreateStandard = IntegrityManagerFactory.createStandard(context);
        Intrinsics.checkNotNullExpressionValue(standardIntegrityManagerCreateStandard, "");
        this.IsEnabledMessage = standardIntegrityManagerCreateStandard;
        this.FlutterError = "";
    }
}
