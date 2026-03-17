package br.com.xpinc.commons.xpuzzle.components;

import br.com.xpinc.commons.xpuzzle.components.model.SomaTextVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00048\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u00020\b8\u0016@\u0016X\u0096\f¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/SomaTextComponent;", "Lbr/com/xpinc/commons/xpuzzle/components/XPuzzleComponent;", "<init>", "()V", "Lkotlin/reflect/KClass;", "ColorUtils", "Lkotlin/reflect/KClass;", "ColorUtilsCompanion", "", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTextComponent extends XPuzzleComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KClass<?> ColorUtilsCompanion = Reflection.getOrCreateKotlinClass(SomaTextVO.class);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public String IsEnabledMessageCompanion = "SomaText";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/SomaTextComponent$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 109;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
