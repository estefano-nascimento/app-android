package x;

import android.os.SystemClock;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends Lambda implements Function1<String, Unit> {
    public final /* synthetic */ d0 IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        Date date;
        String str2 = str;
        if (str2 != null) {
            Intrinsics.checkNotNullParameter(str2, "");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            try {
                date = simpleDateFormat.parse(str2);
            } catch (ParseException unused) {
            }
            Long lValueOf = date != null ? Long.valueOf(date.getTime()) : null;
            if (lValueOf != null) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion()), null, null, new b0(this.IsEnabledMessageCompanion, new x(lValueOf.longValue(), SystemClock.elapsedRealtime()), null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var) {
        super(1);
        this.IsEnabledMessageCompanion = d0Var;
    }
}
