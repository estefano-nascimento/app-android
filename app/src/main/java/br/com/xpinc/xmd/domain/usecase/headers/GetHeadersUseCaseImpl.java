package br.com.xpinc.xmd.domain.usecase.headers;

import br.com.xpinc.xmd.common.util.Constants$RaspPathChecks;
import br.com.xpinc.xmd.domain.usecase.detection.Detection;
import br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl;
import br.com.xpinc.xmd.external.exception.Codes;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import x.i2;
import x.m2;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/xmd/domain/usecase/headers/GetHeadersUseCaseImpl;", "Lx/i2;"}, k = 1, mv = {1, 7, 1})
public final class GetHeadersUseCaseImpl implements i2 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final m2 ColorUtilsCompanion;
    public final Detection IsEnabledMessageCompanion;

    public static final class a extends Lambda implements Function0<Unit> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        public final /* synthetic */ String FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.FlutterError);
                Unit unit = Unit.INSTANCE;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.FlutterError);
            Unit unit2 = Unit.INSTANCE;
            int i3 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return unit2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.FlutterError = str;
        }
    }

    public static final class b extends Lambda implements Function0<Unit> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public final /* synthetic */ String ColorUtils;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 57;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils);
                Unit unit = Unit.INSTANCE;
                throw null;
            }
            GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils);
            Unit unit2 = Unit.INSTANCE;
            int i3 = FlutterError + 111;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return unit2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.ColorUtils = str;
        }
    }

    public static final class c extends Lambda implements Function0<Unit> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        public final /* synthetic */ String ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Unit unit;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.ColorUtils(this.ColorUtilsCompanion);
                unit = Unit.INSTANCE;
                int i3 = 54 / 0;
            } else {
                GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.ColorUtils(this.ColorUtilsCompanion);
                unit = Unit.INSTANCE;
            }
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.ColorUtilsCompanion = str;
        }
    }

    public static final class d extends Lambda implements Function0<Unit> {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        public final /* synthetic */ String IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 41;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.FlutterError(this.IsEnabledMessageCompanion);
                return Unit.INSTANCE;
            }
            GetHeadersUseCaseImpl.this.IsEnabledMessageCompanion.FlutterError(this.IsEnabledMessageCompanion);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.IsEnabledMessageCompanion = str;
        }
    }

    @Override // x.x4
    public final /* synthetic */ Map<String, ? extends String> IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Map<String, String> mapColorUtils = ColorUtils(str);
        int i4 = IsEnabledMessage + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return mapColorUtils;
    }

    private Map<String, String> ColorUtils(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Constants$RaspPathChecks constants$RaspPathChecks = Constants$RaspPathChecks.IsEnabledMessageCompanion;
        IsEnabledMessage(str, Constants$RaspPathChecks.ColorUtilsCompanion(), Codes.CODE_200, new a(str));
        IsEnabledMessage(str, Constants$RaspPathChecks.IsEnabledMessageCompanion(), Codes.CODE_201, new b(str));
        IsEnabledMessage(str, Constants$RaspPathChecks.FlutterError(), Codes.CODE_202, new c(str));
        IsEnabledMessage(str, Constants$RaspPathChecks.IsEnabledMessage(), Codes.CODE_203, new d(str));
        ConcurrentHashMap concurrentHashMapColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return concurrentHashMapColorUtilsCompanion;
    }

    private static boolean IsEnabledMessage(String str, List list) {
        int i = 2 % 2;
        if ((!(list instanceof Collection)) || !list.isEmpty()) {
            Iterator it = list.iterator();
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            while (!(!it.hasNext())) {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                    int i4 = ColorUtils + 89;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return true;
                }
            }
        } else {
            int i6 = ColorUtils + 47;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return false;
    }

    private static void IsEnabledMessage(String str, List list, Codes codes, Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (!IsEnabledMessage(str, list)) {
            return;
        }
        function0.invoke();
        int i4 = ColorUtils + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public GetHeadersUseCaseImpl(DetectionImpl detectionImpl, m2 m2Var) {
        Intrinsics.checkNotNullParameter(detectionImpl, "");
        Intrinsics.checkNotNullParameter(m2Var, "");
        this.IsEnabledMessageCompanion = detectionImpl;
        this.ColorUtilsCompanion = m2Var;
    }
}
