package br.com.xpinc.commons.xpuzzle.components;

import br.com.xpinc.commons.xpuzzle.components.model.VerticalSpacingVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0016@\u0016X\u0096\f¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/VerticalSpacingComponent;", "Lbr/com/xpinc/commons/xpuzzle/components/XPuzzleComponent;", "<init>", "()V", "Lkotlin/reflect/KClass;", "ColorUtilsCompanion", "Lkotlin/reflect/KClass;", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalSpacingComponent extends XPuzzleComponent {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private final KClass<?> ColorUtilsCompanion = Reflection.getOrCreateKotlinClass(VerticalSpacingVO.class);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public String FlutterError = "VerticalSpacing";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/VerticalSpacingComponent$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 57;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
