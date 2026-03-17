package x;

import android.os.Looper;
import br.com.xpinc.xmd.common.external.ExtraParam;
import br.com.xpinc.xmd.domain.core.model.XMDOutputData;
import br.com.xpinc.xmd.domain.usecase.headers.GetHeadersUseCaseImpl;
import com.dynatrace.android.agent.AdkSettings;
import java.util.Map;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 implements h0 {
    public final n0 ColorUtils;
    public final r4 ColorUtilsCompanion;
    public final l0 FlutterError;
    public final k1 IsEnabledMessage;
    public final t1 IsEnabledMessageCompanion;
    public final a0 Messages_gKt;
    public final s0 ToggleMessage;
    public final r2 ToggleMessageCompanion;
    public final i2 WakelockPlusApi;
    public final z0 WakelockPlusApiCompanion;

    public static final class a extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            i0.this.Messages_gKt.IsEnabledMessageCompanion(Unit.INSTANCE);
            return Unit.INSTANCE;
        }

        public a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        public final /* synthetic */ ExtraParam ColorUtils;
        public final /* synthetic */ String ColorUtilsCompanion;
        public final /* synthetic */ String FlutterError;
        public final /* synthetic */ boolean IsEnabledMessageCompanion;
        public final /* synthetic */ String ToggleMessage;
        public final /* synthetic */ String WakelockPlusApi;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            i0.this.IsEnabledMessage(this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.ColorUtils, this.ToggleMessage, this.WakelockPlusApi);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, boolean z, String str2, ExtraParam extraParam, String str3, String str4) {
            super(0);
            this.FlutterError = str;
            this.IsEnabledMessageCompanion = z;
            this.ColorUtilsCompanion = str2;
            this.ColorUtils = extraParam;
            this.ToggleMessage = str3;
            this.WakelockPlusApi = str4;
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            i0.this.Messages_gKt.IsEnabledMessageCompanion(Unit.INSTANCE);
            i0.this.ColorUtils.IsEnabledMessageCompanion(Unit.INSTANCE);
            i0.this.ToggleMessageCompanion.IsEnabledMessageCompanion(Unit.INSTANCE);
            i0.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(Unit.INSTANCE);
            return Unit.INSTANCE;
        }

        public c() {
            super(0);
        }
    }

    public final String IsEnabledMessage(String str, boolean z, String str2, ExtraParam extraParam, String str3, String str4) {
        boolean z2;
        String str5 = this.FlutterError.IsEnabledMessageCompanion(new j0(extraParam, z)).IsEnabledMessage;
        if ((str3 == null || str3.length() == 0) && (str4 == null || str4.length() == 0)) {
            str5 = this.ToggleMessage.IsEnabledMessageCompanion(new q0(str5)).IsEnabledMessageCompanion;
            z2 = true;
        } else {
            z2 = false;
        }
        s1 s1VarIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(new r1(str3, str4, str5, AdkSettings.PLATFORM_TYPE_MOBILE));
        if (z2) {
            Intrinsics.checkNotNullParameter("2", "");
            s1VarIsEnabledMessageCompanion.IsEnabledMessageCompanion = "2";
        }
        XMDOutputData xMDOutputData = new XMDOutputData(s1VarIsEnabledMessageCompanion.IsEnabledMessage, s1VarIsEnabledMessageCompanion.FlutterError, s1VarIsEnabledMessageCompanion.IsEnabledMessageCompanion);
        if (z) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(new q4(s1VarIsEnabledMessageCompanion.IsEnabledMessage, s1VarIsEnabledMessageCompanion.FlutterError, str2, s1VarIsEnabledMessageCompanion.IsEnabledMessageCompanion, str));
        }
        return xMDOutputData.a();
    }

    @Override // x.h0
    public final void ColorUtils() {
        ThreadsKt.thread$default(false, false, null, null, 0, new c(), 31, null);
    }

    @Override // x.h0
    public final Map<String, String> IsEnabledMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (Map) this.WakelockPlusApi.IsEnabledMessageCompanion(str);
    }

    @Override // x.h0
    public final String ColorUtils(String str, boolean z, String str2, ExtraParam extraParam, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        ThreadsKt.thread$default(false, false, null, null, 0, new a(), 31, null);
        if (!z || !Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            return IsEnabledMessage(str, z, str2, extraParam, str3, str4);
        }
        ThreadsKt.thread$default(false, false, null, null, 0, new b(str, z, str2, extraParam, str3, str4), 31, null);
        return "";
    }

    public i0(s4 s4Var, m0 m0Var, p0 p0Var, u1 u1Var, l1 l1Var, z1 z1Var, d2 d2Var, s2 s2Var, GetHeadersUseCaseImpl getHeadersUseCaseImpl, a1 a1Var, t0 t0Var, d0 d0Var) {
        Intrinsics.checkNotNullParameter(s4Var, "");
        Intrinsics.checkNotNullParameter(m0Var, "");
        Intrinsics.checkNotNullParameter(p0Var, "");
        Intrinsics.checkNotNullParameter(u1Var, "");
        Intrinsics.checkNotNullParameter(l1Var, "");
        Intrinsics.checkNotNullParameter(z1Var, "");
        Intrinsics.checkNotNullParameter(d2Var, "");
        Intrinsics.checkNotNullParameter(s2Var, "");
        Intrinsics.checkNotNullParameter(getHeadersUseCaseImpl, "");
        Intrinsics.checkNotNullParameter(a1Var, "");
        Intrinsics.checkNotNullParameter(t0Var, "");
        Intrinsics.checkNotNullParameter(d0Var, "");
        this.ColorUtilsCompanion = s4Var;
        this.FlutterError = m0Var;
        this.ColorUtils = p0Var;
        this.IsEnabledMessageCompanion = u1Var;
        this.IsEnabledMessage = l1Var;
        this.ToggleMessageCompanion = s2Var;
        this.WakelockPlusApi = getHeadersUseCaseImpl;
        this.WakelockPlusApiCompanion = a1Var;
        this.ToggleMessage = t0Var;
        this.Messages_gKt = d0Var;
    }
}
